package com.example.q2_mediaplayer;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    MediaPlayer audioPlayer;
    VideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 1. SETUP AUDIO ---
        audioPlayer = MediaPlayer.create(this, R.raw.song);

        Button btnAudioPlay = findViewById(R.id.btnAudioPlay);
        Button btnAudioPause = findViewById(R.id.btnAudioPause);
        Button btnAudioStop = findViewById(R.id.btnAudioStop);
        Button btnAudioRestart = findViewById(R.id.btnAudioRestart);

        btnAudioPlay.setOnClickListener(v -> audioPlayer.start());
        btnAudioPause.setOnClickListener(v -> audioPlayer.pause());
        btnAudioStop.setOnClickListener(v -> {
            audioPlayer.stop();
            try {
                audioPlayer.prepare();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        btnAudioRestart.setOnClickListener(v -> {
            audioPlayer.seekTo(0);
            audioPlayer.start();
        });

        // --- 2. SETUP VIDEO ---
        videoView = findViewById(R.id.videoView);
        EditText etVideoUrl = findViewById(R.id.etVideoUrl);
        Button btnLoadUrl = findViewById(R.id.btnLoadUrl);

        // Keep the local downloaded video as the default so it works even if the firewall blocks you!
        String localVideoPath = "android.resource://" + getPackageName() + "/" + R.raw.myvideo;
        videoView.setVideoURI(Uri.parse(localVideoPath));

        // Logic for the new Load URL button (WITH THE FIX)
        btnLoadUrl.setOnClickListener(v -> {
            String customUrl = etVideoUrl.getText().toString().trim();
            if (!customUrl.isEmpty()) {
                // Try to load the internet URL
                videoView.setVideoURI(Uri.parse(customUrl));
                Toast.makeText(MainActivity.this, "Loading URL...", Toast.LENGTH_SHORT).show();
            } else {
                // FALLBACK: If the box is empty, reload the local video!
                videoView.setVideoURI(Uri.parse(localVideoPath));
                videoView.start();
                Toast.makeText(MainActivity.this, "Switched back to local video", Toast.LENGTH_SHORT).show();
            }
        });

        // Video Playback Controls
        Button btnVideoPlay = findViewById(R.id.btnVideoPlay);
        Button btnVideoPause = findViewById(R.id.btnVideoPause);
        Button btnVideoStop = findViewById(R.id.btnVideoStop);
        Button btnVideoRestart = findViewById(R.id.btnVideoRestart);

        btnVideoPlay.setOnClickListener(v -> videoView.start());
        btnVideoPause.setOnClickListener(v -> videoView.pause());
        btnVideoStop.setOnClickListener(v -> {
            videoView.stopPlayback();
            videoView.resume(); // Resets to the beginning
        });
        btnVideoRestart.setOnClickListener(v -> {
            videoView.seekTo(0);
            videoView.start();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Clean up the audio memory when the app closes
        if (audioPlayer != null) {
            audioPlayer.release();
        }
    }
}