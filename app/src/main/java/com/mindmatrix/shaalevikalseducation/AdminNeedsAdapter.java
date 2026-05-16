package com.mindmatrix.shaalevikalseducation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.FirebaseDatabase;
import java.util.List;

public class AdminNeedsAdapter extends RecyclerView.Adapter<AdminNeedsAdapter.AdminNeedViewHolder> {
    private List<Need> needs;

    public AdminNeedsAdapter(List<Need> needs) {
        this.needs = needs;
    }

    public void updateData(List<Need> newNeeds) {
        this.needs = newNeeds;
        notifyDataSetChanged();
    }

    @Override
    public AdminNeedViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_admin_need, parent, false);
        return new AdminNeedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AdminNeedViewHolder holder, int position) {
        Need need = needs.get(position);
        holder.titleView.setText(need.getTitle());
        holder.descriptionView.setText(need.getDescription());
        holder.costView.setText("₹" + need.getCostEstimate());
        
        holder.deleteButton.setOnClickListener(v -> {
            FirebaseDatabase.getInstance().getReference("needs").child(need.getId()).removeValue();
        });
    }

    @Override
    public int getItemCount() {
        return needs.size();
    }

    static class AdminNeedViewHolder extends RecyclerView.ViewHolder {
        TextView titleView, descriptionView, costView;
        Button deleteButton;

        AdminNeedViewHolder(View itemView) {
            super(itemView);
            titleView = itemView.findViewById(R.id.adminNeedTitle);
            descriptionView = itemView.findViewById(R.id.adminNeedDescription);
            costView = itemView.findViewById(R.id.adminNeedCost);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }
}
