package com.youtube.services;

import com.youtube.dtos.PlaylistDto;
import com.youtube.dtos.PlaylistVideoDto;
import com.youtube.entities.User;

import java.util.List;

public interface PlaylistService {

    boolean createPlaylist(PlaylistDto playlistDto);

    boolean addVideoToPlaylist(PlaylistVideoDto playlistVideoDto);

    boolean updatePlaylist(PlaylistDto playlistDto);

    boolean deletePlaylist(Long playlistId);

    List<PlaylistDto> getAllPlaylistByUser();

    PlaylistDto getPlaylistByUser(User user, Long playlistId);
}
