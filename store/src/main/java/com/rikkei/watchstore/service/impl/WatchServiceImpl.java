package com.rikkei.watchstore.service.impl;

import com.rikkei.watchstore.dto.request.WatchDTORequest;
import com.rikkei.watchstore.entity.Watch;
import com.rikkei.watchstore.mapper.WatchMapper;
import com.rikkei.watchstore.repository.WatchRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.concurrent.TimeUnit;

@Service
public class WatchServiceImpl implements WatchService {

    private WatchRepository watchRepository;

    public Page<String> getWatchPage(Integer page, Integer pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);

        return new PageImpl<>(result, list.getWatchPage, list.getTotalElement());
    }

    @Override
    public WatchDTORequest insertWatch(WatchDTORequest watchDTORequest) {
        Watch watch = WatchMapper.dtoTOMapper(watchDTORequest);
        Watch result = watchRepository.save(watch);
        return
    }

    @Override
    public void close() throws IOException {

    }

    @Override
    public WatchKey poll() {
        return null;
    }

    @Override
    public WatchKey poll(long timeout, TimeUnit unit) throws InterruptedException {
        return null;
    }

    @Override
    public WatchKey take() throws InterruptedException {
        return null;
    }
}
