package com.facebook.soloader;

import android.annotation.SuppressLint;
import com.facebook.soloader.observer.ObserverHolder;

/* JADX INFO: loaded from: classes5.dex */
public class InstrumentedSoFileLoader implements SoFileLoader {
    private final SoFileLoader mDelegate;

    public InstrumentedSoFileLoader(SoFileLoader soFileLoader) {
        this.mDelegate = soFileLoader;
    }

    @Override // com.facebook.soloader.SoFileLoader
    @SuppressLint({"CatchGeneralException", "EmptyCatchBlock"})
    public void load(String str, int i2) {
        ObserverHolder.onSoFileLoaderLoadStart(this.mDelegate, "load", i2);
        try {
            this.mDelegate.load(str, i2);
            ObserverHolder.onSoFileLoaderLoadEnd(null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ObserverHolder.onSoFileLoaderLoadEnd(th);
                throw th2;
            }
        }
    }

    @Override // com.facebook.soloader.SoFileLoader
    @SuppressLint({"CatchGeneralException", "EmptyCatchBlock"})
    public void loadBytes(String str, ElfByteChannel elfByteChannel, int i2) {
        ObserverHolder.onSoFileLoaderLoadStart(this.mDelegate, "loadBytes", i2);
        try {
            this.mDelegate.loadBytes(str, elfByteChannel, i2);
            ObserverHolder.onSoFileLoaderLoadEnd(null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ObserverHolder.onSoFileLoaderLoadEnd(th);
                throw th2;
            }
        }
    }
}
