package com.linkgo.view.ride;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.linkgo.R;
import com.linkgo.adapter.RideAdapter;
import com.linkgo.model.Ride;

import java.util.ArrayList;
import java.util.List;

public class RideSearchActivity extends AppCompatActivity implements RideAdapter.OnRideClickListener {

    private EditText etOrigin, etDestination, etDate;
    private Button btnSearch;
    private RecyclerView rvRides;

    private List<Ride> rideList;
    private RideAdapter rideAdapter;

    private String currentUserId = "sampleUser123";
    private boolean isDriver = false; // siempre pasajero aquí

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_search);

        etOrigin = findViewById(R.id.etOrigin);
        etDestination = findViewById(R.id.etDestination);
        etDate = findViewById(R.id.etDate);
        btnSearch = findViewById(R.id.btnSearch);
        rvRides = findViewById(R.id.rvRides);

        rvRides.setLayoutManager(new LinearLayoutManager(this));
        rideList = new ArrayList<>();
        rideAdapter = new RideAdapter(this, rideList, currentUserId, isDriver, this);
        rvRides.setAdapter(rideAdapter);

        btnSearch.setOnClickListener(v -> searchRides());
    }

    private void searchRides() {
        String origin = etOrigin.getText().toString().trim();
        String destination = etDestination.getText().toString().trim();
        String date = etDate.getText().toString().trim();

        if (TextUtils.isEmpty(origin) && TextUtils.isEmpty(destination) && TextUtils.isEmpty(date)) {
            Toast.makeText(this, "Ingrese al menos un criterio de búsqueda", Toast.LENGTH_SHORT).show();
            return;
        }

        FirebaseDatabase.getInstance().getReference("rides")
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        rideList.clear();
                        for (DataSnapshot rideSnap : snapshot.getChildren()) {
                            Ride ride = rideSnap.getValue(Ride.class);
                            if (ride == null) continue;

                            boolean match = true;
                            if (!TextUtils.isEmpty(origin) && !ride.getOrigin().toLowerCase().contains(origin.toLowerCase()))
                                match = false;
                            if (!TextUtils.isEmpty(destination) && !ride.getDestination().toLowerCase().contains(destination.toLowerCase()))
                                match = false;
                            if (!TextUtils.isEmpty(date) && !ride.getDate().equals(date))
                                match = false;

                            if (match) {
                                ride.setId(rideSnap.getKey());
                                rideList.add(ride);
                            }
                        }

                        if (rideList.isEmpty()) {
                            Toast.makeText(RideSearchActivity.this, "No se encontraron viajes", Toast.LENGTH_SHORT).show();
                        }

                        rideAdapter.updateList(rideList);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(RideSearchActivity.this, "Error al buscar viajes", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    @Override
    public void onRideClick(Ride ride) {
        // Pasajero ve confirmación
        Intent intent = new Intent(this, com.linkgo.view.ride.RideConfirmationActivity.class);
        intent.putExtra("origin", ride.getOrigin());
        intent.putExtra("destination", ride.getDestination());
        intent.putExtra("date", ride.getDate());
        intent.putExtra("time", ride.getTime());
        intent.putExtra("type", ride.getType());
        intent.putExtra("price", String.valueOf(ride.getPrice()));
        startActivity(intent);
    }
}
