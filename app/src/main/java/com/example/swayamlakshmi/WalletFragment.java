package com.example.swayamlakshmi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

import org.json.JSONObject;

public class WalletFragment extends Fragment implements PaymentResultListener {

    private TextView tvUserTotalSavings, tvLoanAmount, tvLoanEmi, tvLoanStatus;
    private CardView cardNoLoan, cardLoanDetails;
    private Button btnAddSavings, btnApplyLoan;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_wallet, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        tvUserTotalSavings = view.findViewById(R.id.tv_user_total_savings);
        tvLoanAmount = view.findViewById(R.id.tv_loan_amount);
        tvLoanEmi = view.findViewById(R.id.tv_loan_emi);
        tvLoanStatus = view.findViewById(R.id.tv_loan_status);
        cardNoLoan = view.findViewById(R.id.card_no_loan);
        cardLoanDetails = view.findViewById(R.id.card_loan_details);
        btnAddSavings = view.findViewById(R.id.btn_add_savings);
        btnApplyLoan = view.findViewById(R.id.btn_apply_loan);

        btnAddSavings.setOnClickListener(v -> startPayment(500)); // Default monthly saving
        btnApplyLoan.setOnClickListener(v -> Toast.makeText(getContext(), "Loan application sent to Admin", Toast.LENGTH_SHORT).show());

        loadFinancialData();
    }

    private void loadFinancialData() {
        String uid = mAuth.getCurrentUser().getUid();

        // Load Savings
        db.collection("savings").document(uid).collection("entries")
                .addSnapshotListener((value, error) -> {
                    if (value != null) {
                        double total = 0;
                        for (var doc : value.getDocuments()) {
                            SavingsEntry entry = doc.toObject(SavingsEntry.class);
                            if (entry != null) total += entry.getAmount();
                        }
                        tvUserTotalSavings.setText("₹ " + total);
                    }
                });

        // Load Active Loan
        db.collection("loans")
                .whereEqualTo("memberId", uid)
                .whereEqualTo("status", "Active")
                .limit(1)
                .addSnapshotListener((value, error) -> {
                    if (value != null && !value.isEmpty()) {
                        cardNoLoan.setVisibility(View.GONE);
                        cardLoanDetails.setVisibility(View.VISIBLE);
                        Loan loan = value.getDocuments().get(0).toObject(Loan.class);
                        if (loan != null) {
                            tvLoanAmount.setText("Loan: ₹ " + loan.getPrincipal());
                            tvLoanEmi.setText("Monthly EMI: ₹ " + loan.getEmi());
                            tvLoanStatus.setText("Status: " + loan.getStatus());
                        }
                    } else {
                        cardNoLoan.setVisibility(View.VISIBLE);
                        cardLoanDetails.setVisibility(View.GONE);
                    }
                });
    }

    public void startPayment(int amount) {
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_mock_key"); // Use mock key for demo

        try {
            JSONObject options = new JSONObject();
            options.put("name", "Swayam Lakshmi");
            options.put("description", "Monthly Savings Deposit");
            options.put("currency", "INR");
            options.put("amount", amount * 100); // amount in paise
            options.put("prefill.email", mAuth.getCurrentUser().getEmail());
            options.put("prefill.contact", mAuth.getCurrentUser().getPhoneNumber());

            checkout.open(getActivity(), options);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onPaymentSuccess(String razorpayPaymentId) {
        saveSavingsEntry(500);
        Toast.makeText(getContext(), "Payment Successful", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onPaymentError(int code, String response) {
        Toast.makeText(getContext(), "Payment Failed: " + response, Toast.LENGTH_SHORT).show();
    }

    private void saveSavingsEntry(double amount) {
        String uid = mAuth.getCurrentUser().getUid();
        String entryId = db.collection("savings").document(uid).collection("entries").document().getId();
        SavingsEntry entry = new SavingsEntry(entryId, uid, amount, System.currentTimeMillis(), uid);
        
        db.collection("savings").document(uid).collection("entries").document(entryId).set(entry);
        
        // Update SHG total savings logic would usually be in a Cloud Function for security
    }
}
