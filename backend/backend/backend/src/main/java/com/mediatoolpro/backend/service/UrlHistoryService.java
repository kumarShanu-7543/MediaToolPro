
package com.mediatoolpro.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mediatoolpro.backend.entity.UrlHistory;
import com.mediatoolpro.backend.repository.UrlHistoryRepository;

@Service
public class UrlHistoryService {
	
	public UrlHistory updateHistory(Long id, UrlHistory updatedData) {

	    UrlHistory history = repository.findById(id).orElse(null);

	    if (history == null) {
	        return null;
	    }

	    history.setUrl(updatedData.getUrl());
	    history.setValid(updatedData.isValid());
	    history.setMessage(updatedData.getMessage());

	    return repository.save(history);
	}

    private final UrlHistoryRepository repository;

    public UrlHistoryService(UrlHistoryRepository repository) {
        this.repository = repository;
    }

    // Save URL History
    public UrlHistory saveHistory(UrlHistory history) {
        return repository.save(history);
    }

    // Get All URL History
    public List<UrlHistory> getAllHistory() {
        return repository.findAll();
    }

    // Get History By ID
    public UrlHistory getHistoryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Delete History
    public boolean deleteHistory(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
