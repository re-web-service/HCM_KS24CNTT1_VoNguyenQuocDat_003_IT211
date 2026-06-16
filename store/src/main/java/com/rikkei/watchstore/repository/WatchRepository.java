package com.rikkei.watchstore.repository;

import com.rikkei.watchstore.entity.Watch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface WatchRepository extends JpaRepository<Watch, Long> {
}
