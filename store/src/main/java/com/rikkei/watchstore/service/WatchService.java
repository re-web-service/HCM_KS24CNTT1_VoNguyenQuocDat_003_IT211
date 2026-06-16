package com.rikkei.watchstore.service;

import com.rikkei.watchstore.dto.request.WatchDTORequest;

import com.rikkei.watchstore.entity.Watch;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface WatchService {
    List<WatchDTORequest> getWatch();
    PageImpl<WatchDTORequest> getWatchPage(Integer page, Integer pageSize);
    WatchDTORequest insertWatch(WatchDTORequest watchDTORequest);
    WatchDTORequest updateWatch(Long id, WatchDTORequest watchDTORequest);
    WatchDTORequest deleteWatch (Long id);
}
