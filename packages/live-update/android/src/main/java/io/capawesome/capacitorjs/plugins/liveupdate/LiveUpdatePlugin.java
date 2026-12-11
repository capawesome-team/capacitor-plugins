package io.capawesome.capacitorjs.plugins.liveupdate;

import android.content.Context;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.JSObject;
import com.getcapacitor.Logger;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.WebViewListener;
import com.getcapacitor.annotation.CapacitorPlugin;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.CustomException;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.events.DownloadBundleProgressEvent;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.events.NextBundleSetEvent;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DeleteBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DownloadBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DownloadLatestBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.FetchChannelsOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.FetchLatestBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SetChannelOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SetConfigOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SetCustomIdOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SetNextBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SyncOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.DownloadLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchChannelsResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetBlockedBundlesResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetConfigResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetCurrentBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetDownloadedBundlesResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetNextBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.IsSyncingResult;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.EmptyCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.Result;
import io.capawesome.capacitorjs.plugins.liveupdate.providers.ionic.LiveUpdateIonicManager;
import io.ionic.liveupdateprovider.ProviderError;
import java.util.Map;

@CapacitorPlugin(name = "LiveUpdate")
public class LiveUpdatePlugin extends Plugin {

    public static final String TAG = "LiveUpdate";
    public static final String VERSION = "8.10.0";
    public static final String SHARED_PREFERENCES_NAME = "CapawesomeLiveUpdate"; // DO NOT CHANGE
    public static final String ERROR_APP_ID_MISSING = "appId must be configured.";
    public static final String ERROR_BUNDLE_DIRECTORY_NOT_FOUND = "Bundle directory could not be resolved.";
    public static final String ERROR_BUNDLE_ID_MISSING = "bundleId must be provided.";
    public static final String ERROR_BUNDLE_INDEX_HTML_MISSING = "The bundle does not contain an index.html file.";
    public static final String ERROR_BUNDLE_MOVE_FAILED = "Bundle could not be moved.";
    public static final String ERROR_CHECKSUM_CALCULATION_FAILED = "Failed to calculate checksum.";
    public static final String ERROR_CHECKSUM_MISMATCH = "Checksum mismatch.";
    public static final String ERROR_CUSTOM_ID_MISSING = "customId must be provided.";
    public static final String ERROR_DOWNLOAD_FAILED = "Bundle could not be downloaded.";
    public static final String ERROR_HTTP_TIMEOUT = "Request timed out.";
    public static final String ERROR_MANIFEST_INVALID = "The bundle manifest could not be read.";
    public static final String ERROR_PLUGIN_NOT_INITIALIZED = "Plugin is not initialized.";
    public static final String ERROR_URL_MISSING = "url must be provided.";
    public static final String ERROR_SIGNATURE_VERIFICATION_FAILED = "Signature verification failed.";
    public static final String ERROR_PUBLIC_KEY_INVALID = "Invalid public key.";
    public static final String ERROR_SIGNATURE_MISSING = "Bundle does not contain a signature.";
    public static final String ERROR_UNKNOWN_ERROR = "An unknown error has occurred.";
    public static final String EVENT_DOWNLOAD_BUNDLE_PROGRESS = "downloadBundleProgress";
    public static final String EVENT_NEXT_BUNDLE_SET = "nextBundleSet";
    public static final String EVENT_RELOADED = "reloaded";

    @Nullable
    private LiveUpdate implementation;

    private boolean webViewListenerRegistered = false;

    public void load() {
        try {
            implementation = new LiveUpdate(getLiveUpdateConfig(), this);
        } catch (Exception exception) {
            Logger.error(TAG, exception.getMessage(), exception);
        }
    }

    /**
     * Creates a manager for the Ionic Live Update Provider SDK. Invoked natively by
     * Federated Capacitor after resolving this plugin by its Capacitor plugin name.
     *
     * The SDK is a compileOnly dependency, so this class must load without it:
     * - It does NOT implement the SDK's `LiveUpdateProvider` interface, because superinterfaces
     *   are resolved when the class is loaded.
     * - The return type is `Object` instead of `ProviderManager`, because Capacitor calls
     *   `Class.getDeclaredMethods()` on every plugin class at load, which resolves the return
     *   and parameter types of all declared methods.
     *
     * Federated Capacitor falls back to resolving `createManager(Context, Map)` reflectively by
     * name and parameter types and casts the result, so neither must change. SDK types are only
     * referenced inside the method body, which is resolved lazily.
     */
    @NonNull
    public Object createManager(@NonNull Context context, @NonNull Map<String, ?> configuration) throws ProviderError.InvalidConfiguration {
        if (implementation == null) {
            throw new ProviderError.InvalidConfiguration(ERROR_PLUGIN_NOT_INITIALIZED, null);
        }
        return new LiveUpdateIonicManager(context, configuration, implementation);
    }

    @Override
    protected void handleOnResume() {
        super.handleOnResume();
        try {
            // Notify the implementation that the app has resumed
            if (implementation != null) {
                implementation.handleOnResume();
            }
            // Register WebView listener to trigger auto-update when page is loaded
            // Important: For some reason, the listener CANNOT be registered in the load() method
            // or constructor, it MUST be done here in onResume().
            if (!webViewListenerRegistered) {
                webViewListenerRegistered = true;
                getBridge().addWebViewListener(
                    new WebViewListener() {
                        @Override
                        public void onPageLoaded(WebView webView) {
                            if (implementation != null) {
                                implementation.handleOnPageLoaded();
                            }
                        }
                    }
                );
            }
        } catch (Exception exception) {
            Logger.error(TAG, exception.getMessage(), exception);
        }
    }

    @Override
    protected void handleOnStart() {
        super.handleOnStart();
        if (implementation != null) {
            implementation.handleOnStart();
        }
    }

    @Override
    protected void handleOnStop() {
        super.handleOnStop();
        if (implementation != null) {
            implementation.handleOnStop();
        }
    }

    @PluginMethod
    public void clearBlockedBundles(PluginCall call) {
        try {
            implementation.clearBlockedBundles();
            resolveCall(call);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void deleteBundle(PluginCall call) {
        try {
            String bundleId = call.getString("bundleId");
            if (bundleId == null) {
                rejectCall(call, new Exception(ERROR_BUNDLE_ID_MISSING));
                return;
            }

            DeleteBundleOptions options = new DeleteBundleOptions(bundleId);
            EmptyCallback callback = new EmptyCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.deleteBundle(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void downloadBundle(PluginCall call) {
        try {
            String artifactType = call.getString("artifactType", "zip");
            String bundleId = call.getString("bundleId");
            if (bundleId == null) {
                rejectCall(call, new Exception(ERROR_BUNDLE_ID_MISSING));
                return;
            }
            String checksum = call.getString("checksum");
            String signature = call.getString("signature");
            String url = call.getString("url");
            if (url == null) {
                rejectCall(call, new Exception(ERROR_URL_MISSING));
                return;
            }

            DownloadBundleOptions options = new DownloadBundleOptions(artifactType, bundleId, checksum, signature, url);
            EmptyCallback callback = new EmptyCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.downloadBundle(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void downloadLatestBundle(PluginCall call) {
        try {
            DownloadLatestBundleOptions options = new DownloadLatestBundleOptions(call);
            NonEmptyCallback<DownloadLatestBundleResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(DownloadLatestBundleResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.downloadLatestBundle(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void fetchChannels(PluginCall call) {
        try {
            FetchChannelsOptions options = new FetchChannelsOptions(call);
            NonEmptyCallback<FetchChannelsResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(FetchChannelsResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.fetchChannels(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void fetchLatestBundle(PluginCall call) {
        try {
            FetchLatestBundleOptions options = new FetchLatestBundleOptions(call);
            NonEmptyCallback<FetchLatestBundleResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(FetchLatestBundleResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.fetchLatestBundle(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getBlockedBundles(PluginCall call) {
        try {
            NonEmptyCallback<GetBlockedBundlesResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(GetBlockedBundlesResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            assert implementation != null;
            implementation.getBlockedBundles(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getBundles(PluginCall call) {
        try {
            NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
                @Override
                public void success(Result result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getBundles(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getDownloadedBundles(PluginCall call) {
        try {
            NonEmptyCallback<GetDownloadedBundlesResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(GetDownloadedBundlesResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            assert implementation != null;
            implementation.getDownloadedBundles(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getChannel(PluginCall call) {
        try {
            NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
                @Override
                public void success(Result result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getChannel(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getConfig(PluginCall call) {
        try {
            NonEmptyCallback<GetConfigResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(GetConfigResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            assert implementation != null;
            implementation.getConfig(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getCurrentBundle(PluginCall call) {
        try {
            NonEmptyCallback<GetCurrentBundleResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(GetCurrentBundleResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            assert implementation != null;
            implementation.getCurrentBundle(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getCustomId(PluginCall call) {
        try {
            NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
                @Override
                public void success(Result result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getCustomId(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getDeviceId(PluginCall call) {
        try {
            NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
                @Override
                public void success(Result result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getDeviceId(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getNextBundle(PluginCall call) {
        try {
            NonEmptyCallback<GetNextBundleResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(GetNextBundleResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            assert implementation != null;
            implementation.getNextBundle(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getVersionCode(PluginCall call) {
        try {
            NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
                @Override
                public void success(Result result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getVersionCode(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getVersionName(PluginCall call) {
        try {
            NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
                @Override
                public void success(Result result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getVersionName(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void isSyncing(PluginCall call) {
        try {
            NonEmptyCallback<IsSyncingResult> callback = new NonEmptyCallback<>() {
                @Override
                public void success(IsSyncingResult result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            assert implementation != null;
            implementation.isSyncing(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void ready(PluginCall call) {
        try {
            NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
                @Override
                public void success(Result result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.ready(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void reload(PluginCall call) {
        try {
            implementation.reload();
            resolveCall(call);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void reset(PluginCall call) {
        try {
            implementation.reset();
            resolveCall(call);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void resetConfig(PluginCall call) {
        try {
            implementation.resetConfig();
            resolveCall(call);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void setChannel(PluginCall call) {
        try {
            String channel = call.getString("channel");

            SetChannelOptions options = new SetChannelOptions(channel);
            EmptyCallback callback = new EmptyCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.setChannel(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void setConfig(PluginCall call) {
        try {
            SetConfigOptions options = new SetConfigOptions(call);
            implementation.setConfig(options);
            resolveCall(call);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void setCustomId(PluginCall call) {
        try {
            String customId = call.getString("customId");
            if (customId == null) {
                rejectCall(call, new Exception(ERROR_CUSTOM_ID_MISSING));
                return;
            }

            SetCustomIdOptions options = new SetCustomIdOptions(customId);
            EmptyCallback callback = new EmptyCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.setCustomId(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void setNextBundle(PluginCall call) {
        try {
            SetNextBundleOptions options = new SetNextBundleOptions(call);
            EmptyCallback callback = new EmptyCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.setNextBundle(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void sync(PluginCall call) {
        try {
            SyncOptions options = new SyncOptions(call);
            NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
                @Override
                public void success(Result result) {
                    resolveCall(call, result.toJSObject());
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.sync(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    public void notifyDownloadBundleProgressListeners(@NonNull DownloadBundleProgressEvent event) {
        notifyListeners(EVENT_DOWNLOAD_BUNDLE_PROGRESS, event.toJSObject(), false);
    }

    public void notifyNextBundleSetListeners(@NonNull NextBundleSetEvent event) {
        notifyListeners(EVENT_NEXT_BUNDLE_SET, event.toJSObject(), false);
    }

    public void notifyReloadedListeners() {
        JSObject event = new JSObject();
        notifyListeners(EVENT_RELOADED, event, true);
    }

    private LiveUpdateConfig getLiveUpdateConfig() {
        LiveUpdateConfig config = new LiveUpdateConfig();

        String appId = getConfig().getString("appId", config.getAppId());
        config.setAppId(appId);
        boolean autoBlockRolledBackBundles = getConfig().getBoolean("autoBlockRolledBackBundles", config.getAutoBlockRolledBackBundles());
        config.setAutoBlockRolledBackBundles(autoBlockRolledBackBundles);
        boolean autoDeleteBundles = getConfig().getBoolean("autoDeleteBundles", config.getAutoDeleteBundles());
        config.setAutoDeleteBundles(autoDeleteBundles);
        String autoUpdateStrategy = getConfig().getString("autoUpdateStrategy", config.getAutoUpdateStrategy());
        config.setAutoUpdateStrategy(autoUpdateStrategy);
        String defaultChannel = getConfig().getString("defaultChannel", config.getDefaultChannel());
        config.setDefaultChannel(defaultChannel);
        int httpTimeout = getConfig().getInt("httpTimeout", config.getHttpTimeout());
        config.setHttpTimeout(httpTimeout);
        String publicKey = getConfig().getString("publicKey", config.getPublicKey());
        config.setPublicKey(publicKey);
        int readyTimeout = getConfig().getInt("readyTimeout", config.getReadyTimeout());
        config.setReadyTimeout(readyTimeout);
        String serverDomain = getConfig().getString("serverDomain", config.getServerDomain());
        config.setServerDomain(serverDomain);

        return config;
    }

    private void resolveCall(@NonNull PluginCall call) {
        // After a reload, Capacitor's MessageHandler.java stores the reply channel of the new page only after it hands over the first call.
        // A result sent from a later main thread task always uses the new channel. Remove once ionic-team/capacitor#8383 is released.
        getBridge().executeOnMainThread(() -> call.resolve());
    }

    private void resolveCall(@NonNull PluginCall call, @NonNull JSObject result) {
        getBridge().executeOnMainThread(() -> call.resolve(result));
    }

    private void rejectCall(PluginCall call, Exception exception) {
        String message;
        if (exception.getMessage() == null) {
            message = ERROR_UNKNOWN_ERROR;
        } else {
            message = exception.getMessage();
        }
        Logger.error(TAG, message, exception);
        String code = exception instanceof CustomException ? ((CustomException) exception).getCode() : null;
        getBridge().executeOnMainThread(() -> call.reject(message, code));
    }
}
