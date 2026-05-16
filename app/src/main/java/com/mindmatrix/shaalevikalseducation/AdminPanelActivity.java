package com.mindmatrix.shaalevikalseducation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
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

public class AdminPanelActivity extends AppCompatActivity {

    private EditText needTitle, needDescription, needCost;
    private Button addButton;
    private RecyclerView adminNeedsRecyclerView;
    private AdminNeedsAdapter adapter;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_panel);

        initializeViews();
        setupRecyclerView();
        loadNeeds();
        setupAddButton();
    }

    private void initializeViews() {
        needTitle = findViewById(R.id.needTitle);
        needDescription = findViewById(R.id.needDescription);
        needCost = findViewById(R.id.needCost);
        addButton = findViewById(R.id.addButton);
        adminNeedsRecyclerView = findViewById(R.id.adminNeedsRecyclerView);
        databaseReference = FirebaseDatabase.getInstance().getReference();
    }

    private void setupRecyclerView() {
        adapter = new AdminNeedsAdapter(new ArrayList<>());
        adminNeedsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adminNeedsRecyclerView.setAdapter(adapter);
    }

    private void setupAddButton() {
        addButton.setOnClickListener(v -> {
            String title = needTitle.getText().toString().trim();
            String description = needDescription.getText().toString().trim();
            String cost = needCost.getText().toString().trim();

            if (title.isEmpty() || description.isEmpty() || cost.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Need need = new Need();
            need.setId(System.currentTimeMillis() + "");
            need.setTitle(title);
            need.setDescription(description);
            need.setCostEstimate(Double.parseDouble(cost));
            need.setCollectedAmount(0);
            need.setStatus("Pending");

            String key = need.getId();
            databaseReference.child("needs").child(key).setValue(need);
            
            needTitle.setText("");
            needDescription.setText("");
            needCost.setText("");
            Toast.makeText(this, "Need added successfully", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadNeeds() {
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
                adapter.updateData(needs);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(AdminPanelActivity.this, "Error loading needs", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
