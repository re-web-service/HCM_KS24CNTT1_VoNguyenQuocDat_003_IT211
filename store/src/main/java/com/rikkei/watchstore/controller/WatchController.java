package com.rikkei.watchstore.controller;

import com.rikkei.watchstore.dto.respone.ApiDTORespone;
import com.rikkei.watchstore.dto.respone.WatchDTORespone;
import com.rikkei.watchstore.service.WatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/watches")
@RequiredArgsConstructor
public class WatchController {

    @GetMapping
    public ResponseEntity<ApiDTORespone<List<WatchDTORespone>>> getWatch();
    return new ResponseEntity<> (new WatchDTORespone<> (
            true, "Lay danh sach thanh cong",
            WatchService.getWatch(),
            null,
            HttpStatus OK
            HttpStatus OK);
            )

}
