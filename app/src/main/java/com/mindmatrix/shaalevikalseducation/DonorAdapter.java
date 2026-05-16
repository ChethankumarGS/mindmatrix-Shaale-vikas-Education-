package com.mindmatrix.shaalevikalseducation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.DonorViewHolder> {
    private List<Donor> donors;

    public DonorAdapter(List<Donor> donors) {
        this.donors = donors;
    }

    public void updateData(List<Donor> newDonors) {
        this.donors = newDonors;
        notifyDataSetChanged();
    }

    @Override
    public DonorViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_donor, parent, false);
        return new DonorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(DonorViewHolder holder, int position) {
        Donor donor = donors.get(position);
        holder.nameView.setText(donor.getName());
        holder.itemView.setText(donor.getItemDonated());
        holder.amountView.setText("₹" + donor.getAmount());
    }

    @Override
    public int getItemCount() {
        return donors.size();
    }

    static class DonorViewHolder extends RecyclerView.ViewHolder {
        TextView nameView, itemView, amountView;

        DonorViewHolder(View view) {
            super(view);
            nameView = view.findViewById(R.id.donorName);
            itemView = view.findViewById(R.id.donorItem);
            amountView = view.findViewById(R.id.donorAmount);
        }
    }
}
