package com.karpishenko.dataApi.serviceTest;

import com.karpishenko.dataApi.dto.ResultDto;
import com.karpishenko.dataApi.dto.TextDto;
import com.karpishenko.dataApi.service.TransformService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransformServiceTest {
    private TransformService transformService = new TransformService();

    @Test
    public void shouldReverseToUpperCaseText() {
        TextDto textDto = new TextDto("new");
        ResultDto resultDto = new ResultDto("WEN");
        assertEquals(resultDto.getResult(), transformService.transform(textDto).getResult());
    }

    @Test
    public void shouldHandleBlankTextInput() {
        TextDto textDto = new TextDto("");
        ResultDto resultDto = new ResultDto("");
        assertEquals(resultDto.getResult(), transformService.transform(textDto).getResult());

    }

    @Test
    void shouldHandleLongTextInput() {
        String longText = "a".repeat(1000);
        TextDto input = new TextDto(longText);

        String result = transformService.transform(input).getResult();

        String expected = new StringBuilder(longText)
                .reverse()
                .toString()
                .toUpperCase();

        assertEquals(expected, result);
    }

    @Test
    void shouldHandleSpecialCharacters() {
        TextDto input = new TextDto("!@# abc 123");

        String result = transformService.transform(input).getResult();
        assertEquals("321 CBA #@!", result);
    }
}
