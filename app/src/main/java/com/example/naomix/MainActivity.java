package com.example.naomix;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private MaterialCardView miniPlayer;
    private ImageView imgMiniCover, btnMiniPlay;
    private TextView tvMiniTitle, tvMiniArtist;
    private Song currentSong;
    
    private RecyclerView recyclerViewSongs, recyclerViewPlaylist, recyclerViewArtists, recyclerViewRecent, recyclerViewRecentPlaylist;
    private View layoutPlaylist;
    private NestedScrollView scrollSemua;
    private Chip chipSemua, chipPlaylist, chipArtis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewSongs = findViewById(R.id.recyclerViewSongs);
        recyclerViewPlaylist = findViewById(R.id.recyclerViewPlaylist);
        recyclerViewArtists = findViewById(R.id.recyclerViewArtists);
        recyclerViewRecent = findViewById(R.id.recyclerViewRecent);
        recyclerViewRecentPlaylist = findViewById(R.id.recyclerViewRecentPlaylist);
        layoutPlaylist = findViewById(R.id.layoutPlaylist);
        scrollSemua = findViewById(R.id.scrollSemua);
        
        chipSemua = findViewById(R.id.chipSemua);
        chipPlaylist = findViewById(R.id.chipPlaylist);
        chipArtis = findViewById(R.id.chipArtis);
        
        ImageView btnProfile = findViewById(R.id.btnProfile);

        miniPlayer = findViewById(R.id.miniPlayer);
        imgMiniCover = findViewById(R.id.imgMiniCover);
        tvMiniTitle = findViewById(R.id.tvMiniTitle);
        tvMiniArtist = findViewById(R.id.tvMiniArtist);
        btnMiniPlay = findViewById(R.id.btnMiniPlay);

        List<Song> allSongs = new ArrayList<>();
        allSongs.add(new Song("13", "LANY", R.drawable.cover_lany, R.raw.lany_13));
        allSongs.add(new Song("Malibu Nights", "LANY", R.drawable.cover_malibu_nights, R.raw.malibu_nights));
        allSongs.add(new Song("Grenade", "Bruno Mars", R.drawable.cover_grenade, R.raw.grenade));
        allSongs.add(new Song("Sweater Weather", "The Neighbourhood", R.drawable.cover_sweater_weather, R.raw.sweater_weather));
        allSongs.add(new Song("High Hopes", "Panic! At The Disco", R.drawable.high_hopes, R.raw.high_hopes));
        allSongs.add(new Song("As Long As You Love Me", "Justin Bieber", R.drawable.cover_as_long_as_you_love_me, R.raw.as_long_as_you_love_me));
        allSongs.add(new Song("Where Have You Been", "Rihanna", R.drawable.cover_where_have_you_been, R.raw.where_have_you_been));
        allSongs.add(new Song("Linger", "The Cranberries", R.drawable.cover_linger, R.raw.linger));

        List<RecentPlaylist> recentList = new ArrayList<>();
        recentList.add(new RecentPlaylist("Summer Vibes", "Playlist • Naomix", R.drawable.playlist_1));
        recentList.add(new RecentPlaylist("Cryin in my room", "Playlist • Naomix", R.drawable.playlist_2));
        recentList.add(new RecentPlaylist("Laughing in pain", "Playlist • vance", R.drawable.playlist_3));
        recentList.add(new RecentPlaylist("Night Drive", "Playlist • Naomix", R.drawable.playlist_4));

        List<Artist> artistList = new ArrayList<>();
        artistList.add(new Artist("LANY", R.drawable.artis_lany));
        artistList.add(new Artist("Bruno Mars", R.drawable.artis_bruno_mars));
        artistList.add(new Artist("The Neighbourhood", R.drawable.artis_the_neighbourhood));
        artistList.add(new Artist("Panic! At The Disco", R.drawable.artis_panic_at_the_disco));
        artistList.add(new Artist("Justin Bieber", R.drawable.artis_justin_bieber));
        artistList.add(new Artist("Rihanna", R.drawable.artis_rihanna));
        artistList.add(new Artist("The Cranberries", R.drawable.artis_the_cranberries));

        // Setup Adapters
        recyclerViewRecent.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerViewRecent.setAdapter(new RecentPlaylistAdapter(recentList));

        recyclerViewRecentPlaylist.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        recyclerViewRecentPlaylist.setAdapter(new RecentPlaylistAdapter(recentList));

        recyclerViewSongs.setLayoutManager(new LinearLayoutManager(this));
        SongAdapter allSongsAdapter = new SongAdapter(allSongs, this::playSong);
        recyclerViewSongs.setAdapter(allSongsAdapter);

        recyclerViewPlaylist.setLayoutManager(new LinearLayoutManager(this));
        SongAdapter playlistAdapter = new SongAdapter(allSongs.subList(0, 5), this::playSong);
        recyclerViewPlaylist.setAdapter(playlistAdapter);

        recyclerViewArtists.setLayoutManager(new LinearLayoutManager(this));
        ArtistAdapter artistAdapter = new ArtistAdapter(artistList);
        recyclerViewArtists.setAdapter(artistAdapter);

        // Chip Logic
        chipSemua.setOnClickListener(v -> showSemua());
        chipPlaylist.setOnClickListener(v -> showPlaylist());
        chipArtis.setOnClickListener(v -> showArtis());

        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        miniPlayer.setOnClickListener(v -> {
            if (currentSong != null) {
                Intent intent = new Intent(MainActivity.this, PlayerActivity.class);
                intent.putExtra("SONG", currentSong);
                startActivity(intent);
            }
        });

        btnMiniPlay.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                    btnMiniPlay.setImageResource(android.R.drawable.ic_media_play);
                } else {
                    mediaPlayer.start();
                    btnMiniPlay.setImageResource(android.R.drawable.ic_media_pause);
                }
            }
        });
    }

    private void showSemua() {
        scrollSemua.setVisibility(View.VISIBLE);
        layoutPlaylist.setVisibility(View.GONE);
        recyclerViewArtists.setVisibility(View.GONE);
        updateChipStyles(chipSemua);
    }

    private void showPlaylist() {
        scrollSemua.setVisibility(View.GONE);
        layoutPlaylist.setVisibility(View.VISIBLE);
        recyclerViewArtists.setVisibility(View.GONE);
        updateChipStyles(chipPlaylist);
    }

    private void showArtis() {
        scrollSemua.setVisibility(View.GONE);
        layoutPlaylist.setVisibility(View.GONE);
        recyclerViewArtists.setVisibility(View.VISIBLE);
        updateChipStyles(chipArtis);
    }

    private void updateChipStyles(Chip activeChip) {
        Chip[] chips = {chipSemua, chipPlaylist, chipArtis};
        for (Chip chip : chips) {
            if (chip == activeChip) {
                chip.setChipBackgroundColor(ColorStateList.valueOf(Color.BLACK));
                chip.setTextColor(Color.WHITE);
            } else {
                chip.setChipBackgroundColor(ColorStateList.valueOf(Color.parseColor("#E0E0E0")));
                chip.setTextColor(Color.BLACK);
            }
        }
    }

    private void playSong(Song song) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }

        currentSong = song;
        mediaPlayer = MediaPlayer.create(this, song.getAudioFile());
        mediaPlayer.start();

        // Update Mini Player UI
        miniPlayer.setVisibility(View.VISIBLE);
        tvMiniTitle.setText(song.getTitle());
        tvMiniArtist.setText(song.getArtist());
        imgMiniCover.setImageResource(song.getCoverImage());
        btnMiniPlay.setImageResource(android.R.drawable.ic_media_pause);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}