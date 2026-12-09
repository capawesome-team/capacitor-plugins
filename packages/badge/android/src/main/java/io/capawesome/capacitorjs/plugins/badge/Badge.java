package io.capawesome.capacitorjs.plugins.badge;

import android.content.Context;
import android.content.SharedPreferences;
import com.getcapacitor.Logger;
import io.capawesome.capacitorjs.plugins.badge.classes.CustomException;
import io.capawesome.capacitorjs.plugins.badge.classes.CustomExceptions;
import me.leolin.shortcutbadger.ShortcutBadger;

public class Badge {

    private static final String STORAGE_KEY = "capacitor.badge";
    private Context context;
    private BadgeConfig config;

    Badge(Context context, BadgeConfig config) {
        this.config = config;
        if (ShortcutBadger.isBadgeCounterSupported(context)) {
            this.context = context;
        } else {
            this.context = context.getApplicationContext();
        }
        boolean restoreCount = this.config.getPersist();
        if (restoreCount) {
            trySet(get());
        }
    }

    public void handleOnResume() {
        boolean resetCount = this.config.getAutoClear();
        if (resetCount) {
            trySet(0);
        }
    }

    public int get() {
        return getPrefs().getInt(STORAGE_KEY, 0);
    }

    public void set(int count) throws CustomException {
        sendCountToLauncher(count);
        SharedPreferences.Editor editor = getPrefs().edit();
        editor.putInt(STORAGE_KEY, count);
        editor.apply();
    }

    public void increase() throws CustomException {
        int count = get();
        set(count + 1);
    }

    public void decrease() throws CustomException {
        int count = get();
        // Also call the launcher at 0, so that a launcher that does not accept the badge rejects the call.
        set(Math.max(count - 1, 0));
    }

    public void clear() throws CustomException {
        set(0);
    }

    public boolean isBadgeCounterSupported() {
        return ShortcutBadger.isBadgeCounterSupported(context);
    }

    public boolean isSupported() {
        int count = get();
        // Doing this check causes the side effect of resetting the counter if it's supported.
        boolean isSupported = isBadgeCounterSupported();
        if (isSupported) {
            trySet(count);
        }
        return isSupported;
    }

    private SharedPreferences getPrefs() {
        return context.getSharedPreferences(STORAGE_KEY, Context.MODE_PRIVATE);
    }

    private void sendCountToLauncher(int count) throws CustomException {
        boolean isAccepted = ShortcutBadger.applyCount(context, count);
        if (!isAccepted) {
            throw CustomExceptions.UNAVAILABLE;
        }
    }

    private void trySet(int count) {
        try {
            set(count);
        } catch (CustomException exception) {
            // A launcher that does not accept the badge is expected here, so nothing is logged.
        } catch (Exception exception) {
            Logger.warn(BadgePlugin.TAG, "Failed to set the badge count: " + exception.getMessage());
        }
    }
}
