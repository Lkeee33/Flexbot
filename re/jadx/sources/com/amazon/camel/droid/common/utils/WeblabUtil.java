package com.amazon.camel.droid.common.utils;

import com.amazon.accesspointdx.common.interfaces.WeblabProvider;

/* JADX INFO: loaded from: classes23.dex */
public final class WeblabUtil {
    private static final Object LOCK = new Object();
    private static WeblabUtil instance;
    private WeblabProvider weblabProvider;

    private WeblabUtil(WeblabProvider weblabProvider) {
        if (weblabProvider == null) {
            throw new NullPointerException("inputWeblabProvider is marked non-null but is null");
        }
        this.weblabProvider = weblabProvider;
    }

    public static WeblabUtil getInstance() {
        return instance;
    }

    public static void init(WeblabProvider weblabProvider) {
        if (weblabProvider == null) {
            throw new NullPointerException("weblabProvider is marked non-null but is null");
        }
        if (instance == null) {
            synchronized (LOCK) {
                try {
                    if (instance == null) {
                        instance = new WeblabUtil(weblabProvider);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public WeblabProvider.Treatment getTreatmentOrDefault(String str) {
        if (str == null) {
            throw new NullPointerException("weblabName is marked non-null but is null");
        }
        try {
            return this.weblabProvider.getTreatment(str) != null ? this.weblabProvider.getTreatment(str) : WeblabProvider.Treatment.C;
        } catch (Exception unused) {
            return WeblabProvider.Treatment.C;
        }
    }
}
