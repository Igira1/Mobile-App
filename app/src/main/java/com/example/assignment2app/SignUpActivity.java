package com.example.assignment2app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    EditText etName;
    CheckBox cbTerms;
    Button btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etName = findViewById(R.id.etName);
        cbTerms = findViewById(R.id.cbTerms);
        btnSignup = findViewById(R.id.btnSignup);

        btnSignup.setOnClickListener(v -> {
            if (etName.getText().toString().isEmpty() || !cbTerms.isChecked()) {
                Toast.makeText(this, "Fill all fields & accept terms", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Signup successful", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, UserDetailsActivity.class));
            }
        });
    }
}