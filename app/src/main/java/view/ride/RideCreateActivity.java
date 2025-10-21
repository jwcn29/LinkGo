package com.linkgo.view.ride;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.linkgo.R;

import java.util.Calendar;

public class RideCreateActivity extends AppCompatActivity {

    private TextInputEditText etOrigin, etDestination, etDate, etTime, etPrice;
    private Spinner spType;
    private Button btnCreateRide;

    private double calculatedPrice = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_create);

        // 🔹 Referencias UI
        etOrigin = findViewById(R.id.etOrigin);
        etDestination = findViewById(R.id.etDestination);
        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        etPrice = findViewById(R.id.etPrice);
        spType = findViewById(R.id.spType);
        btnCreateRide = findViewById(R.id.btnCreateRide);

        // 🔹 Spinner de tipo de vehículo
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.vehicle_types, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spType.setAdapter(adapter);

        // 🔹 Selección de fecha
        etDate.setOnClickListener(v -> showDatePicker());

        // 🔹 Selección de hora
        etTime.setOnClickListener(v -> showTimePicker());

        // 🔹 Botón Crear Viaje
        btnCreateRide.setOnClickListener(v -> createRide());
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, selectedYear, selectedMonth, selectedDay) ->
                        etDate.setText(selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear),
                year, month, day);
        datePickerDialog.show();
    }

    private void showTimePicker() {
        final Calendar c = Calendar.getInstance();
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, selectedHour, selectedMinute) ->
                        etTime.setText(String.format("%02d:%02d", selectedHour, selectedMinute)),
                hour, minute, true);
        timePickerDialog.show();
    }

    private void createRide() {
        String origin = etOrigin.getText().toString().trim();
        String destination = etDestination.getText().toString().trim();
        String date = etDate.getText().toString().trim();
        String time = etTime.getText().toString().trim();
        String vehicle = spType.getSelectedItem().toString();
        String priceInput = etPrice.getText().toString().trim();

        // 🔹 Validación de campos
        if (origin.isEmpty() || destination.isEmpty() || date.isEmpty() || time.isEmpty() || priceInput.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            calculatedPrice = Double.parseDouble(priceInput);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese un precio válido", Toast.LENGTH_SHORT).show();
            return;
        }

        // 🔹 Enviar datos a RideConfirmationActivity
        Intent intent = new Intent(RideCreateActivity.this, com.linkgo.view.ride.RideConfirmationActivity.class);
        intent.putExtra("origin", origin);
        intent.putExtra("destination", destination);
        intent.putExtra("date", date);
        intent.putExtra("time", time);
        intent.putExtra("type", vehicle);
        intent.putExtra("price", String.format("%.2f", calculatedPrice));
        startActivity(intent);
    }
}
