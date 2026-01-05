package com.pm.pollmngmt.entities;



import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Builder
@Document(collection = "polls")
@AllArgsConstructor
@NoArgsConstructor
public class Poll {
    @Id
    private String id;

    @NotNull
    private String title;

    @NotNull
    private List<PollOption> options;

}
