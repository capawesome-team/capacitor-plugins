package io.capawesome.capacitorjs.plugins.batteryoptimization;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "BatteryOptimization")
public class BatteryOptimizationPlugin extends Plugin {

    private BatteryOptimization implementation;

    @Override
    public void load() {
        implementation = new BatteryOptimization(this);
    }

    @PluginMethod
    public void isBatteryOptimizationEnabled(PluginCall call) {
        try {
            JSObject ret = new JSObject();
            ret.put("enabled", implementation.isBatteryOptimizationEnabled());
            call.resolve(ret);
        } catch (Exception exception) {
            call.reject(exception.getMessage());
        }
    }

    @PluginMethod
    public void openBatteryOptimizationSettings(PluginCall call) {
        try {
            implementation.openBatteryOptimizationSettings();
            call.resolve();
        } catch (Exception exception) {
            call.reject(exception.getMessage());
        }
    }

    @PluginMethod
    public void requestIgnoreBatteryOptimization(PluginCall call) {
        try {
            implementation.requestIgnoreBatteryOptimization();
            call.resolve();
        } catch (Exception exception) {
            call.reject(exception.getMessage());
        }
    }
}
