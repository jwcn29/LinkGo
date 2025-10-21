package com.linkgo.view.auth;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.linkgo.R;
import com.linkgo.model.User;
import com.linkgo.view.MainActivity;

public class RegisterActivity extends AppCompatActivity {

    private static final String TAG = "RegisterActivity";

    private EditText etName, etEmail, etPhone, etPassword;
    private RadioGroup rgRole;
    private RadioButton rbPasajero, rbConductor;
    private Button btnRegister;
    private TextView tvGoLogin;
    private ProgressBar progressBar;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Inicializar vistas
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        rgRole = findViewById(R.id.rgRole);
        rbPasajero = findViewById(R.id.rbPasajero);
        rbConductor = findViewById(R.id.rbConductor);
        btnRegister = findViewById(R.id.btnRegister);
        tvGoLogin = findViewById(R.id.tvGoLogin);
        progressBar = findViewById(R.id.progressBar);

        // Ir a login
        tvGoLogin.setOnClickListener(v ->
                startActivity(new Intent(RegisterActivity.this, com.linkgo.view.auth.LoginActivity.class)));

        // Registrar usuario
        btnRegister.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String role = rbConductor.isChecked() ? "Conductor" : "Pasajero";

        // Validaciones
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email)
                || TextUtils.isEmpty(password) || TextUtils.isEmpty(phone)) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(android.view.View.VISIBLE);

        // Crear usuario con Firebase Auth
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(android.view.View.GONE);

                    if (task.isSuccessful()) {
                        String userId = mAuth.getCurrentUser().getUid();
                        Log.d(TAG, "UID creado: " + userId);

                        // Crear objeto User (sin guardar password)
                        User user = new User(userId, name, email, role, 0.0, 0, "");

                        // Guardar en Realtime Database
                        FirebaseDatabase.getInstance().getReference("users")
                                .child(userId)
                                .setValue(user)
                                .addOnCompleteListener(task1 -> {
                                    if (task1.isSuccessful()) {
                                        Log.d(TAG, "Usuario guardado correctamente");
                                        Toast.makeText(RegisterActivity.this, "Registro exitoso", Toast.LENGTH_SHORT).show();

                                        // Ir a perfil inicial si es la primera vez
                                        Intent intent = new Intent(RegisterActivity.this, com.linkgo.view.auth.PerfilInicialActivity.class);
                                        startActivity(intent);
                                        finish();
                                    } else {
                                        Log.e(TAG, "Error al guardar usuario", task1.getException());
                                        Toast.makeText(RegisterActivity.this, "Error al guardar datos", Toast.LENGTH_SHORT).show();
                                    }
                                });

                    } else {
                        Log.e(TAG, "Error al crear usuario", task.getException());
                        Toast.makeText(RegisterActivity.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }
}
