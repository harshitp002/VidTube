package com.youtube.dtos;

import com.youtube.entities.Playlist;
import com.youtube.entities.Video;

import java.time.Instant;

public record PlaylistVideoDto(
        Long id,
        Long userId,
        Long playlistId,
        Playlist playlist,
        Long videoId,
        Video video,
        Integer position,
        Instant createdAt,
        Instant updatedAt
) {
}
