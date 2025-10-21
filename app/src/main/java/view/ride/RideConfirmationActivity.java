package com.linkgo.view.ride;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.linkgo.R;

public class RideConfirmationActivity extends AppCompatActivity {

    private EditText etOrigin, etDestination, etDate, etTime, etType, etPrice;
    private Button btnConfirmRide;
    private String rideId;
    private String currentUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_confirmation);

        // 🔹 Inicializar vistas
        etOrigin = findViewById(R.id.etOrigin);
        etDestination = findViewById(R.id.etDestination);
        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        etType = findViewById(R.id.etType);
        etPrice = findViewById(R.id.etPrice);
        btnConfirmRide = findViewById(R.id.btnConfirmRide);

        // 🔹 Obtener UID del usuario actual
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            currentUserId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        } else {
            Toast.makeText(this, "Usuario no autenticado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 🔹 Obtener datos del viaje desde el Intent
        rideId = getIntent().getStringExtra("rideId"); // si viene del listado
        String origin = getIntent().getStringExtra("origin");
        String destination = getIntent().getStringExtra("destination");
        String date = getIntent().getStringExtra("date");
        String time = getIntent().getStringExtra("time");
        String type = getIntent().getStringExtra("type");
        String price = getIntent().getStringExtra("price");

        // 🔹 Mostrar los datos en los campos
        etOrigin.setText(origin);
        etDestination.setText(destination);
        etDate.setText(date);
        etTime.setText(time);
        etType.setText(type);
        etPrice.setText(price);

        // 🔹 Botón confirmar viaje
        btnConfirmRide.setOnClickListener(v -> {
            if (rideId == null) {
                Toast.makeText(this, "ID del viaje no disponible", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔹 Actualizar Firebase: asignar passengerId y cambiar estado
            FirebaseDatabase.getInstance().getReference("rides")
                    .child(rideId)
                    .child("passengerId")
                    .setValue(currentUserId);

            FirebaseDatabase.getInstance().getReference("rides")
                    .child(rideId)
                    .child("status")
                    .setValue("accepted")
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(this, "Viaje confirmado con éxito", Toast.LENGTH_SHORT).show();
                            finish(); // cerrar actividad
                        } else {
                            Toast.makeText(this, "Error al confirmar viaje", Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }
}
