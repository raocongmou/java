package com.project.ftcsp.dec.server.controller;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.project.ftcsp.dec.server.entity.*;
import com.project.ftcsp.dec.server.service.DecServerService;
import com.project.ftcsp.dec.server.service.impl.DecHandleFileServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.encrypt.annotation.ApiEncrypt;
import org.springframework.http.HttpEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dec")
@Slf4j
public class RemoteDecServerController {


    private DecServerService decServerService;

    private DecHandleFileServiceImpl decHandleFileServiceImpl;


    public RemoteDecServerController(DecServerService decServerService, DecHandleFileServiceImpl decHandleFileServiceImpl) {
        this.decServerService = decServerService;
        this.decHandleFileServiceImpl = decHandleFileServiceImpl;
    }

    @GetMapping("/healthCheck")
    public String healthCheck() {
        return "ok";
    }


    @PostMapping("/decHead/save")
    @ApiEncrypt
    public HttpEntity<String> saveEntity(@RequestBody DecHeadEntity entity) {
        try {
            decServerService.saveEntity(entity);
            return new HttpEntity<>("ok");
        } catch (Exception e) {
            log.error("saveEntity error", e);
            return new HttpEntity<>(e.getMessage());
        }


    }


    @PostMapping("/decResult/save")
    @ApiEncrypt
    public HttpEntity<String> saveResultEntity(@RequestBody DecResultEntity entity) {
        try {
            decServerService.saveResultEntity(entity);
            return new HttpEntity<>("ok");
        } catch (Exception e) {
            log.error("saveEntity error", e);
            return new HttpEntity<>(e.getMessage());
        }
    }


    @PostMapping("/decHead/update")
    @ApiEncrypt
    public HttpEntity<String> tryUpdateIeDate(@RequestBody UpdateIeDateEntity entity) {
        try {
            decServerService.tryUpdateIeDate(entity.getEntryId(), entity.getIeDate());
            return new HttpEntity<>("ok");
        } catch (Exception e) {
            log.error("saveEntity error", e);
            return new HttpEntity<>(e.getMessage());
        }
    }


    @PostMapping("/decJsonTxrnDecHead/saveOrUpdate")
    @ApiEncrypt
    public HttpEntity<String> saveOrUpdate(@RequestBody DecJsonTxrnDecHeadEntity entity) {
        try {
            decServerService.saveOrUpdate(entity);
            return new HttpEntity<>("ok");
        } catch (Exception e) {
            log.error("saveEntity error", e);
            return new HttpEntity<>(e.getMessage());
        }
    }


    @PostMapping("/decJsonTxrnDecList/updateOrInsert")
    @ApiEncrypt
    public HttpEntity<String> updateOrInsert(@RequestBody DecJsonTxrnDecListEntity entity) {
        try {
            decServerService.updateOrInsert(entity);
            return new HttpEntity<>("ok");
        } catch (Exception e) {
            log.error("saveEntity error", e);
            return new HttpEntity<>(e.getMessage());
        }
    }

    @PostMapping("/decFileHandle/save")
    @ApiEncrypt
    @DS("kingbase")
    public HttpEntity<String> saveDecHandleFileLogEntity(@RequestBody DecHandleFileLogEntity entity) {
        try {
            decHandleFileServiceImpl.saveEntity(entity);
            return new HttpEntity<>("ok");
        } catch (Exception e) {
            log.error("saveEntity error", e);
            return new HttpEntity<>(e.getMessage());
        }
    }

    @PostMapping("/decJsonFtTxrnDec/save")
    @ApiEncrypt
    public HttpEntity<String> saveDecJsonFtTxrnDec(@RequestBody DecJsonFtTxrnDecEntity entity) {
        try {
            decServerService.saveDecJsonFtTxrnDecEntity(entity);
            return new HttpEntity<>("ok");
        } catch (Exception e) {
            log.error("saveEntity error", e);
            HttpEntity<String> stringHttpEntity = new HttpEntity<>(e.getMessage());
            return stringHttpEntity;
        }
    }

}
