package com.example.swayamlakshmi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class RegistrationActivity extends AppCompatActivity {
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private String verificationId;

    private TextInputEditText etName, etPhone, etShgId, etOtp;
    private RadioGroup rgRole;
    private LinearLayout layoutOtp;
    private Button btnRegister;

    @Override
    protected void onStart() {
        super.onStart();
        // Professional Touch: Auto-login if session exists
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            navigateToMain();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize Material Views
        etName = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        etShgId = findViewById(R.id.et_shg_id);
        etOtp = findViewById(R.id.et_otp);
        rgRole = findViewById(R.id.rg_role);
        layoutOtp = findViewById(R.id.layout_otp);
        btnRegister = findViewById(R.id.btn_register);
        Button btnVerify = findViewById(R.id.btn_verify);

        btnRegister.setOnClickListener(v -> {
            String phone = Objects.requireNonNull(etPhone.getText()).toString().trim();
            String name = Objects.requireNonNull(etName.getText()).toString().trim();

            if (name.isEmpty()) {
                etName.setError("Name is required");
                return;
            }
            if (phone.length() != 10) {
                etPhone.setError("Enter a valid 10-digit number");
                return;
            }

            // Show user we are working
            btnRegister.setEnabled(false);
            btnRegister.setText("Sending OTP...");
            startPhoneNumberVerification("+91" + phone);
        });

        btnVerify.setOnClickListener(v -> {
            String otp = Objects.requireNonNull(etOtp.getText()).toString().trim();
            if (otp.isEmpty() || otp.length() < 6) {
                etOtp.setError("Enter valid 6-digit OTP");
                return;
            }
            verifyOTP(otp);
        });
    }

    private void startPhoneNumberVerification(String phoneNumber) {
        PhoneAuthOptions options = PhoneAuthOptions.newBuilder(mAuth)
                .setPhoneNumber(phoneNumber)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(this)
                .setCallbacks(mCallbacks)
                .build();
        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    private final PhoneAuthProvider.OnVerificationStateChangedCallbacks mCallbacks =
            new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                @Override
                public void onVerificationCompleted(@NonNull PhoneAuthCredential credential) {
                    // Instant verification if the system detects the SMS automatically
                    signInWithCredential(credential);
                }

                @Override
                public void onVerificationFailed(@NonNull FirebaseException e) {
                    btnRegister.setEnabled(true);
                    btnRegister.setText("Register / Login");
                    Toast.makeText(RegistrationActivity.this, "Error: " + e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                }

                @Override
                public void onCodeSent(@NonNull String verId, @NonNull PhoneAuthProvider.ForceResendingToken token) {
                    verificationId = verId;
                    // Animate visibility for a "Real" app feel
                    layoutOtp.setVisibility(View.VISIBLE);
                    btnRegister.setVisibility(View.GONE);
                    Toast.makeText(RegistrationActivity.this, "OTP Sent", Toast.LENGTH_SHORT).show();
                }
            };

    private void verifyOTP(String otp) {
        PhoneAuthCredential credential = PhoneAuthProvider.getCredential(verificationId, otp);
        signInWithCredential(credential);
    }

    private void signInWithCredential(PhoneAuthCredential credential) {
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        saveUserToFirestore();
                    } else {
                        Toast.makeText(this, "Authentication Failed", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void saveUserToFirestore() {
        if (mAuth.getCurrentUser() == null) return;

        String uid = mAuth.getCurrentUser().getUid();
        String name = Objects.requireNonNull(etName.getText()).toString().trim();
        String phone = Objects.requireNonNull(etPhone.getText()).toString().trim();
        String shgId = Objects.requireNonNull(etShgId.getText()).toString().trim();
        String role = rgRole.getCheckedRadioButtonId() == R.id.rb_admin ? "admin" : "member";

        User user = new User(uid, name, phone, role, shgId, "en");

        db.collection("users").document(uid).set(user)
                .addOnSuccessListener(aVoid -> navigateToMain())
                .addOnFailureListener(e -> Toast.makeText(this, "Database Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void navigateToMain() {
        Intent intent = new Intent(RegistrationActivity.this, MainActivity.class);
        // Clear activity stack so user can't "Go Back" to registration
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}