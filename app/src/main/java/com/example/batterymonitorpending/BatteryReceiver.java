package com.example.batterymonitorpending;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import android.util.Log;
import android.widget.Toast;

public class BatteryReceiver extends BroadcastReceiver {

    private static final String TAG = "BatteryReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !Intent.ACTION_BATTERY_CHANGED.equals(intent.getAction())) {
            return;
        }

        int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1);

        String estado;
        switch (status) {
            case BatteryManager.BATTERY_STATUS_CHARGING:
                estado = "Cargando";
                break;
            case BatteryManager.BATTERY_STATUS_FULL:
                estado = "Carga completa";
                break;
            case BatteryManager.BATTERY_STATUS_DISCHARGING:
                estado = "Descargando";
                break;
            case BatteryManager.BATTERY_STATUS_NOT_CHARGING:
                estado = "Sin cargar";
                break;
            default:
                estado = "Desconocido";
                break;
        }

        String mensaje = "Nivel: " + level + "% - Estado: " + estado;
        Log.d(TAG, mensaje);
        Toast.makeText(context, mensaje, Toast.LENGTH_LONG).show();
    }

}
