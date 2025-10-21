package com.linkgo.adapter;

import android.content.Context;
import android.content.Intent;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.FirebaseDatabase;
import com.linkgo.R;
import com.linkgo.model.Offer;
import com.linkgo.model.Ride;

import java.util.List;

public class RideAdapter extends RecyclerView.Adapter<RideAdapter.RideViewHolder> {

    private Context context;
    private List<Ride> rides;
    private String currentUserId;
    private boolean isDriver;
    private OnRideClickListener listener;

    public interface OnRideClickListener {
        void onRideClick(Ride ride);
    }

    public RideAdapter(Context context, List<Ride> rides, String currentUserId, boolean isDriver, OnRideClickListener listener) {
        this.context = context;
        this.rides = rides;
        this.currentUserId = currentUserId;
        this.isDriver = isDriver;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RideViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_ride, parent, false);
        return new RideViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RideViewHolder holder, int position) {
        Ride ride = rides.get(position);

        holder.tvOrigin.setText(ride.getOrigin());
        holder.tvDestination.setText(ride.getDestination());
        holder.tvPrice.setText("Precio: S/ " + ride.getPrice());
        holder.tvStatus.setText("Estado: " + ride.getStatus());

        // Ofertas visibles solo si es pasajero
        if (!isDriver) {
            holder.btnOffer.setVisibility(ride.getStatus().equals("pending") ? View.VISIBLE : View.GONE);
            holder.btnOffer.setOnClickListener(v -> showOfferDialog(ride));
        } else {
            holder.btnOffer.setVisibility(View.GONE);
            holder.tvOffers.setText("");
            if (ride.getOffers() != null) {
                for (Offer offer : ride.getOffers()) {
                    holder.tvOffers.append("Oferta: S/ " + offer.getOfferedPrice() + " de " + offer.getPassengerId() +
                            " - " + offer.getStatus() + "\n");
                }
            }
        }

        holder.btnShareLocation.setOnClickListener(v -> {
            if (ride.getLatitude() != null && ride.getLongitude() != null) {
                String mapsUrl = "https://www.google.com/maps/search/?api=1&query=" +
                        ride.getLatitude() + "," + ride.getLongitude();
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT,
                        "Ubicación del viaje: " + ride.getOrigin() + " → " + ride.getDestination() + "\n" + mapsUrl);
                context.startActivity(Intent.createChooser(shareIntent, "Compartir ubicación usando"));
            } else {
                Toast.makeText(context, "Ubicación no disponible aún", Toast.LENGTH_SHORT).show();
            }
        });

        holder.itemView.setOnClickListener(v -> listener.onRideClick(ride));
    }

    @Override
    public int getItemCount() {
        return rides.size();
    }

    public void updateList(List<Ride> newRides) {
        rides = newRides;
        notifyDataSetChanged();
    }

    private void showOfferDialog(Ride ride) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(context);
        builder.setTitle("Enviar Oferta");

        final EditText input = new EditText(context);
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        input.setHint("Ingrese su oferta (S/.)");
        builder.setView(input);

        builder.setPositiveButton("Enviar", (dialog, which) -> {
            String value = input.getText().toString().trim();
            if (value.isEmpty()) {
                Toast.makeText(context, "Debe ingresar un valor", Toast.LENGTH_SHORT).show();
                return;
            }
            double offeredPrice;
            try { offeredPrice = Double.parseDouble(value); }
            catch (NumberFormatException e) {
                Toast.makeText(context, "Precio inválido", Toast.LENGTH_SHORT).show();
                return;
            }

            Offer offer = new Offer(
                    FirebaseDatabase.getInstance().getReference().push().getKey(),
                    currentUserId,
                    offeredPrice,
                    "pending"
            );

            FirebaseDatabase.getInstance().getReference("rides")
                    .child(ride.getId())
                    .child("offers")
                    .child(offer.getId())
                    .setValue(offer)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) Toast.makeText(context, "Oferta enviada: S/ " + offeredPrice, Toast.LENGTH_SHORT).show();
                        else Toast.makeText(context, "Error al enviar oferta", Toast.LENGTH_SHORT).show();
                    });
        });

        builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    static class RideViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrigin, tvDestination, tvPrice, tvStatus, tvOffers;
        Button btnOffer, btnShareLocation;

        public RideViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrigin = itemView.findViewById(R.id.tvOrigin);
            tvDestination = itemView.findViewById(R.id.tvDestination);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvOffers = itemView.findViewById(R.id.tvOffers);
            btnOffer = itemView.findViewById(R.id.btnOffer);
            btnShareLocation = itemView.findViewById(R.id.btnShareLocation);
        }
    }
}
