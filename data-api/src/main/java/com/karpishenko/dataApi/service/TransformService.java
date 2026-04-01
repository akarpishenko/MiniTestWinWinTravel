package com.karpishenko.dataApi.service;

import com.karpishenko.dataApi.dto.ResultDto;
import com.karpishenko.dataApi.dto.TextDto;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@NoArgsConstructor
public class TransformService {

    public ResultDto transform(TextDto textDto) {
        return new ResultDto( new StringBuilder(textDto.getText()).reverse().toString().toUpperCase());
    }

}
