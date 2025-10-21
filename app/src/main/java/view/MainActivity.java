package com.linkgo.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.linkgo.R;
import com.linkgo.view.auth.LoginActivity;
import com.linkgo.view.booking.BuscarViajeActivity;
import com.linkgo.view.history.HistoryActivity;
import com.linkgo.view.ride.DriverTripsActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnPrimary, btnHistory, btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 Inicializar botones
        btnPrimary = findViewById(R.id.btnBuscarViaje);
        btnHistory = findViewById(R.id.btnHistorial);
        btnSalir = findViewById(R.id.btnSalir);

        // 🔹 Obtener rol del usuario desde Intent ("driver" o "passenger")
        final String userRole = getIntent().getStringExtra("userRole");

        // 🔹 Ajustar textos según rol
        if ("driver".equals(userRole)) {
            btnPrimary.setText("Mis viajes");
            btnHistory.setText("Historial conductor");
        } else {
            btnPrimary.setText("Buscar viaje");
            btnHistory.setText("Historial");
        }

        // 🔹 Botón principal: buscar viaje o ver mis viajes
        btnPrimary.setOnClickListener(v -> {
            if ("driver".equals(userRole)) {
                // Navegar a DriverTripsActivity para conductores
                startActivity(new Intent(MainActivity.this, DriverTripsActivity.class));
            } else {
                // Navegar a BuscarViajeActivity para pasajeros
                startActivity(new Intent(MainActivity.this, BuscarViajeActivity.class));
            }
        });

        // 🔹 Botón historial
        btnHistory.setOnClickListener(v -> {
            if ("driver".equals(userRole)) {
                // TODO: Abrir historial conductor
                // Puedes crear una actividad específica para historial de conductor
            } else {
                // Abrir historial de viajes del pasajero
                startActivity(new Intent(MainActivity.this, HistoryActivity.class));
            }
        });

        // 🔹 Botón salir / cerrar sesión
        btnSalir.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut(); // Cierra sesión en Firebase
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish(); // Cierra MainActivity
        });
    }
}
