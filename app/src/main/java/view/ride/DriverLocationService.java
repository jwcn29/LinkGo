package com.linkgo.service;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Build;
import android.os.IBinder;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.database.FirebaseDatabase;

public class DriverLocationService extends Service {

    public static final String CHANNEL_ID = "DriverLocationChannel";
    public static final String EXTRA_RIDE_ID = "rideId";

    private FusedLocationProviderClient fusedLocationClient;
    private LocationCallback locationCallback;
    private String rideId;

    @Override
    public void onCreate() {
        super.onCreate();
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult locationResult) {
                if (locationResult == null) return;

                Location location = locationResult.getLastLocation();
                if (location != null && rideId != null) {
                    double lat = location.getLatitude();
                    double lon = location.getLongitude();

                    // Actualizar Firebase
                    FirebaseDatabase.getInstance().getReference("rides")
                            .child(rideId)
                            .child("latitude")
                            .setValue(lat);
                    FirebaseDatabase.getInstance().getReference("rides")
                            .child(rideId)
                            .child("longitude")
                            .setValue(lon);
                }
            }
        };
    }

    private void startLocationUpdates() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            stopSelf();
            return;
        }

        LocationRequest request = LocationRequest.create();
        request.setInterval(5000); // 5 segundos
        request.setFastestInterval(3000); // 3 segundos
        request.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

        fusedLocationClient.requestLocationUpdates(request, locationCallback, null);
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel serviceChannel = new NotificationChannel(
                    CHANNEL_ID,
                    "Driver Location Updates",
                    NotificationManager.IMPORTANCE_LOW
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) manager.createNotificationChannel(serviceChannel);
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        rideId = intent.getStringExtra(EXTRA_RIDE_ID);

        createNotificationChannel();

        // 🔹 Usar icono predeterminado de Android para evitar errores
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("LinkGo")
                .setContentText("Compartiendo ubicación en tiempo real")
                .setSmallIcon(android.R.drawable.ic_menu_mylocation)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .build();

        startForeground(1, notification);
        startLocationUpdates();

        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        fusedLocationClient.removeLocationUpdates(locationCallback);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null; // No es un servicio ligado
    }
}
