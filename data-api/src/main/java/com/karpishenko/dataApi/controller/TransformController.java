package com.karpishenko.dataApi.controller;

import com.karpishenko.dataApi.dto.ResultDto;
import com.karpishenko.dataApi.dto.TextDto;
import com.karpishenko.dataApi.service.TransformService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/transform")
public class TransformController {
    @Autowired
    private  TransformService transformService;

    @Value("${internal.token}")
    private String internalToken;

    public TransformController (){
        this.transformService = new TransformService();
    }


    @PostMapping
    public ResultDto transformText(@RequestHeader(value = "X-Internal-Token", required = false) String headerToken,
                                   @Valid @RequestBody TextDto textDto) {
        System.out.println(textDto);
        if (headerToken == null || !headerToken.equals(internalToken)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid token");
        }
        ResultDto resultDto = transformService.transform(textDto);
        return resultDto;
    }
}
