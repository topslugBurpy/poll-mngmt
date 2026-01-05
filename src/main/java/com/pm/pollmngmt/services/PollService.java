package com.pm.pollmngmt.services;


import com.pm.pollmngmt.dto.RequestPollDto;
import com.pm.pollmngmt.entities.Poll;

import com.pm.pollmngmt.repositories.PollRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
@AllArgsConstructor
public class PollService {

    private PollRepository pollRepository;

    public String createPoll(RequestPollDto dto) {
        ModelMapper modelMapper = new ModelMapper();
        System.out.println("create poll");
        Poll poll = modelMapper.map(dto, Poll.class);
        pollRepository.save(poll);
        return "Poll has been created";
    }

    public Poll getPollById(String id) {
        return pollRepository.findById(id).orElse(null);

    }

    public Optional<?> deletePollById(String id) {
        if (pollRepository.findById(id).isPresent()) {
            pollRepository.deleteById(id);
            return Optional.of(pollRepository.findById(id).get());
        }
        else {
            return Optional.empty();
        }
    }

//    public static void main(String[] args) {
//        double num = 4;
//        double dem = 33;
//        double ans = num/dem;
//        System.out.println(ans);
//    }

}
