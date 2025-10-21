package com.linkgo.view.ride;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.linkgo.R;
import com.linkgo.model.Ride;

public class DriverLocationActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private String rideId;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_location);

        // Obtener el ID del viaje desde el Intent
        rideId = getIntent().getStringExtra("rideId");

        // Configurar el mapa
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.mapDriverLocation);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Escuchar la ubicación del conductor en tiempo real
        FirebaseDatabase.getInstance().getReference("rides")
                .child(rideId)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Ride ride = snapshot.getValue(Ride.class);
                        if (ride != null && ride.getLatitude() != null && ride.getLongitude() != null) {
                            LatLng driverLatLng = new LatLng(ride.getLatitude(), ride.getLongitude());
                            mMap.clear();
                            mMap.addMarker(new MarkerOptions().position(driverLatLng).title("Conductor"));
                            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(driverLatLng, 15));
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {}
                });
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
    }
}
