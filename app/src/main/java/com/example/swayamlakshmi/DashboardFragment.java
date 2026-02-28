package com.example.swayamlakshmi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class DashboardFragment extends Fragment {

    private TextView tvShgName, tvVillage, tvTotalSavings, tvTotalLoans, tvMembersCount, tvMeetingStatus, tvAlerts;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        tvShgName = view.findViewById(R.id.tv_shg_name);
        tvVillage = view.findViewById(R.id.tv_village);
        tvTotalSavings = view.findViewById(R.id.tv_total_savings);
        tvTotalLoans = view.findViewById(R.id.tv_total_loans);
        tvMembersCount = view.findViewById(R.id.tv_members_count);
        tvMeetingStatus = view.findViewById(R.id.tv_meeting_status);
        tvAlerts = view.findViewById(R.id.tv_alerts);

        loadUserData();
    }

    private void loadUserData() {
        String uid = mAuth.getCurrentUser().getUid();
        db.collection("users").document(uid).get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        User user = documentSnapshot.toObject(User.class);
                        if (user != null && user.getShgId() != null && !user.getShgId().isEmpty()) {
                            loadShgData(user.getShgId());
                        } else {
                            tvShgName.setText("No SHG Assigned");
                        }
                    }
                });
    }

    private void loadShgData(String shgId) {
        db.collection("shgs").document(shgId).addSnapshotListener((value, error) -> {
            if (error != null) return;
            if (value != null && value.exists()) {
                SHG shg = value.toObject(SHG.class);
                if (shg != null) {
                    tvShgName.setText(shg.getName());
                    tvVillage.setText(shg.getVillage());
                    tvTotalSavings.setText("₹ " + shg.getTotalSavings());
                    tvTotalLoans.setText("₹ " + shg.getTotalLoans());
                    tvMembersCount.setText(String.valueOf(shg.getMembersCount()));
                    tvMeetingStatus.setText(shg.getMeetingStatus());
                    
                    generateAiInsights(shg);
                }
            }
        });
    }

    private void generateAiInsights(SHG shg) {
        StringBuilder alerts = new StringBuilder();
        if (shg.getTotalSavings() < 5000) {
            alerts.append("• Savings are low. Try to increase monthly contribution.\n");
        }
        if (shg.getTotalLoans() > shg.getTotalSavings() * 2) {
            alerts.append("• High loan-to-savings ratio. Be cautious with new loans.\n");
        }
        if ("Missed".equals(shg.getMeetingStatus())) {
            alerts.append("• Last meeting was missed. Schedule a catch-up soon.");
        }
        
        if (alerts.length() == 0) {
            tvAlerts.setText("SHG is performing well! Keep it up.");
        } else {
            tvAlerts.setText(alerts.toString().trim());
        }
    }
}
