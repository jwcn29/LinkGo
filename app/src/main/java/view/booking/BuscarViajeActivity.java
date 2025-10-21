package com.linkgo.view.booking;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.linkgo.R;
import com.linkgo.adapter.RideAdapter;
import com.linkgo.model.Ride;
import com.linkgo.view.ride.RideConfirmationActivity;

import java.util.ArrayList;
import java.util.List;

public class BuscarViajeActivity extends AppCompatActivity implements RideAdapter.OnRideClickListener {

    private static final String TAG = "BuscarViajeActivity";

    private RecyclerView rvBuscarViajes;
    private RideAdapter rideAdapter;
    private List<Ride> rideList = new ArrayList<>();
    private String currentUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar_viaje);

        rvBuscarViajes = findViewById(R.id.rvBuscarViajes);
        rvBuscarViajes.setLayoutManager(new LinearLayoutManager(this));

        // UID usuario
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            currentUserId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        } else {
            currentUserId = "anon";
            Toast.makeText(this, "Usuario no autenticado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Adaptador
        rideAdapter = new RideAdapter(this, rideList, currentUserId, false, this);
        rvBuscarViajes.setAdapter(rideAdapter);

        // Leer viajes de Firebase
        FirebaseDatabase.getInstance().getReference("rides")
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        rideList.clear();
                        for (DataSnapshot rideSnap : snapshot.getChildren()) {
                            Ride ride = rideSnap.getValue(Ride.class);
                            if (ride != null && (ride.getStatus() == null || ride.getStatus().equals("pending"))) {
                                if (ride.getId() == null || ride.getId().isEmpty()) {
                                    ride.setId(rideSnap.getKey());
                                }
                                rideList.add(ride);
                            }
                        }
                        rideAdapter.updateList(rideList);
                        Log.d(TAG, "Viajes disponibles: " + rideList.size());
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.e(TAG, "Error al leer viajes: " + error.getMessage());
                    }
                });
    }

    @Override
    public void onRideClick(Ride ride) {
        // Abrir RideConfirmationActivity
        Intent intent = new Intent(this, RideConfirmationActivity.class);
        intent.putExtra("rideId", ride.getId());
        intent.putExtra("origin", ride.getOrigin());
        intent.putExtra("destination", ride.getDestination());
        intent.putExtra("date", ride.getDate());
        intent.putExtra("time", ride.getTime());
        intent.putExtra("type", ride.getType());
        intent.putExtra("price", String.valueOf(ride.getPrice()));
        startActivity(intent);
    }
}
