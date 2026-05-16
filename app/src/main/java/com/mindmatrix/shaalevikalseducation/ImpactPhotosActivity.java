package com.mindmatrix.shaalevikalseducation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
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

public class ImpactPhotosActivity extends AppCompatActivity {

    private RecyclerView impactPhotosRecyclerView;
    private ImpactPhotoAdapter adapter;
    private DatabaseReference databaseReference;
    private Button uploadPhotoButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_impact_photos);

        initializeViews();
        setupRecyclerView();
        loadImpactPhotos();
        setupUploadButton();
    }

    private void initializeViews() {
        impactPhotosRecyclerView = findViewById(R.id.impactPhotosRecyclerView);
        uploadPhotoButton = findViewById(R.id.uploadPhotoButton);
        databaseReference = FirebaseDatabase.getInstance().getReference();
    }

    private void setupRecyclerView() {
        adapter = new ImpactPhotoAdapter(new ArrayList<>());
        impactPhotosRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        impactPhotosRecyclerView.setAdapter(adapter);
    }

    private void setupUploadButton() {
        uploadPhotoButton.setOnClickListener(v -> {
            Toast.makeText(this, "Photo upload feature - Coming soon!", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadImpactPhotos() {
        databaseReference.child("impactPhotos").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                List<ImpactPhoto> photos = new ArrayList<>();
                for (DataSnapshot data : snapshot.getChildren()) {
                    ImpactPhoto photo = data.getValue(ImpactPhoto.class);
                    if (photo != null) {
                        photos.add(photo);
                    }
                }
                adapter.updateData(photos);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(ImpactPhotosActivity.this, "Error loading photos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
