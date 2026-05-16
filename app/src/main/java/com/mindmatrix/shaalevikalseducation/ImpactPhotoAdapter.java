package com.mindmatrix.shaalevikalseducation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class ImpactPhotoAdapter extends RecyclerView.Adapter<ImpactPhotoAdapter.PhotoViewHolder> {
    private List<ImpactPhoto> photos;

    public ImpactPhotoAdapter(List<ImpactPhoto> photos) {
        this.photos = photos;
    }

    public void updateData(List<ImpactPhoto> newPhotos) {
        this.photos = newPhotos;
        notifyDataSetChanged();
    }

    @Override
    public PhotoViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_impact_photo, parent, false);
        return new PhotoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PhotoViewHolder holder, int position) {
        ImpactPhoto photo = photos.get(position);
        holder.titleView.setText(photo.getTitle());
        holder.dateView.setText("Date: " + photo.getDate());
        holder.descriptionView.setText(photo.getDescription());
        
        // Load before image
        if (photo.getBeforeUrl() != null && !photo.getBeforeUrl().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(photo.getBeforeUrl())
                    .into(holder.beforeImageView);
        }
        
        // Load after image
        if (photo.getAfterUrl() != null && !photo.getAfterUrl().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(photo.getAfterUrl())
                    .into(holder.afterImageView);
        }
    }

    @Override
    public int getItemCount() {
        return photos.size();
    }

    static class PhotoViewHolder extends RecyclerView.ViewHolder {
        TextView titleView, dateView, descriptionView;
        ImageView beforeImageView, afterImageView;

        PhotoViewHolder(View itemView) {
            super(itemView);
            titleView = itemView.findViewById(R.id.photoTitle);
            dateView = itemView.findViewById(R.id.photoDate);
            descriptionView = itemView.findViewById(R.id.photoDescription);
            beforeImageView = itemView.findViewById(R.id.beforeImage);
            afterImageView = itemView.findViewById(R.id.afterImage);
        }
    }
}
