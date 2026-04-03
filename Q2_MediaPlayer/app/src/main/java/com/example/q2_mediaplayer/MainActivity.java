package com.example.q2_mediaplayer;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;
    VideoView videoView;

    // The Google Test Video URL
    String videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 1. SETUP AUDIO ---
        mediaPlayer = MediaPlayer.create(this, R.raw.song);

        Button btnAudioPlay = findViewById(R.id.btnAudioPlay);
        Button btnAudioPause = findViewById(R.id.btnAudioPause);
        Button btnAudioStop = findViewById(R.id.btnAudioStop);
        Button btnAudioRestart = findViewById(R.id.btnAudioRestart);

        btnAudioPlay.setOnClickListener(v -> {
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        });

        btnAudioPause.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });

        btnAudioStop.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                // We have to recreate the media player after stopping it
                mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.song);
            }
        });

        btnAudioRestart.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                mediaPlayer.seekTo(0);
                mediaPlayer.start();
            }
        });


        // --- 2. SETUP VIDEO ---
        videoView = findViewById(R.id.videoView);
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.myvideo;
        Uri uri = Uri.parse(videoPath);
        videoView.setVideoURI(uri);

        Button btnVideoPlay = findViewById(R.id.btnVideoPlay);
        Button btnVideoPause = findViewById(R.id.btnVideoPause);
        Button btnVideoStop = findViewById(R.id.btnVideoStop);
        Button btnVideoRestart = findViewById(R.id.btnVideoRestart);

        btnVideoPlay.setOnClickListener(v -> videoView.start());

        btnVideoPause.setOnClickListener(v -> {
            if (videoView.isPlaying()) {
                videoView.pause();
            }
        });

        btnVideoStop.setOnClickListener(v -> {
            videoView.stopPlayback();
            videoView.setVideoURI(uri); // Reload the video buffer
        });

        btnVideoRestart.setOnClickListener(v -> {
            videoView.seekTo(0);
            videoView.start();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Clean up the memory when the app is closed
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}