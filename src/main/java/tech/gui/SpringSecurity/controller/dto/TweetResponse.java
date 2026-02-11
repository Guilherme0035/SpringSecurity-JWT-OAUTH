package tech.gui.SpringSecurity.controller.dto;

import java.sql.Timestamp;

public record TweetResponse(Long id, String createdBy, String content, Timestamp timestamp){
}
