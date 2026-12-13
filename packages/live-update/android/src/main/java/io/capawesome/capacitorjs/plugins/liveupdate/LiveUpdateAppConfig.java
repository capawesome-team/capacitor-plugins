package io.capawesome.capacitorjs.plugins.liveupdate;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * The configuration of a {@link LiveUpdateApp}. A value that is not set keeps the default of the plugin.
 */
public class LiveUpdateAppConfig {

    @NonNull
    private final String appId;

    @Nullable
    private String channel = null;

    @Nullable
    private Integer httpTimeout = null;

    @Nullable
    private String publicKey = null;

    @Nullable
    private String serverDomain = null;

    @Nullable
    private String versionCode = null;

    @Nullable
    private String versionName = null;

    public LiveUpdateAppConfig(@NonNull String appId) {
        this.appId = appId;
    }

    @NonNull
    public LiveUpdateAppConfig setChannel(@NonNull String channel) {
        this.channel = channel;
        return this;
    }

    @NonNull
    public LiveUpdateAppConfig setHttpTimeout(int httpTimeout) {
        this.httpTimeout = httpTimeout;
        return this;
    }

    @NonNull
    public LiveUpdateAppConfig setPublicKey(@NonNull String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    @NonNull
    public LiveUpdateAppConfig setServerDomain(@NonNull String serverDomain) {
        this.serverDomain = serverDomain;
        return this;
    }

    /**
     * Replaces the version code of the host app in every check, and a change of it resets the bundle of the app.
     */
    @NonNull
    public LiveUpdateAppConfig setVersionCode(@NonNull String versionCode) {
        this.versionCode = versionCode;
        return this;
    }

    /**
     * Replaces the version name of the host app in every check, and a change of it resets the bundle of the app.
     */
    @NonNull
    public LiveUpdateAppConfig setVersionName(@NonNull String versionName) {
        this.versionName = versionName;
        return this;
    }

    @NonNull
    String getAppId() {
        return appId;
    }

    @Nullable
    String getChannel() {
        return channel;
    }

    @Nullable
    Integer getHttpTimeout() {
        return httpTimeout;
    }

    @Nullable
    String getPublicKey() {
        return publicKey;
    }

    @Nullable
    String getServerDomain() {
        return serverDomain;
    }

    @Nullable
    String getVersionCode() {
        return versionCode;
    }

    @Nullable
    String getVersionName() {
        return versionName;
    }
}
