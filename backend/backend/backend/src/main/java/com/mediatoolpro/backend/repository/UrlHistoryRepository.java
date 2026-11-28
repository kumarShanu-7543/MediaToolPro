
package com.mediatoolpro.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mediatoolpro.backend.entity.UrlHistory;

@Repository
public interface UrlHistoryRepository
        extends JpaRepository<UrlHistory, Long> {

}
