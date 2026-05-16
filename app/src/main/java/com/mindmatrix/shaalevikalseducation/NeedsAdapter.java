package com.mindmatrix.shaalevikalseducation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NeedsAdapter extends RecyclerView.Adapter<NeedsAdapter.NeedViewHolder> {
    private List<Need> needs;

    public NeedsAdapter(List<Need> needs) {
        this.needs = needs;
    }

    public void updateData(List<Need> newNeeds) {
        this.needs = newNeeds;
        notifyDataSetChanged();
    }

    @Override
    public NeedViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_need, parent, false);
        return new NeedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(NeedViewHolder holder, int position) {
        Need need = needs.get(position);
        holder.titleView.setText(need.getTitle());
        holder.descriptionView.setText(need.getDescription());
        holder.costView.setText("Est: ₹" + need.getCostEstimate());
        holder.collectedView.setText("Collected: ₹" + need.getCollectedAmount());
        
        int progress = (int) ((need.getCollectedAmount() / need.getCostEstimate()) * 100);
        holder.progressBar.setProgress(Math.min(100, progress));
    }

    @Override
    public int getItemCount() {
        return needs.size();
    }

    static class NeedViewHolder extends RecyclerView.ViewHolder {
        TextView titleView, descriptionView, costView, collectedView;
        ProgressBar progressBar;

        NeedViewHolder(View itemView) {
            super(itemView);
            titleView = itemView.findViewById(R.id.needTitle);
            descriptionView = itemView.findViewById(R.id.needDescription);
            costView = itemView.findViewById(R.id.needCost);
            collectedView = itemView.findViewById(R.id.needCollected);
            progressBar = itemView.findViewById(R.id.needProgress);
        }
    }
}
