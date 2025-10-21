package com.linkgo.view.ride;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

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

import java.util.ArrayList;
import java.util.List;

public class RideListActivity extends AppCompatActivity implements RideAdapter.OnRideClickListener {

    private static final String TAG = "RideListActivity";

    private RecyclerView recyclerView;
    private RideAdapter rideAdapter;
    private List<Ride> rides = new ArrayList<>();
    private String currentUserId;
    private boolean isDriver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_list);

        recyclerView = findViewById(R.id.rvRides);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        currentUserId = FirebaseAuth.getInstance().getCurrentUser() != null
                ? FirebaseAuth.getInstance().getCurrentUser().getUid()
                : "anon";

        isDriver = getIntent().getBooleanExtra("isDriver", false);

        rideAdapter = new RideAdapter(this, rides, currentUserId, isDriver, this);
        recyclerView.setAdapter(rideAdapter);

        FirebaseDatabase.getInstance().getReference("rides")
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        rides.clear();
                        for (DataSnapshot rideSnapshot : snapshot.getChildren()) {
                            Ride ride = rideSnapshot.getValue(Ride.class);
                            if (ride != null) {
                                if (ride.getId() == null || ride.getId().isEmpty()) {
                                    ride.setId(rideSnapshot.getKey());
                                }
                                rides.add(ride);
                            }
                        }
                        rideAdapter.updateList(rides);
                        Log.d(TAG, "Viajes actualizados: " + rides.size());
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.e(TAG, "Error al leer rides: " + error.getMessage());
                    }
                });
    }

    @Override
    public void onRideClick(Ride ride) {
        Intent intent;
        if (isDriver) {
            intent = new Intent(this, com.linkgo.view.ride.DriverTripsActivity.class);
            intent.putExtra("rideId", ride.getId());
        } else {
            intent = new Intent(this, com.linkgo.view.ride.RideConfirmationActivity.class);
            intent.putExtra("origin", ride.getOrigin());
            intent.putExtra("destination", ride.getDestination());
            intent.putExtra("date", ride.getDate());
            intent.putExtra("time", ride.getTime());
            intent.putExtra("type", ride.getType());
            intent.putExtra("price", String.valueOf(ride.getPrice()));
        }
        startActivity(intent);
    }
}
