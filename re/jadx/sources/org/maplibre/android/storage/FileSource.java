package org.maplibre.android.storage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.io.File;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.maplibre.android.MapLibre;
import org.maplibre.android.MapStrictMode;
import org.maplibre.android.constants.MapLibreConstants;
import org.maplibre.android.log.Logger;
import org.maplibre.android.util.TileServerOptions;
import org.maplibre.android.utils.FileUtils;
import org.maplibre.android.utils.ThreadUtils;

/* JADX INFO: loaded from: classes21.dex */
public class FileSource {
    private static FileSource INSTANCE = null;
    private static final String MAPBOX_SHARED_PREFERENCE_RESOURCES_CACHE_PATH = "fileSourceResourcesCachePath";
    private static final String TAG = "Mbgl-FileSource";
    private static String internalCachePath;

    @Nullable
    private static String resourcesCachePath;

    @Keep
    private long nativePtr;
    private static final Lock resourcesCachePathLoaderLock = new ReentrantLock();
    private static final Lock internalCachePathLoaderLock = new ReentrantLock();

    /* JADX INFO: renamed from: org.maplibre.android.storage.FileSource$1, reason: invalid class name */
    public class AnonymousClass1 {
        public final /* synthetic */ Context val$applicationContext;
        public final /* synthetic */ ResourcesCachePathChangeCallback val$callback;
        public final /* synthetic */ String val$path;

        public AnonymousClass1(Context context, String str, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
            this.val$applicationContext = context;
            this.val$path = str;
            this.val$callback = resourcesCachePathChangeCallback;
        }
    }

    public static class FileDirsPathsTask extends AsyncTask<Context, Void, Void> {
        private FileDirsPathsTask() {
        }

        public /* synthetic */ FileDirsPathsTask(int i2) {
            this();
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Context[] contextArr) {
            Context[] contextArr2 = contextArr;
            FileSource.getResourcesCachePath(contextArr2[0]);
            FileSource.getInternalCachePath(contextArr2[0]);
            return null;
        }
    }

    @Keep
    public interface ResourceTransformCallback {
        String onURL(int i2, String str);
    }

    @Keep
    public interface ResourcesCachePathChangeCallback {
        void onError(@NonNull String str);

        void onSuccess(@NonNull String str);
    }

    @NonNull
    private static String getCachePath(@NonNull Context context) {
        String string = context.getSharedPreferences(MapLibreConstants.MAPLIBRE_SHARED_PREFERENCES, 0).getString(MAPBOX_SHARED_PREFERENCE_RESOURCES_CACHE_PATH, null);
        if (isPathWritable(string)) {
            return string;
        }
        String defaultCachePath = getDefaultCachePath(context);
        context.getSharedPreferences(MapLibreConstants.MAPLIBRE_SHARED_PREFERENCES, 0).edit().remove(MAPBOX_SHARED_PREFERENCE_RESOURCES_CACHE_PATH).apply();
        return defaultCachePath;
    }

    @NonNull
    private static String getDefaultCachePath(@NonNull Context context) {
        File externalFilesDir;
        return (isExternalStorageConfiguration(context) && isExternalStorageReadable() && (externalFilesDir = context.getExternalFilesDir(null)) != null) ? externalFilesDir.getAbsolutePath() : context.getFilesDir().getAbsolutePath();
    }

    @UiThread
    public static synchronized FileSource getInstance(@NonNull Context context) {
        try {
            if (INSTANCE == null) {
                String resourcesCachePath2 = getResourcesCachePath(context);
                FileSource fileSource = new FileSource();
                fileSource.initialize(MapLibre.getApiKey(), resourcesCachePath2, MapLibre.getTileServerOptions());
                INSTANCE = fileSource;
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    public static String getInternalCachePath(@NonNull Context context) {
        internalCachePathLoaderLock.lock();
        try {
            if (internalCachePath == null) {
                internalCachePath = context.getCacheDir().getAbsolutePath();
            }
            return internalCachePath;
        } finally {
            internalCachePathLoaderLock.unlock();
        }
    }

    @NonNull
    public static String getResourcesCachePath(@NonNull Context context) {
        resourcesCachePathLoaderLock.lock();
        try {
            if (resourcesCachePath == null) {
                resourcesCachePath = getCachePath(context);
            }
            return resourcesCachePath;
        } finally {
            resourcesCachePathLoaderLock.unlock();
        }
    }

    @Keep
    private native void initialize(String str, String str2, TileServerOptions tileServerOptions);

    @UiThread
    public static void initializeFileDirsPaths(Context context) {
        ThreadUtils.checkThread(TAG);
        new FileDirsPathsTask(0).execute(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void internalSetResourcesCachePath(@NonNull Context context, @NonNull String str, @NonNull final ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
        final FileSource fileSource = getInstance(context);
        final boolean zIsActivated = fileSource.isActivated();
        if (!zIsActivated) {
            fileSource.activate();
        }
        fileSource.setResourceCachePath(str, new ResourcesCachePathChangeCallback() { // from class: org.maplibre.android.storage.FileSource.2
            @Override // org.maplibre.android.storage.FileSource.ResourcesCachePathChangeCallback
            public final void onError(@NonNull String str2) {
                if (!zIsActivated) {
                    fileSource.deactivate();
                }
                resourcesCachePathChangeCallback.onError(str2);
            }

            @Override // org.maplibre.android.storage.FileSource.ResourcesCachePathChangeCallback
            public final void onSuccess(@NonNull String str2) {
                if (!zIsActivated) {
                    fileSource.deactivate();
                }
                FileSource.resourcesCachePathLoaderLock.lock();
                FileSource.resourcesCachePath = str2;
                FileSource.resourcesCachePathLoaderLock.unlock();
                resourcesCachePathChangeCallback.onSuccess(str2);
            }
        });
    }

    private static boolean isExternalStorageConfiguration(@NonNull Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                return bundle.getBoolean(MapLibreConstants.KEY_META_DATA_SET_STORAGE_EXTERNAL, false);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Logger.e(TAG, "Failed to read the package metadata: ", e2);
            MapStrictMode.strictModeViolation(e2);
        } catch (Exception e3) {
            Logger.e(TAG, "Failed to read the storage key: ", e3);
            MapStrictMode.strictModeViolation(e3);
        }
        return false;
    }

    public static boolean isExternalStorageReadable() {
        String externalStorageState = Environment.getExternalStorageState();
        if ("mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) {
            return true;
        }
        Logger.w(TAG, "External storage was requested but it isn't readable. For API level < 18 make sure you've requested READ_EXTERNAL_STORAGE or WRITE_EXTERNAL_STORAGE permissions in your app Manifest (defaulting to internal storage).");
        return false;
    }

    private static boolean isPathWritable(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return new File(str).canWrite();
    }

    @Keep
    private native void setResourceCachePath(String str, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback);

    @Deprecated
    public static void setResourcesCachePath(@NonNull Context context, @NonNull String str, @NonNull ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
        setResourcesCachePath(str, resourcesCachePathChangeCallback);
    }

    public static void setResourcesCachePath(@NonNull String str, @NonNull ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
        Context applicationContext = MapLibre.getApplicationContext();
        getInstance(applicationContext);
        if (str.equals(getResourcesCachePath(applicationContext))) {
            resourcesCachePathChangeCallback.onSuccess(str);
        } else {
            new FileUtils.CheckFileWritePermissionTask(new AnonymousClass1(applicationContext, str, resourcesCachePathChangeCallback)).execute(new File(str));
        }
    }

    @Keep
    public native void activate();

    @Keep
    public native void deactivate();

    @Keep
    public native void finalize() throws Throwable;

    @NonNull
    @Keep
    public native String getApiBaseUrl();

    @NonNull
    @Keep
    public native String getApiKey();

    @Keep
    public native boolean isActivated();

    @Keep
    public native void setApiBaseUrl(String str);

    @Keep
    public native void setApiKey(String str);

    @Keep
    public native void setResourceTransform(ResourceTransformCallback resourceTransformCallback);

    @Keep
    public native void setTileServerOptions(TileServerOptions tileServerOptions);
}
