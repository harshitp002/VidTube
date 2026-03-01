package com.youtube.dtos;

import com.youtube.entities.User;

import java.time.Instant;

public record PlaylistDto(
        Long playlistId,
        String playlistName,
        String description,
        Boolean visibility,
        Long userId,
        User user,
        Instant createdAt,
        Instant updatedAt
) {
}
