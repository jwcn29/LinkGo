package com.linkgo.services;

import android.content.Context;
import android.location.Location;
import android.widget.Toast;

public class LocationService {
    private Context context;

    public LocationService(Context context) {
        this.context = context;
    }

    public void getCurrentLocation() {
        Toast.makeText(context, "Obteniendo ubicación actual...", Toast.LENGTH_SHORT).show();
    }
}
