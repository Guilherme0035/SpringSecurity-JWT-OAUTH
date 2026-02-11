package tech.gui.SpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.gui.SpringSecurity.controller.dto.TweetResponse;
import tech.gui.SpringSecurity.entities.Role;
import tech.gui.SpringSecurity.entities.Tweet;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, Long> {

}
