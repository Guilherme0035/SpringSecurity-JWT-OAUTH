package tech.gui.SpringSecurity.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tech.gui.SpringSecurity.controller.dto.CreateTweetDto;
import tech.gui.SpringSecurity.controller.dto.TweetResponse;
import tech.gui.SpringSecurity.controller.dto.UpdateTweetDto;
import tech.gui.SpringSecurity.entities.Role;
import tech.gui.SpringSecurity.entities.Tweet;
import tech.gui.SpringSecurity.entities.User;
import tech.gui.SpringSecurity.repository.TweetRepository;
import tech.gui.SpringSecurity.repository.UserRepository;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Optional;

@Service
public class TweetService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TweetRepository tweetRepository;


    public TweetResponse createdTweet(CreateTweetDto dto, JwtAuthenticationToken token) {
        var user = userRepository.findById(Long.valueOf(token.getName()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));

        var tweet = new Tweet();
        tweet.setUser(user);
        tweet.setContent(dto.content());

        tweet = tweetRepository.save(tweet);

        return new TweetResponse(
                tweet.getId(),
                tweet.getUser().getUsername(),
                tweet.getContent(),
                Timestamp.from(Instant.now())
        );
    }

    public Tweet tweetById(Long id) {
        Optional<Tweet> tweet = tweetRepository.findById(id);
        return tweet.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tweet não encontrada"));
    }


    public Page<TweetResponse> feed(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);

        return tweetRepository.findAll(pageable)
                .map(tweet -> new TweetResponse(
                        tweet.getId(),
                        tweet.getUser().getUsername(),
                        tweet.getContent(),
                        Timestamp.from(tweet.getCreationTimeStamp())
                ));
    }


    public boolean tweetEquals(Long id, JwtAuthenticationToken token) {

        var findTweet = tweetById(id);
        Long tokenId = Long.valueOf(token.getName());

        if (findTweet.getUser().getId().equals(tokenId)) {
            return true;
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Você não pode editar / excluir tweets de outros usuários");
        }
    }


    public UpdateTweetDto updateTweet(Long id, UpdateTweetDto body, JwtAuthenticationToken token) {
        tweetEquals(id, token);

        if (body == null || body.content() == null || body.content().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O conteúdo do tweet é obrigatório");
        }

        var entity = tweetById(id);
        entity.setContent(body.content());

        var saved = tweetRepository.save(entity);

        return new UpdateTweetDto(saved.getContent());
    }


    @Transactional
    public void deletedTweet(Long id, JwtAuthenticationToken token){
        Optional<User> user = userRepository.findById(Long.valueOf(token.getName()));

        var isAdmin = user.get().getRoles().stream()
                .anyMatch(role -> role.getName().equals(Role.Values.ADMIN.name()));

       if (isAdmin || tweetEquals(id,token)){
           tweetRepository.deleteById(id);
       }
    }
}
