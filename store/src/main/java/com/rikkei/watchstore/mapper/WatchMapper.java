package com.rikkei.watchstore.mapper;

import com.rikkei.watchstore.dto.request.WatchDTORequest;
import com.rikkei.watchstore.entity.Watch;
import org.springframework.stereotype.Component;

@Component
public class WatchMapper {
    public WatchDTORequest dtoToMapper(WatchDTORequest watchDTORequest) {
        return WatchDTORequest.builder()
                .model_name(watchDTORequest.getModel_name())
                .brand(watchDTORequest.getBrand())
                .price(watchDTORequest.getPrice())
                .isdeleted(watchDTORequest.isIsdeleted())
                .build();
    }
}
