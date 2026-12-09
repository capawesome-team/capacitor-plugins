package io.capawesome.capacitorjs.plugins.batteryoptimization;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.annotation.NonNull;
import io.capawesome.capacitorjs.plugins.batteryoptimization.classes.CustomExceptions;

public class BatteryOptimization {

    private final BatteryOptimizationPlugin plugin;

    public BatteryOptimization(BatteryOptimizationPlugin plugin) {
        this.plugin = plugin;
    }

    public boolean isBatteryOptimizationEnabled() {
        PowerManager powerManager = (PowerManager) plugin.getContext().getSystemService(Context.POWER_SERVICE);
        return !powerManager.isIgnoringBatteryOptimizations(plugin.getContext().getPackageName());
    }

    public void openBatteryOptimizationSettings() throws Exception {
        Intent intent = new Intent();
        intent.setAction(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startIntent(intent);
    }

    public void requestIgnoreBatteryOptimization() throws Exception {
        Intent intent = new Intent();
        intent.setAction(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.setData(Uri.parse("package:" + plugin.getContext().getPackageName()));
        startIntent(intent);
    }

    private void startIntent(@NonNull Intent intent) throws Exception {
        try {
            plugin.getContext().startActivity(intent);
        } catch (ActivityNotFoundException exception) {
            throw CustomExceptions.UNAVAILABLE;
        }
    }
}
