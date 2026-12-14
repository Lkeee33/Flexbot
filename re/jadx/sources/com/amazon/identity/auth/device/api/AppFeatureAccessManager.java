package com.amazon.identity.auth.device.api;

import com.amazon.fireos.sdk.annotations.FireOsSdk;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class AppFeatureAccessManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AppFeatureProvider.WeblabFeatureProvider f1133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AppFeatureProvider.PermissionFeatureProvider f1134b;

    private AppFeatureAccessManager() {
        throw new UnsupportedOperationException("Utility class should not be instantiated");
    }

    public static AppFeatureProvider.PermissionFeatureProvider getPermissionFeatureProvider() {
        return f1134b;
    }

    public static AppFeatureProvider.WeblabFeatureProvider getWeblabFeatureProvider() {
        return f1133a;
    }

    @FireOsSdk
    public static synchronized void init(AppFeatureProvider... appFeatureProviderArr) {
        try {
            for (AppFeatureProvider appFeatureProvider : appFeatureProviderArr) {
                if (appFeatureProvider instanceof AppFeatureProvider.WeblabFeatureProvider) {
                    f1133a = (AppFeatureProvider.WeblabFeatureProvider) appFeatureProvider;
                } else if (appFeatureProvider instanceof AppFeatureProvider.PermissionFeatureProvider) {
                    f1134b = (AppFeatureProvider.PermissionFeatureProvider) appFeatureProvider;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
