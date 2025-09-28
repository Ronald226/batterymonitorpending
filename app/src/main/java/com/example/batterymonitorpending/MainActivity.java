package com.example.batterymonitorpending;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private PendingIntent pendingIntent;
    private BatteryReceiver batteryReceiver = new BatteryReceiver();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Creamos un Intent explícito para el receiver
        Intent intent = new Intent(this, BatteryReceiver.class);

        // Construimos el PendingIntent para enviar broadcasts
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            pendingIntent = PendingIntent.getBroadcast(this, 0, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        } else {
            pendingIntent = PendingIntent.getBroadcast(this, 0, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Registramos dinámicamente el BroadcastReceiver
        IntentFilter filter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(batteryReceiver, filter, Context.RECEIVER_EXPORTED);
        } else {
            registerReceiver(batteryReceiver, filter);
        }

        Log.d(TAG, "BroadcastReceiver registrado satisfactoriamente");

        // Disparamos manualmente el PendingIntent para probar (simulación)
        try {
            pendingIntent.send(); // Esto envía el broadcast a BatteryReceiver
        } catch (PendingIntent.CanceledException e) {
            Log.e(TAG, "Error al enviar PendingIntent", e);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(batteryReceiver);
        Log.d(TAG, "BroadcastReceiver desregistrado satisfactoriamente");
    }
}