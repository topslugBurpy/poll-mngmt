package com.pm.pollmngmt.entities;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Builder
@Document(collection = "poll_options")
@AllArgsConstructor
@NoArgsConstructor
public class PollOption {

    @Id
    private String id;

    @NotNull
    private String optionName;

    private Integer count;
}
