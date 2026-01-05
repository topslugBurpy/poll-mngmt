package com.pm.pollmngmt.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.List;

@Data
@Builder
public class RequestPollDto {
    private String id;
    @NotNull
    private String title;

    @NotNull
    @NotEmpty
    private List<PollOptionDto> pollOptions;


    @Data
    @Builder
    public static class PollOptionDto {

        private String optionId;

        @NotNull
        private String pollOptionName;
    }
}


