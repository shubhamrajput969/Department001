package it.nxtvision.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import it.nxtvision.constrants.AppConstants;
import it.nxtvision.entity.PositionEntity;
import it.nxtvision.exception.PositionAlreadyExistsException;
import it.nxtvision.mapper.PositionMapper;
import it.nxtvision.payload.request.PositionRequest;
import it.nxtvision.payload.response.PositionResponse;
import it.nxtvision.repository.PositionRepository;

@Service
public class PositionServiceImp implements PositionService{
	
private static final Logger logger = LoggerFactory.getLogger(PositionServiceImp.class);
	
	public final PositionRepository positionRepository;
	public final PositionMapper positionMapper;
	

       public PositionServiceImp(PositionRepository positionRepository, PositionMapper positionMapper) {
		super();
		this.positionRepository = positionRepository;
		this.positionMapper = positionMapper;
	}

	   @Override
	    public PositionResponse createPosition(PositionRequest positionRequest) {
    	logger.info("Position payload received: {}", positionRequest);
		logger.info("Creating position: s{}", positionRequest.getName());

		positionRepository.findByName(positionRequest.getName()).ifPresent(existing -> {
			throw new PositionAlreadyExistsException(AppConstants.ERROR_POSITION_ALREADY_FOUND + positionRequest.getName());
		});

		PositionEntity entity = positionMapper.toEntity(positionRequest);
		

		PositionEntity saved = positionRepository.save(entity);
		logger.info("user created with ID: {}", saved.getId());
		return positionMapper.toResponse(saved);
        }
    
		@Override
		public PositionResponse getPositionById(Long positionId) {
			logger.info("Fetching position with id:" + positionId);
			
			PositionEntity position = positionRepository.findById(positionId).orElseThrow(()-> 
			new RuntimeException("Position not found with id:" + positionId));
			
			return positionMapper.toResponse(position);
		}
		
		@Override
		public List<PositionResponse>getAllPositions(){
			logger.info("Fetching all Position..");
			List<PositionEntity> position = positionRepository.findAll();
			return position.stream()
					.map(positionMapper::toResponse)
					.collect(Collectors.toList());
		}
		
		// UPDATE
	    @Override
	    public PositionResponse updatePosition(Long positionId, PositionRequest positionRequest) {
	        logger.info("Updating Position with id: {}", positionId);

	        PositionEntity position = positionRepository.findById(positionId)
	                .orElseThrow(() -> new RuntimeException("Position not found with id: " + positionId));

	        position.setName(positionRequest.getName());
	        //position.setDescription(positionRequest.getDescription());

	        PositionEntity updated = positionRepository.save(position);

	        return positionMapper.toResponse(updated);
	    }

	    // DELETE
	    @Override
	    public PositionResponse deletePosition(Long positionId) {
	        PositionEntity position = positionRepository.findById(positionId)
	                .orElseThrow(() -> new RuntimeException("Position not found with id: " + positionId));

	        positionRepository.delete(position);

	        return positionMapper.toResponse(position); 
	    }
		// TODO Auto-generated method stub

}
