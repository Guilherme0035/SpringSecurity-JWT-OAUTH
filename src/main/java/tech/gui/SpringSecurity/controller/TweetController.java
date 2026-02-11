package tech.gui.SpringSecurity.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import tech.gui.SpringSecurity.controller.dto.CreateTweetDto;
import tech.gui.SpringSecurity.controller.dto.TweetResponse;
import tech.gui.SpringSecurity.controller.dto.UpdateTweetDto;
import tech.gui.SpringSecurity.entities.Tweet;
import tech.gui.SpringSecurity.entities.User;
import tech.gui.SpringSecurity.repository.TweetRepository;
import tech.gui.SpringSecurity.repository.UserRepository;
import tech.gui.SpringSecurity.service.TweetService;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
public class TweetController {

    @Autowired
    private TweetRepository tweetRepository;

    @Autowired
    private TweetService tweetService;

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/tweet")
    public ResponseEntity<TweetResponse> createdTweet(@RequestBody CreateTweetDto dto,
                                                      JwtAuthenticationToken token) {
       var tweet = tweetService.createdTweet(dto,token);
       return ResponseEntity.ok(tweet);
    }

    @GetMapping("/feed")
    public ResponseEntity<Page<TweetResponse>> allTweets(@RequestParam(value = "page",defaultValue = "0") int page,
                                                         @RequestParam(value = "pageSize", defaultValue = "10") int pageSize){
        var tweets = tweetService.feed(page, pageSize);
        return ResponseEntity.ok(tweets);
    }

    @DeleteMapping("/tweet/{id}")
    public ResponseEntity<Void> deletedTweetFindById (@PathVariable Long id, JwtAuthenticationToken token){
        tweetService.deletedTweet(id,token);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/tweet/{id}")
    public ResponseEntity<UpdateTweetDto> updateTweet(@PathVariable Long id, @RequestBody @Valid UpdateTweetDto body,
                                                      JwtAuthenticationToken token) {
        var dto = tweetService.updateTweet(id, body, token);
        return ResponseEntity.ok(dto);
    }

}


