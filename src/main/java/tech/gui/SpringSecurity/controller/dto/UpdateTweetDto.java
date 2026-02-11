package tech.gui.SpringSecurity.controller.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateTweetDto(
        @NotBlank(message = "O conteúdo do tweet é obrigatório")
        String content
) {}