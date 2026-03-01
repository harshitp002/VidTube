package com.youtube.controllers;

import com.youtube.dtos.PlaylistDto;
import com.youtube.dtos.PlaylistVideoDto;
import com.youtube.services.PlaylistService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlist")
public class PlaylistControllers {

    private final PlaylistService playlistService;

    public PlaylistControllers(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @PostMapping("/create-playlist")
    public ResponseEntity<Boolean> createPlaylist(@RequestBody PlaylistDto playlistDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(playlistService.createPlaylist(playlistDto));
    }

    @PostMapping("/add-video-playlist")
    public ResponseEntity<Boolean> addVideoToPlaylist(@RequestBody PlaylistVideoDto playlistVideoDto) {
        return ResponseEntity.ok(playlistService.addVideoToPlaylist(playlistVideoDto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<PlaylistDto>> getAllPlaylistByUser() {
        return ResponseEntity.ok(playlistService.getAllPlaylistByUser());
    }
}
