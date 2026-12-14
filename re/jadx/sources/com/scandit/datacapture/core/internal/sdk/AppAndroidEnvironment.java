package com.scandit.datacapture.core.internal.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import com.scandit.datacapture.core.internal.sdk.lifecycle.AppLifecycleListener;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/AppAndroidEnvironment;", "", "Landroid/content/Context;", "applicationContext", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "setApplicationContext", "(Landroid/content/Context;)V", "Lcom/scandit/datacapture/core/internal/sdk/lifecycle/AppLifecycleListener;", "a", "Lkotlin/Lazy;", "getAppLifecycleListener", "()Lcom/scandit/datacapture/core/internal/sdk/lifecycle/AppLifecycleListener;", "appLifecycleListener", "", "", "b", "getSupportedAbis", "()[Ljava/lang/String;", "supportedAbis", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"StaticFieldLeak"})
public final class AppAndroidEnvironment {
    public static Context applicationContext;
    public static final AppAndroidEnvironment INSTANCE = new AppAndroidEnvironment();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private static final Lazy appLifecycleListener = LazyKt.lazy(a.f6954a);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Lazy supportedAbis = LazyKt.lazy(b.f6958a);

    private AppAndroidEnvironment() {
    }

    public static AppLifecycleListener getAppLifecycleListener() {
        return (AppLifecycleListener) appLifecycleListener.getValue();
    }

    public static Context getApplicationContext() {
        Context context = applicationContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
        return null;
    }

    public static String[] getSupportedAbis() {
        Object value = supportedAbis.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String[]) value;
    }
}
