package com.linkgo.utils;

public class Constants {

    // Roles de usuario
    public static final String ROLE_DRIVER = "driver";
    public static final String ROLE_PASSENGER = "passenger";

    // Estados del viaje
    public static final String STATUS_PENDING = "pending";
    public static final String STATUS_ACCEPTED = "accepted";
    public static final String STATUS_COMPLETED = "completed";
    public static final String STATUS_CANCELED = "canceled";

    // Métodos de pago
    public static final String PAYMENT_CASH = "efectivo";
    public static final String PAYMENT_YAPE = "yape";
    public static final String PAYMENT_CARD = "tarjeta";

    // Mensajes comunes
    public static final String MSG_NO_RIDES = "No se encontraron viajes disponibles.";
    public static final String MSG_RIDE_CREATED = "Viaje creado correctamente.";
    public static final String MSG_RIDE_COMPLETED = "El viaje se completó exitosamente.";
}
