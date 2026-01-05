package com.pm.pollmngmt.repositories;

import com.pm.pollmngmt.entities.Poll;
import com.pm.pollmngmt.entities.PollOption;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PollRepository extends MongoRepository<Poll, String> {
}
