package it.nxtvision.controller;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.nxtvision.constrants.AppConstants;
import it.nxtvision.payload.request.PositionRequest;
import it.nxtvision.response.PositionResponse;
import it.nxtvision.service.PositionService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/positions")
@CrossOrigin(origins = "http://localhost:3000")

public class PositionController {

	
	private static final Logger logger = LoggerFactory.getLogger(PositionController.class);

    private final PositionService positionService;
	
    public PositionController(PositionService positionService) {
        this.positionService = positionService;
    }
    
    // ✅ Create a new position
    @PostMapping
//    @PreAuthorize("hasAuthority('CREATE_POSITION')")
    public ResponseEntity<PositionResponse> createPosition(@Valid @RequestBody PositionRequest request) {
        logger.info("API request received to create position: {}", request.getName());
        PositionResponse response = positionService.createPosition(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    // ✅ Get a position by ID
    @GetMapping("/{id}")
//    @PreAuthorize("hasAuthority('READ_POSITION')")
    public ResponseEntity<PositionResponse> getPositionById(@PathVariable Long id) {
        logger.info("API request received to fetch position with ID: {}", id);
        PositionResponse response = positionService.getPositionById(id);
        return ResponseEntity.ok(response);
    }
  
 // ✅ Update an existing position
    @PutMapping("/{id}")
//    @PreAuthorize("hasAuthority('UPDATE_POSITION')")
    public ResponseEntity<PositionResponse> updatePosition(
            @PathVariable Long id,
            @Valid @RequestBody PositionRequest request) {
        logger.info("API request received to update position with ID: {}", id);
        PositionResponse response = positionService.updatePosition(id, request);
        return ResponseEntity.ok(response);
    }
    

    /**
     * ✅ Delete position by ID
     */
    @DeleteMapping("/{id}")
//    @PreAuthorize("hasAuthority('DELETE_POSITION')")
    public ResponseEntity<Void> deletePosition(@PathVariable Long id) {
        logger.info("Deleting position with ID: {}", id);
        positionService.deletePosition(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

     
    @GetMapping
//    @PreAuthorize("hasAuthority('READ_POSITION')")
    public ResponseEntity<Page<PositionResponse>> getPositions(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Boolean active,
            @RequestParam(defaultValue = "" + AppConstants.DEFAULT_PAGE_NUMBER) int page,
            @RequestParam(defaultValue = "" + AppConstants.DEFAULT_PAGE_SIZE) int size) {

        Page<PositionResponse> response = positionService.getPositions(name, active, page, size);
        return ResponseEntity.ok(response);
    }
    
    
}
