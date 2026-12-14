package com.amazon.camel.droid.common.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes23.dex */
public final class ContextProvider {
    private static final Object LOCK = new Object();
    private static ContextProvider instance;
    private Context applicationContext;

    private ContextProvider(Context context) {
        if (context == null) {
            throw new NullPointerException("inputContext is marked non-null but is null");
        }
        this.applicationContext = context;
    }

    public static ContextProvider getInstance() {
        return instance;
    }

    public static void init(Context context) {
        if (context == null) {
            throw new NullPointerException("inputContext is marked non-null but is null");
        }
        if (instance == null) {
            synchronized (LOCK) {
                try {
                    if (instance == null) {
                        instance = new ContextProvider(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public Context getApplicationContext() {
        return this.applicationContext;
    }
}
