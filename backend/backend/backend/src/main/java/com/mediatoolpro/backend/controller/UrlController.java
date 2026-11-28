
package com.mediatoolpro.backend.controller;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.mediatoolpro.backend.service.InstagramEmbedService;
import com.mediatoolpro.backend.service.InstagramUrlService;
import com.mediatoolpro.backend.dto.InstagramUrlRequest;



import com.mediatoolpro.backend.dto.UrlRequest;
import com.mediatoolpro.backend.entity.UrlHistory;
import com.mediatoolpro.backend.service.UrlHistoryService;

@RestController
@RequestMapping("/api/url")
@CrossOrigin(origins = "http://localhost:5173")

public class UrlController {
	
	private final InstagramEmbedService instagramEmbedService;

	private final UrlHistoryService service;
	private final InstagramUrlService instagramUrlService;
	
	
	public UrlController(
	        UrlHistoryService service,
	        InstagramUrlService instagramUrlService,
	        InstagramEmbedService instagramEmbedService) {

	    this.service = service;
	    this.instagramUrlService = instagramUrlService;
	    this.instagramEmbedService = instagramEmbedService;
	}

	
    

    // 1. Validate URL and Save History

    @PostMapping("/validate")
    public Map<String, Object> validateUrl(
            @Valid @RequestBody UrlRequest request) {

        String url = request.getUrl();

        UrlHistory history = new UrlHistory();

        history.setUrl(url);
        history.setValid(true);
        history.setMessage("URL format is valid");

        UrlHistory saved = service.saveHistory(history);

        return Map.of(
                "id", saved.getId(),
                "url", saved.getUrl(),
                "valid", saved.isValid(),
                "message", saved.getMessage(),
                "createdAt", saved.getCreatedAt()
        );
    }
    
    
    

    // 2. Get All History

    @GetMapping("/history")
    public List<UrlHistory> getAllHistory() {
        return service.getAllHistory();
    }

    // 3. Get History By ID

    @GetMapping("/history/{id}")
    public Map<String, Object> getHistoryById(
            @PathVariable Long id) {

        UrlHistory history = service.getHistoryById(id);

        if (history == null) {
            return Map.of(
                    "message", "URL History not found",
                    "id", id
            );
        }

        return Map.of(
                "id", history.getId(),
                "url", history.getUrl(),
                "valid", history.isValid(),
                "message", history.getMessage(),
                "createdAt", history.getCreatedAt()
        );
    }

    // 4. Update History

    @PutMapping("/history/{id}")
    public ResponseEntity<Map<String, Object>> updateHistory(
            @PathVariable Long id,
            @RequestBody UrlHistory updatedData) {

        UrlHistory updated = service.updateHistory(id, updatedData);

        if (updated == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "message", "URL History not found",
                            "id", id
                    ));
        }

        return ResponseEntity.ok(
                Map.of(
                        "id", updated.getId(),
                        "url", updated.getUrl(),
                        "valid", updated.isValid(),
                        "message", updated.getMessage(),
                        "createdAt", updated.getCreatedAt()
                )
        );
    }

    // 5. Delete History
    
    
    
 // 6. Detect Instagram URL

    @PostMapping("/detect")
    public ResponseEntity<Map<String, Object>> detectInstagramUrl(
            @Valid @RequestBody InstagramUrlRequest request) {

        Map<String, Object> result =
                instagramUrlService.detectUrlType(request.getUrl());

        return ResponseEntity.ok(result);
        
        
    }

    @DeleteMapping("/history/{id}")
    public ResponseEntity<Map<String, Object>> deleteHistory(
            @PathVariable Long id) {

        boolean deleted = service.deleteHistory(id);

        if (!deleted) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "message", "URL History not found",
                            "id", id
                    ));
        }

        return ResponseEntity.ok(
                Map.of(
                        "message", "URL History deleted successfully",
                        "id", id
                )
        );
    }
    

@PostMapping("/embed")
public ResponseEntity<Map> getInstagramEmbed(
        @RequestBody InstagramUrlRequest request) {

    try {
        Map<String, Object> detected =
                instagramUrlService.detectUrlType(request.getUrl());

        String type = (String) detected.get("type");

        if (!Boolean.TRUE.equals(detected.get("valid"))
                || (!"POST".equals(type) && !"REEL".equals(type))) {

            return ResponseEntity.badRequest().body(
                Map.of("message", "Only public Instagram posts and reels are supported")
            );
        }

        Map result =
                instagramEmbedService.getInstagramEmbed(request.getUrl());

        return ResponseEntity.ok(result);

    } catch (Exception e) {
        return ResponseEntity.badRequest().body(
            Map.of("message", "Unable to fetch Instagram embed")
        );
    }
}

}
