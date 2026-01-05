package com.pm.pollmngmt.controllers;

import com.pm.pollmngmt.dto.RequestPollDto;
import com.pm.pollmngmt.entities.Poll;
import com.pm.pollmngmt.services.PollService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/api/poll")
public class PollController {

    private PollService pollService;

    @PostMapping("/create")
    public ResponseEntity<String> createPoll(@RequestBody RequestPollDto dto) {
        System.out.println("new poll");
        return ResponseEntity.ok(pollService.createPoll(dto));
    }

    @GetMapping("poll/{id}")
    public ResponseEntity<Poll> getPollById(@PathVariable String id) {
        if(pollService.getPollById(id) != null) {
            return ResponseEntity.ok(pollService.getPollById(id));
        }
        return  ResponseEntity.notFound().build();

    }

    @DeleteMapping("poll/{id}")
    public ResponseEntity<?> deletePollById(@PathVariable String id) {
        return ResponseEntity.of(pollService.deletePollById(id));
    }

//    @PutMapping("/update-option/{id}")
//    public ResponseEntity<?>  updatePollOption(@PathVariable String id) {
//        return ResponseEntity.ok(pollService.updatePollCount(id));
//    }
}
