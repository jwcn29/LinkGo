package com.linkgo.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.linkgo.R;
import com.linkgo.model.Offer;
import com.linkgo.model.Ride;

import java.util.List;

public class DriverTripsAdapter extends RecyclerView.Adapter<DriverTripsAdapter.ViewHolder> {

    private Context context;
    private List<Ride> rideList;
    private OnRideClickListener listener;

    public DriverTripsAdapter(Context context, List<Ride> rideList, OnRideClickListener listener) {
        this.context = context;
        this.rideList = rideList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_driver_trip, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Ride ride = rideList.get(position);

        holder.txtOrigin.setText(ride.getOrigin());
        holder.txtDestination.setText(ride.getDestination());
        holder.txtDate.setText(ride.getDate());

        long pendingOffers = ride.getOffers().stream()
                .filter(Offer::isPending)
                .count();

        holder.btnViewOffers.setText("Ofertas pendientes: " + pendingOffers);

        holder.btnViewOffers.setOnClickListener(v -> listener.onRideClick(position));
    }

    @Override
    public int getItemCount() {
        return rideList.size();
    }

    public interface OnRideClickListener {
        void onRideClick(int position);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtOrigin, txtDestination, txtDate;
        Button btnViewOffers;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtOrigin = itemView.findViewById(R.id.txtOrigin);
            txtDestination = itemView.findViewById(R.id.txtDestination);
            txtDate = itemView.findViewById(R.id.txtDate);
            btnViewOffers = itemView.findViewById(R.id.btnViewOffers);
        }
    }
}
