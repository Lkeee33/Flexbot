package org.maplibre.android;

import org.maplibre.android.log.Logger;
import org.maplibre.android.module.loader.LibraryLoaderProviderImpl;
import org.maplibre.android.utils.PlatformUtils;

/* JADX INFO: loaded from: classes21.dex */
public abstract class LibraryLoader {
    private static final LibraryLoader DEFAULT;
    private static final String TAG = "Mbgl-LibraryLoader";
    private static boolean handleLoadError;
    private static boolean loaded;
    private static volatile LibraryLoader loader;

    static {
        ((ModuleProviderImpl) MapLibre.getModuleProvider()).getClass();
        new LibraryLoaderProviderImpl();
        LibraryLoaderProviderImpl.SystemLibraryLoader systemLibraryLoader = new LibraryLoaderProviderImpl.SystemLibraryLoader(0);
        DEFAULT = systemLibraryLoader;
        loader = systemLibraryLoader;
        handleLoadError = false;
    }

    public static void enableErrorHandling(boolean z2) {
        handleLoadError = z2;
    }

    public static synchronized void load() {
        try {
            if (!loaded) {
                loaded = true;
                loader.load$1();
            }
        } catch (UnsatisfiedLinkError e2) {
            loaded = false;
            Logger.e(TAG, "Failed to load native shared library.", e2);
            MapStrictMode.strictModeViolation("Failed to load native shared library.", e2);
            if (!handleLoadError && !PlatformUtils.isTest()) {
                throw e2;
            }
        }
    }

    public static void setLibraryLoader(LibraryLoader libraryLoader) {
        loader = libraryLoader;
    }

    public abstract void load$1();
}
