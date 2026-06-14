package com.example.naomix;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecentPlaylistAdapter extends RecyclerView.Adapter<RecentPlaylistAdapter.RecentViewHolder> {

    private List<RecentPlaylist> recentPlaylists;

    public RecentPlaylistAdapter(List<RecentPlaylist> recentPlaylists) {
        this.recentPlaylists = recentPlaylists;
    }

    @NonNull
    @Override
    public RecentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recent_playlist, parent, false);
        return new RecentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecentViewHolder holder, int position) {
        RecentPlaylist playlist = recentPlaylists.get(position);
        holder.tvTitle.setText(playlist.getTitle());
        holder.tvSubtitle.setText(playlist.getSubtitle());
        holder.imgRecent.setImageResource(playlist.getImageResId());
    }

    @Override
    public int getItemCount() {
        return recentPlaylists.size();
    }

    static class RecentViewHolder extends RecyclerView.ViewHolder {
        ImageView imgRecent;
        TextView tvTitle, tvSubtitle;

        public RecentViewHolder(@NonNull View itemView) {
            super(itemView);
            imgRecent = itemView.findViewById(R.id.imgRecent);
            tvTitle = itemView.findViewById(R.id.tvRecentTitle);
            tvSubtitle = itemView.findViewById(R.id.tvRecentSubtitle);
        }
    }
}