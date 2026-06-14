package com.example.naomix;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private boolean isPlaying = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        Song song = (Song) getIntent().getSerializableExtra("SONG");

        ImageView imgCover = findViewById(R.id.imgPlayerCover);
        TextView tvTitle = findViewById(R.id.tvPlayerTitle);
        TextView tvArtist = findViewById(R.id.tvPlayerArtist);
        ImageView btnPlayPause = findViewById(R.id.btnPlayPause);

        if (song != null) {
            tvTitle.setText(song.getTitle());
            tvArtist.setText(song.getArtist());
            imgCover.setImageResource(song.getCoverImage());

            mediaPlayer = MediaPlayer.create(this, song.getAudioFile());
            mediaPlayer.start();

            btnPlayPause.setOnClickListener(v -> {
                if (isPlaying) {
                    mediaPlayer.pause();
                    btnPlayPause.setImageResource(android.R.drawable.ic_media_play);
                } else {
                    mediaPlayer.start();
                    btnPlayPause.setImageResource(android.R.drawable.ic_media_pause);
                }
                isPlaying = !isPlaying;
            });
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
    }
}