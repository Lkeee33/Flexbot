package com.amazon.rabbit.android.metrics;

import android.content.Context;
import com.amazon.rabbit.BuildConfig;
import com.amazon.rabbit.android.RabbitANRHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextExtension.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"getPackageNameForMetrics", "", "Landroid/content/Context;", "getGooglePlayPackageName", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContextExtension {
    public static final String getGooglePlayPackageName(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String packageName = context.getPackageName();
        if (Intrinsics.areEqual(packageName, RabbitANRHandler.PACKAGE_PREFIX)) {
            return BuildConfig.APPLICATION_ID;
        }
        if (Intrinsics.areEqual(packageName, "com.amazon.rabbit.gamma")) {
            return "com.amazon.flex.rabbit.gamma";
        }
        String packageName2 = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        return packageName2;
    }

    public static final String getPackageNameForMetrics(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String packageName = context.getPackageName();
        if (Intrinsics.areEqual(packageName, BuildConfig.APPLICATION_ID)) {
            return RabbitANRHandler.PACKAGE_PREFIX;
        }
        if (Intrinsics.areEqual(packageName, "com.amazon.flex.rabbit.gamma")) {
            return "com.amazon.rabbit.gamma";
        }
        String packageName2 = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        return packageName2;
    }
}
