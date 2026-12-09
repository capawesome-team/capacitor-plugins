package io.capawesome.capacitorjs.plugins.badge;

import androidx.annotation.NonNull;
import com.getcapacitor.JSObject;
import com.getcapacitor.Logger;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import io.capawesome.capacitorjs.plugins.badge.classes.CustomException;

@CapacitorPlugin(name = "Badge", permissions = @Permission(strings = {}, alias = "display"))
public class BadgePlugin extends Plugin {

    public static final String ERROR_UNKNOWN_ERROR = "An unknown error has occurred.";
    public static final String TAG = "BadgePlugin";

    private Badge implementation;

    @Override
    public void load() {
        BadgeConfig config = getBadgeConfig();
        implementation = new Badge(getContext(), config);
    }

    @Override
    public void handleOnResume() {
        super.handleOnResume();
        implementation.handleOnResume();
    }

    @Override
    @PluginMethod
    public void checkPermissions(PluginCall call) {
        try {
            if (!implementation.isBadgeCounterSupported()) {
                rejectCallAsUnavailable(call);
                return;
            }
            super.checkPermissions(call);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @Override
    @PluginMethod
    public void requestPermissions(PluginCall call) {
        try {
            if (!implementation.isBadgeCounterSupported()) {
                rejectCallAsUnavailable(call);
                return;
            }
            super.requestPermissions(call);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void get(PluginCall call) {
        try {
            if (!implementation.isBadgeCounterSupported()) {
                rejectCallAsUnavailable(call);
                return;
            }
            int count = implementation.get();
            JSObject ret = new JSObject();
            ret.put("count", count);
            call.resolve(ret);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void set(PluginCall call) {
        try {
            int count = call.getInt("count", 0);
            implementation.set(count);
            call.resolve();
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void increase(PluginCall call) {
        try {
            implementation.increase();
            call.resolve();
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void decrease(PluginCall call) {
        try {
            implementation.decrease();
            call.resolve();
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void clear(PluginCall call) {
        try {
            implementation.clear();
            call.resolve();
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void isAvailable(PluginCall call) {
        try {
            boolean isAvailable = implementation.isBadgeCounterSupported();
            JSObject ret = new JSObject();
            ret.put("isAvailable", isAvailable);
            call.resolve(ret);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void isSupported(PluginCall call) {
        try {
            boolean isSupported = implementation.isSupported();
            JSObject ret = new JSObject();
            ret.put("isSupported", isSupported);
            call.resolve(ret);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    private BadgeConfig getBadgeConfig() {
        BadgeConfig config = new BadgeConfig();

        Boolean persist = getConfig().getBoolean("persist", config.getPersist());
        config.setPersist(persist);
        Boolean autoClear = getConfig().getBoolean("autoClear", config.getAutoClear());
        config.setAutoClear(autoClear);

        return config;
    }

    private void rejectCall(@NonNull PluginCall call, @NonNull Exception exception) {
        String message = exception.getMessage();
        if (message == null) {
            message = ERROR_UNKNOWN_ERROR;
        }
        Logger.error(TAG, message, exception);
        String code = exception instanceof CustomException ? ((CustomException) exception).getCode() : null;
        if (code == null) {
            call.reject(message);
        } else {
            call.reject(message, code);
        }
    }

    private void rejectCallAsUnavailable(@NonNull PluginCall call) {
        call.unavailable("This method is not available on this device.");
    }
}
