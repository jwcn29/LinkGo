package com.linkgo.view.auth;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.linkgo.R;
import com.linkgo.model.User;
import com.linkgo.view.MainActivity;

public class PerfilInicialActivity extends AppCompatActivity {

    private EditText etName, etPhone, etAge;
    private Button btnSave;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_inicial);

        mAuth = FirebaseAuth.getInstance();

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etAge = findViewById(R.id.etAge);
        btnSave = findViewById(R.id.btnSave);
        progressBar = findViewById(R.id.progressBar);

        btnSave.setOnClickListener(v -> saveProfile());
    }

    private void saveProfile() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(phone) || TextUtils.isEmpty(ageStr)) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageStr);
        if (age < 18) {
            Toast.makeText(this, "Debes ser mayor de 18 años", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        String userId = mAuth.getCurrentUser().getUid();
        String email = mAuth.getCurrentUser().getEmail();
        String role = "Pasajero"; // luego se puede recuperar del registro
        double rating = 0.0;

        User user = new User(userId, name, email, role, rating, age, "");

        FirebaseDatabase.getInstance().getReference("users")
                .child(userId)
                .setValue(user)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Perfil guardado", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(PerfilInicialActivity.this, MainActivity.class));
                        finish();
                    } else {
                        Toast.makeText(this, "Error al guardar perfil", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
