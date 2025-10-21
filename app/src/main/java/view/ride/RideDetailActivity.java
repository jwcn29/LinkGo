package com.linkgo.view.ride;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.linkgo.R;
import com.linkgo.model.Offer;
import com.linkgo.model.Ride;

import java.util.ArrayList;
import java.util.List;

public class RideDetailActivity extends AppCompatActivity {

    private TextView tvOrigin, tvDestination, tvDate, tvPrice, tvStatus, tvOffers;
    private EditText etOfferPrice;
    private Button btnSendOffer, btnAcceptOffer;

    private String rideId;
    private String currentUserId;
    private boolean isDriver;

    private DatabaseReference rideRef;
    private Ride currentRide;
    private List<Offer> offerList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_detail);

        tvOrigin = findViewById(R.id.tvOrigin);
        tvDestination = findViewById(R.id.tvDestination);
        tvDate = findViewById(R.id.tvDate);
        tvPrice = findViewById(R.id.tvPrice);
        tvStatus = findViewById(R.id.tvStatus);
        tvOffers = findViewById(R.id.tvOffers);
        etOfferPrice = findViewById(R.id.etOfferPrice);
        btnSendOffer = findViewById(R.id.btnSendOffer);
        btnAcceptOffer = findViewById(R.id.btnAcceptOffer);

        rideId = getIntent().getStringExtra("rideId");
        currentUserId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        // 🔹 Supongamos que si es driver o passenger lo recibes como parámetro (puedes adaptarlo)
        isDriver = getIntent().getBooleanExtra("isDriver", false);

        rideRef = FirebaseDatabase.getInstance().getReference("rides").child(rideId);

        loadRideDetails();

        btnSendOffer.setOnClickListener(v -> sendOffer());
        btnAcceptOffer.setOnClickListener(v -> acceptFirstOffer());
    }

    private void loadRideDetails() {
        rideRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                currentRide = snapshot.getValue(Ride.class);
                if (currentRide != null) {
                    tvOrigin.setText("Origen: " + currentRide.getOrigin());
                    tvDestination.setText("Destino: " + currentRide.getDestination());
                    tvDate.setText("Fecha: " + currentRide.getDate());
                    tvPrice.setText("Precio base: S/ " + currentRide.getPrice());
                    tvStatus.setText("Estado: " + currentRide.getStatus());

                    offerList.clear();
                    tvOffers.setText("");

                    if (snapshot.hasChild("offers")) {
                        for (DataSnapshot offerSnap : snapshot.child("offers").getChildren()) {
                            Offer offer = offerSnap.getValue(Offer.class);
                            offerList.add(offer);
                            tvOffers.append("Oferta de " + offer.getPassengerId() + ": S/ " + offer.getOfferedPrice() + " (" + offer.getStatus() + ")\n");
                        }
                    }

                    // 🔹 Mostrar opciones según el rol
                    if (isDriver) {
                        etOfferPrice.setEnabled(false);
                        btnSendOffer.setEnabled(false);
                        btnAcceptOffer.setEnabled(true);
                    } else {
                        btnAcceptOffer.setEnabled(false);
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(RideDetailActivity.this, "Error al cargar detalles", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendOffer() {
        String priceStr = etOfferPrice.getText().toString().trim();
        if (TextUtils.isEmpty(priceStr)) {
            Toast.makeText(this, "Ingrese una tarifa de oferta", Toast.LENGTH_SHORT).show();
            return;
        }

        double offerPrice = Double.parseDouble(priceStr);
        String offerId = rideRef.child("offers").push().getKey();

        Offer offer = new Offer(offerId, currentUserId, offerPrice, "pending");

        rideRef.child("offers").child(offerId).setValue(offer)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Oferta enviada correctamente", Toast.LENGTH_SHORT).show();
                        etOfferPrice.setText("");
                    } else {
                        Toast.makeText(this, "Error al enviar oferta", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void acceptFirstOffer() {
        for (Offer offer : offerList) {
            if (offer.getStatus().equals("pending")) {
                // Aceptar la primera oferta pendiente
                rideRef.child("offers").child(offer.getId()).child("status").setValue("accepted");
                rideRef.child("passengerId").setValue(offer.getPassengerId());
                rideRef.child("status").setValue("accepted");

                Toast.makeText(this, "Oferta aceptada de: " + offer.getPassengerId(), Toast.LENGTH_SHORT).show();
                break;
            }
        }
    }
}
