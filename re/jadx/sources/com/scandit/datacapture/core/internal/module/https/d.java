package com.scandit.datacapture.core.internal.module.https;

import android.content.Context;
import android.net.ConnectivityManager;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f6327a;

    public d() {
        AppAndroidEnvironment.INSTANCE.getClass();
        Context applicationContext = AppAndroidEnvironment.getApplicationContext();
        Intrinsics.checkNotNullParameter(applicationContext, "<this>");
        Object systemService = applicationContext.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        this.f6327a = connectivityManager;
    }

    public final String toString() {
        return "RealConnectivity@" + hashCode();
    }
}
