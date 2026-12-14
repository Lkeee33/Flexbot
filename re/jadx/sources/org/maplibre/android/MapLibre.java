package org.maplibre.android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import org.maplibre.android.constants.MapLibreConstants;
import org.maplibre.android.exceptions.MapLibreConfigurationException;
import org.maplibre.android.net.ConnectivityReceiver;
import org.maplibre.android.storage.FileSource;
import org.maplibre.android.util.DefaultStyle;
import org.maplibre.android.util.TileServerOptions;
import org.maplibre.android.utils.ThreadUtils;
import timber.log.Timber;

/* JADX INFO: loaded from: classes21.dex */
@Keep
@SuppressLint({"StaticFieldLeak"})
@UiThread
public final class MapLibre {
    private static MapLibre INSTANCE = null;
    private static final String TAG = "Mbgl-MapLibre";
    private static ModuleProvider moduleProvider;

    @Nullable
    private String apiKey;
    private Context context;

    @Nullable
    private TileServerOptions tileServerOptions;

    public MapLibre(@NonNull Context context, @Nullable String str) {
        this.context = context;
        this.apiKey = str;
    }

    public MapLibre(@NonNull Context context, @Nullable String str, @NonNull TileServerOptions tileServerOptions) {
        this.context = context;
        this.apiKey = str;
        this.tileServerOptions = tileServerOptions;
    }

    @Nullable
    public static String getApiKey() {
        validateMapLibre();
        return INSTANCE.apiKey;
    }

    @NonNull
    public static Context getApplicationContext() {
        validateMapLibre();
        return INSTANCE.context;
    }

    private static AssetManager getAssetManager() {
        return getApplicationContext().getResources().getAssets();
    }

    @NonNull
    @UiThread
    public static synchronized MapLibre getInstance(@NonNull Context context) {
        return getInstance(context, null, WellKnownTileServer.MapLibre);
    }

    @NonNull
    @UiThread
    public static synchronized MapLibre getInstance(@NonNull Context context, @Nullable String str, @NonNull WellKnownTileServer wellKnownTileServer) {
        return getInstance(context, str, wellKnownTileServer, null);
    }

    @NonNull
    @UiThread
    public static synchronized MapLibre getInstance(@NonNull Context context, @Nullable String str, @NonNull WellKnownTileServer wellKnownTileServer, @Nullable RenderingEngine.Type type) {
        try {
            ThreadUtils.init(context);
            ThreadUtils.checkThread(TAG);
            MapLibre mapLibre = INSTANCE;
            if (mapLibre == null) {
                Timber.plant(new Timber.Tree[0]);
                Context applicationContext = context.getApplicationContext();
                if (type == null) {
                    type = RenderingEngine.getDefaultRenderingEngine(applicationContext);
                }
                RenderingEngine.setCurrentType(type);
                FileSource.initializeFileDirsPaths(applicationContext);
                INSTANCE = new MapLibre(applicationContext, str);
                ConnectivityReceiver.instance(applicationContext);
            } else {
                mapLibre.apiKey = str;
            }
            TileServerOptions tileServerOptions = TileServerOptions.get(wellKnownTileServer);
            INSTANCE.tileServerOptions = tileServerOptions;
            FileSource fileSource = FileSource.getInstance(context);
            fileSource.setTileServerOptions(tileServerOptions);
            fileSource.setApiKey(str);
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    @NonNull
    public static ModuleProvider getModuleProvider() {
        if (moduleProvider == null) {
            moduleProvider = new ModuleProviderImpl();
        }
        return moduleProvider;
    }

    @Nullable
    public static DefaultStyle getPredefinedStyle(String str) {
        validateMapLibre();
        TileServerOptions tileServerOptions = INSTANCE.tileServerOptions;
        if (tileServerOptions == null) {
            return null;
        }
        for (DefaultStyle defaultStyle : tileServerOptions.getDefaultStyles()) {
            if (defaultStyle.getName().equalsIgnoreCase(str)) {
                return defaultStyle;
            }
        }
        return null;
    }

    @Nullable
    public static DefaultStyle[] getPredefinedStyles() {
        validateMapLibre();
        TileServerOptions tileServerOptions = INSTANCE.tileServerOptions;
        if (tileServerOptions != null) {
            return tileServerOptions.getDefaultStyles();
        }
        return null;
    }

    @Nullable
    public static TileServerOptions getTileServerOptions() {
        validateMapLibre();
        return INSTANCE.tileServerOptions;
    }

    public static boolean hasInstance() {
        return INSTANCE != null;
    }

    public static boolean isApiKeyValid(@Nullable String str) {
        if (str == null) {
            return false;
        }
        return !str.trim().toLowerCase(MapLibreConstants.MAPLIBRE_LOCALE).isEmpty();
    }

    public static synchronized Boolean isConnected() {
        ConnectivityReceiver connectivityReceiverInstance;
        Boolean bool;
        validateMapLibre();
        connectivityReceiverInstance = ConnectivityReceiver.instance(INSTANCE.context);
        bool = connectivityReceiverInstance.connected;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : connectivityReceiverInstance.isNetworkActive());
    }

    public static void setApiKey(String str) {
        validateMapLibre();
        throwIfApiKeyInvalid(str);
        INSTANCE.apiKey = str;
        FileSource.getInstance(getApplicationContext()).setApiKey(str);
    }

    public static synchronized void setConnected(Boolean bool) {
        validateMapLibre();
        ConnectivityReceiver connectivityReceiverInstance = ConnectivityReceiver.instance(INSTANCE.context);
        connectivityReceiverInstance.connected = bool;
        connectivityReceiverInstance.notifyListeners(bool != null ? bool.booleanValue() : connectivityReceiverInstance.isNetworkActive());
    }

    public static void setModuleProvider(ModuleProvider moduleProvider2) {
        moduleProvider = moduleProvider2;
    }

    public static void throwIfApiKeyInvalid(@Nullable String str) {
        if (!isApiKeyValid(str)) {
            throw new MapLibreConfigurationException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("A valid API key is required, currently provided key is: ", str));
        }
    }

    private static void validateMapLibre() {
        if (INSTANCE == null) {
            throw new MapLibreConfigurationException();
        }
    }
}
