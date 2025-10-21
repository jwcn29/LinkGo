package com.linkgo.view.ride;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.linkgo.R;
import com.linkgo.adapter.DriverTripsAdapter;
import com.linkgo.model.Ride;

import java.util.ArrayList;
import java.util.List;

public class DriverTripsActivity extends AppCompatActivity implements DriverTripsAdapter.OnRideClickListener {

    private RecyclerView recyclerView;
    private DriverTripsAdapter adapter;
    private List<Ride> driverTripsList;
    private TextView tvNoTrips;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_trips);

        recyclerView = findViewById(R.id.recyclerViewDriverTrips);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        tvNoTrips = findViewById(R.id.tvNoTrips);

        driverTripsList = new ArrayList<>();
        loadDummyData();

        updateNoTripsMessage();

        adapter = new DriverTripsAdapter(this, driverTripsList, this);
        recyclerView.setAdapter(adapter);
    }

    private void updateNoTripsMessage() {
        if (driverTripsList.isEmpty()) {
            tvNoTrips.setVisibility(View.VISIBLE);
        } else {
            tvNoTrips.setVisibility(View.GONE);
        }
    }

    @Override
    public void onRideClick(int position) {
        Ride selectedRide = driverTripsList.get(position);
        Toast.makeText(this, "Seleccionaste viaje: " +
                selectedRide.getOrigin() + " → " +
                selectedRide.getDestination(), Toast.LENGTH_SHORT).show();
    }

    private void loadDummyData() {
        driverTripsList.add(new Ride("Lima", "Cusco", "2025-10-20"));
        driverTripsList.add(new Ride("Arequipa", "Puno", "2025-10-22"));
        driverTripsList.add(new Ride("Trujillo", "Chiclayo", "2025-10-25"));
    }
}
