package it.nxtvision.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.nxtvision.constrants.AppConstants;
import it.nxtvision.entity.Position;
import it.nxtvision.exception.PositionAlreadyExistsException;
import it.nxtvision.mapper.PositionMapper;
import it.nxtvision.payload.request.PositionRequest;
import it.nxtvision.repository.PositionRepository;
import it.nxtvision.response.PositionResponse;

@Service
@Transactional
public class PositionServiceImpl implements PositionService{
	
	private static final Logger logger = LoggerFactory.getLogger(PositionServiceImpl.class);

	private final PositionRepository positionRepository;
	private final PositionMapper positionMapper;

	public PositionServiceImpl(PositionRepository positionRepository, PositionMapper positionMapper) {
		super();
		this.positionRepository = positionRepository;
		this.positionMapper = positionMapper;
	}

	@Override
	public PositionResponse createPosition(PositionRequest positionRequest) {
		logger.info("Creating position: {}", positionRequest.getName());

		positionRepository.findByName(positionRequest.getName()).ifPresent(pos -> {
			logger.warn("Position already exists: {}", positionRequest.getName());
			throw new PositionAlreadyExistsException(
					AppConstants.ERROR_POSITION_ALREADY_FOUND + positionRequest.getName());
		});

		Position entity = positionMapper.toEntity(positionRequest);
		Position savedEntity = positionRepository.save(entity);

		logger.info("Position created with ID: {}", savedEntity.getId());

		return positionMapper.toResponse(savedEntity);
	}

	@Override
	public boolean deletePosition(Long id) {

		// TODO Auto-generated method stub
		logger.info("Attempting to delete position with ID: {}", id);

		if (!positionRepository.existsById(id)) {
			logger.error("Position not found with ID: {}", id);
			throw new PositionAlreadyExistsException(AppConstants.POSITION_NOT_FOUND_BY_ID + id);
		}

		positionRepository.deleteById(id);
		logger.info("Position permanently deleted with ID: {}", id);

		return true;
	}

	@Override
	@Transactional(readOnly = true)
	public PositionResponse getPositionById(Long id) {
		logger.info("Fetching position by ID: {}", id);

		Position entity = positionRepository.findById(id).orElseThrow(() -> {
			logger.error("Position not found with ID: {}", id);
			return new PositionAlreadyExistsException(AppConstants.POSITION_NOT_FOUND_BY_ID + id);
		});

		logger.info("Position fetched successfully with ID: {}", id);
		return positionMapper.toResponse(entity);
	}

	@Override
	@Transactional
	public PositionResponse updatePosition(Long id, PositionRequest positionRequest) {
		logger.info("Updating position with ID: {}", id);

		// Step 1: Find the existing position
		Position existingEntity = positionRepository.findById(id).orElseThrow(() -> {
			logger.error("Position not found with ID: {}", id);
			return new PositionAlreadyExistsException(AppConstants.POSITION_NOT_FOUND_BY_ID + id);
		});

		// Step 2: Check name uniqueness (only if name has changed)
		if (!existingEntity.getName().equalsIgnoreCase(positionRequest.getName())) {
			positionRepository.findByName(positionRequest.getName()).ifPresent(pos -> {
				logger.warn("Position name already exists: {}", positionRequest.getName());
				throw new PositionAlreadyExistsException(
						AppConstants.ERROR_POSITION_ALREADY_FOUND + positionRequest.getName());
			});
		}

		// Step 3: Update entity fields
		existingEntity.setName(positionRequest.getName());
		existingEntity.setDescription(positionRequest.getDescription());
		existingEntity.setActive(positionRequest.isActive()); // ✅ Now handles active flag too

		// Step 4: Save and log
		Position updatedEntity = positionRepository.save(existingEntity);
		logger.info("Position updated successfully with ID: {}", updatedEntity.getId());

		// Step 5: Return DTO response
		return positionMapper.toResponse(updatedEntity);
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public Page<PositionResponse> getPositions(String name, Boolean active, int page, int size) {

	    // Apply default & max limits
	    int pageNumber = Math.max(page, AppConstants.DEFAULT_PAGE_NUMBER);
	    int pageSize = Math.min(size, AppConstants.MAX_PAGE_SIZE);

	    // Default sorting by name ascending
	    PageRequest pageable = PageRequest.of(pageNumber, pageSize, Sort.by("name").ascending());

	    Page<Position> positions = positionRepository.findByFilters(name, active, pageable);

	    // Map entities to response DTO
	    return positions.map(positionMapper::toResponse);
	}



}
