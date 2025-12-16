package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText emailEdit, passwordEdit;
    private ImageView ivToggle;
    private boolean passwordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailEdit = findViewById(R.id.emailEdit);
        passwordEdit = findViewById(R.id.passwordEdit);
        ivToggle = findViewById(R.id.ivToggle);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView registerLink = findViewById(R.id.registerLink);
        TextView forgotPwd = findViewById(R.id.forgotPwd);

        ivToggle.setOnClickListener(v -> togglePasswordVisibility());

        btnLogin.setOnClickListener(v -> {
            // Basic example: get values and validate
            String email = emailEdit.getText() != null ? emailEdit.getText().toString().trim() : "";
            String pwd = passwordEdit.getText() != null ? passwordEdit.getText().toString() : "";

            if (email.isEmpty()) {
                emailEdit.setError("Enter email");
                emailEdit.requestFocus();
                return;
            }
            if (pwd.isEmpty()) {
                passwordEdit.setError("Enter password");
                passwordEdit.requestFocus();
                return;
            }

            // TODO: connect to authentication (Firebase / own API)
            // For now: proceed to MainActivity
            Intent i = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(i);
            finish();
        });

        registerLink.setOnClickListener(v -> {
            // Open Register screen (if exists)
            Intent i = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(i);
        });

        forgotPwd.setOnClickListener(v -> {
            // Open forgot password flow
            Intent i = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
            startActivity(i);
        });
    }

    private void togglePasswordVisibility() {
        if (passwordVisible) {
            // make hidden
            passwordEdit.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            ivToggle.setImageResource(R.drawable.ic_visibility); // eye icon
        } else {
            // show password
            passwordEdit.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            ivToggle.setImageResource(R.drawable.ic_visibility_off); // eye-off icon
        }
        // Move cursor to end
        passwordEdit.setSelection(passwordEdit.getText() != null ? passwordEdit.getText().length() : 0);
        passwordVisible = !passwordVisible;
    }
}
