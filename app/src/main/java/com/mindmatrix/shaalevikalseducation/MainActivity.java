package com.mindmatrix.shaalevikalseducation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView progressText;
    private RecyclerView needsRecyclerView;
    private RecyclerView donorRecyclerView;
    private NeedsAdapter needsAdapter;
    private DonorAdapter donorAdapter;
    private DatabaseReference databaseReference;
    private Button adminButton;
    private Button impactPhotosButton;
    private Button pledgeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupRecyclerViews();
        loadData();
    }

    private void initializeViews() {
        progressBar = findViewById(R.id.progressBar);
        progressText = findViewById(R.id.progressText);
        needsRecyclerView = findViewById(R.id.needsRecyclerView);
        donorRecyclerView = findViewById(R.id.donorRecyclerView);
        adminButton = findViewById(R.id.adminButton);
        impactPhotosButton = findViewById(R.id.impactPhotosButton);
        pledgeButton = findViewById(R.id.pledgeButton);

        databaseReference = FirebaseDatabase.getInstance().getReference();

        adminButton.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AdminPanelActivity.class)));
        impactPhotosButton.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ImpactPhotosActivity.class)));
        pledgeButton.setOnClickListener(v -> showPledgeDialog());
    }

    private void setupRecyclerViews() {
        needsAdapter = new NeedsAdapter(new ArrayList<>());
        needsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        needsRecyclerView.setAdapter(needsAdapter);

        donorAdapter = new DonorAdapter(new ArrayList<>());
        donorRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        donorRecyclerView.setAdapter(donorAdapter);
    }

    private void loadData() {
        // Load needs
        databaseReference.child("needs").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                List<Need> needs = new ArrayList<>();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Need need = data.getValue(Need.class);
                    if (need != null) {
                        needs.add(need);
                    }
                }
                needsAdapter.updateData(needs);
            }

            @Override
            public void onCancelled(DatabaseError error) {
            }
        });

        // Load donors
        databaseReference.child("donors").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                List<Donor> donors = new ArrayList<>();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Donor donor = data.getValue(Donor.class);
                    if (donor != null) {
                        donors.add(donor);
                    }
                }
                donorAdapter.updateData(donors);
            }

            @Override
            public void onCancelled(DatabaseError error) {
            }
        });

        // Load progress
        databaseReference.child("progress").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    int progress = snapshot.getValue(Integer.class);
                    progressBar.setProgress(progress);
                    progressText.setText(progress + "% funds collected");
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
            }
        });
    }

    private void showPledgeDialog() {
        // Simple simulated pledge - just show a message
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Pledge Support")
                .setMessage("Thank you for your commitment to help!\n\nYour pledge has been recorded.")
                .setPositiveButton("OK", null)
                .show();
    }
}
