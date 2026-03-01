package com.youtube.services.impl;

import com.youtube.dtos.PlaylistDto;
import com.youtube.dtos.PlaylistVideoDto;
import com.youtube.entities.Playlist;
import com.youtube.entities.PlaylistVideo;
import com.youtube.entities.User;
import com.youtube.entities.Video;
import com.youtube.repositories.PlaylistRepository;
import com.youtube.repositories.PlaylistVideoRepository;
import com.youtube.repositories.VideoRepository;
import com.youtube.services.PlaylistService;
import com.youtube.utils.AuthUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class PlaylistServiceImpl implements PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final PlaylistVideoRepository playlistVideoRepository;
    private final AuthUtils authUtils;
    private final VideoRepository videoRepository;

    public PlaylistServiceImpl(PlaylistRepository playlistRepository, PlaylistVideoRepository playlistVideoRepository, AuthUtils authUtils, VideoRepository videoRepository) {
        this.playlistRepository = playlistRepository;
        this.playlistVideoRepository = playlistVideoRepository;
        this.authUtils = authUtils;
        this.videoRepository = videoRepository;
    }

    @Override
    public boolean createPlaylist(PlaylistDto playlistDto) {
        var user = authUtils.getCurrentAuthenticatedUser();

        var playlist = Playlist.builder()
                .playlistName(playlistDto.playlistName())
                .description(playlistDto.description())
                .visibility(playlistDto.visibility())
                .user(user)
                .build();

        playlistRepository.save(playlist);

        return true;
    }

    @Override
    public boolean addVideoToPlaylist(PlaylistVideoDto playlistVideoDto) {
        Playlist playlist = playlistRepository.findById(playlistVideoDto.playlistId())
                .orElseThrow(() -> new RuntimeException("Playlist NOT Exists!"));

        Video video = videoRepository.findById(playlistVideoDto.videoId())
                .orElseThrow(() -> new RuntimeException("Video not found!"));

        var user = authUtils.getCurrentAuthenticatedUser();

        if (!Objects.equals(playlist.getUser(), user)) {
            throw new RuntimeException("Permission Denied");
        }

        var playlistVideo = PlaylistVideo.builder()
                .playlist(playlist)
                .video(video)
                .position(playlistVideoDto.position())
                .build();

        playlistVideoRepository.save(playlistVideo);

        return true;
    }

    @Override
    public boolean updatePlaylist(PlaylistDto playlistDto) {
        return false;
    }

    @Override
    public boolean deletePlaylist(Long playlistId) {
        return false;
    }

    @Override
    public List<PlaylistDto> getAllPlaylistByUser() {
        var user = authUtils.getCurrentAuthenticatedUser();

        List<Playlist> playlists = playlistRepository.findAllByUser(user);

        user.setPassword(null);
        user.setRefreshToken(null);
        user.setRefreshTokenExpiry(null);
        return playlists.stream()
                .map(playlist -> new PlaylistDto(
                        playlist.getPlaylistId(),
                        playlist.getPlaylistName(),
                        playlist.getDescription(),
                        playlist.isVisibility(),
                        user.getUserId(),
                        null,
                        playlist.getCreatedAt(),
                        playlist.getUpdatedAt()
                )).toList();
    }

    @Override
    public PlaylistDto getPlaylistByUser(User user, Long playlistId) {
        return null;
    }
}
