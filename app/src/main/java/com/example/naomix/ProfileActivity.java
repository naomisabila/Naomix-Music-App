package com.example.naomix;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        RecyclerView rvTopArtists = findViewById(R.id.rvTopArtists);
        RecyclerView rvTopTracks = findViewById(R.id.rvTopTracks);

        // Data Artis (Lingkaran)
        List<Artist> topArtists = new ArrayList<>();
        topArtists.add(new Artist("LANY", R.drawable.artis_lany));
        topArtists.add(new Artist("Bruno Mars", R.drawable.artis_bruno_mars));
        topArtists.add(new Artist("The Neighbourhood", R.drawable.artis_the_neighbourhood));
        topArtists.add(new Artist("Panic! At The Disco", R.drawable.artis_panic_at_the_disco));
        topArtists.add(new Artist("Justin Bieber", R.drawable.artis_justin_bieber));

        rvTopArtists.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvTopArtists.setAdapter(new ArtistAdapter(topArtists));

        // Data Lagu (List)
        List<Song> topSongs = new ArrayList<>();
        topSongs.add(new Song("13", "LANY", R.drawable.cover_lany, R.raw.lany_13));
        topSongs.add(new Song("Malibu Nights", "LANY", R.drawable.cover_malibu_nights, R.raw.malibu_nights));
        topSongs.add(new Song("Grenade", "Bruno Mars", R.drawable.cover_grenade, R.raw.grenade));
        topSongs.add(new Song("Sweater Weather", "The Neighbourhood", R.drawable.cover_sweater_weather, R.raw.sweater_weather));

        rvTopTracks.setLayoutManager(new LinearLayoutManager(this));
        rvTopTracks.setAdapter(new SongAdapter(topSongs, R.layout.item_song_profile, song -> {
            // Kita bisa tambahkan aksi putar musik di sini jika mau
        }));
    }
}