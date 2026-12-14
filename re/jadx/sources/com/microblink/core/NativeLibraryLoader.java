package com.microblink.core;

import android.util.Log;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u001e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/microblink/core/NativeLibraryLoader;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "libName", "Ljava/lang/Error;", "Lkotlin/Error;", "nativeLibraryLoadError", "Ljava/lang/Error;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NativeLibraryLoader {
    public static final NativeLibraryLoader INSTANCE = new NativeLibraryLoader();
    private static final String TAG = "NativeLibraryLoader";
    private static final String libName = "BlinkID";
    private static Error nativeLibraryLoadError;

    static {
        try {
            System.loadLibrary(libName);
        } catch (Error e2) {
            Log.e(TAG, "Error loading native library libBlinkID.so!", e2);
            nativeLibraryLoadError = e2;
        }
    }

    private NativeLibraryLoader() {
    }

    public static void ensureNativeLibraryLoaded() {
        Error error = nativeLibraryLoadError;
        if (error != null) {
            throw error;
        }
    }
}
