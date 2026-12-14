package com.scandit.datacapture.core.internal.module.https.scandit.client;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.firebase.DataCollectionDefaultChange;
import com.scandit.datacapture.core.internal.module.https.NativeHttpsSessionConfiguration;
import com.scandit.datacapture.core.internal.module.https.scandit.AbstractC3105k;
import com.scandit.datacapture.core.internal.module.https.scandit.O;
import com.scandit.datacapture.core.internal.module.https.scandit.T;
import com.scandit.datacapture.core.time.TimeInterval;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes19.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeInterval f6359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f6360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f6361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Timer f6362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O f6363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f6364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f6365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f6366h;

    public e(NativeHttpsSessionConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        TimeInterval.Companion companion = TimeInterval.Companion;
        float timeoutInterval = config.getTimeoutInterval();
        companion.getClass();
        TimeInterval timeout = TimeInterval.Companion.seconds(timeoutInterval);
        ExecutorService taskExecutor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
        Intrinsics.checkNotNullExpressionValue(taskExecutor, "newFixedThreadPool(...)");
        a taskIdGenerator = new a();
        Timer timeoutTimer = new Timer();
        O sslSocketHandler = new O();
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(taskIdGenerator, "taskIdGenerator");
        Intrinsics.checkNotNullParameter(timeoutTimer, "timeoutTimer");
        Intrinsics.checkNotNullParameter(sslSocketHandler, "sslSocketHandler");
        this.f6359a = timeout;
        this.f6360b = taskExecutor;
        this.f6361c = taskIdGenerator;
        this.f6362d = timeoutTimer;
        this.f6363e = sslSocketHandler;
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.f6364f = setSynchronizedSet;
        Set setSynchronizedSet2 = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet2, "synchronizedSet(...)");
        this.f6365g = setSynchronizedSet2;
        this.f6366h = new c(this);
    }

    public static final void a(e this$0, AbstractC3105k task) {
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(task, "$task");
        Set<l> set = this$0.f6365g;
        c cVar = this$0.f6366h;
        for (l interceptor : set) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            cVar.a(new DataCollectionDefaultChange());
            com.scandit.datacapture.core.internal.module.https.scandit.interceptors.a aVar = (com.scandit.datacapture.core.internal.module.https.scandit.interceptors.a) interceptor;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(task, "task");
            ConnectivityManager connectivityManager = aVar.f6377a.f6327a;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            com.scandit.datacapture.core.internal.module.https.a aVar2 = (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) ? com.scandit.datacapture.core.internal.module.https.a.NONE : networkCapabilities.hasTransport(0) ? com.scandit.datacapture.core.internal.module.https.a.CELLULAR : com.scandit.datacapture.core.internal.module.https.a.UNRESTRICTED;
            Object result = aVar2 == com.scandit.datacapture.core.internal.module.https.a.NONE ? new j("No connection") : (aVar2 != com.scandit.datacapture.core.internal.module.https.a.CELLULAR || aVar.f6378b) ? i.f6369a : new j("Cellular not allowed");
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            Intrinsics.checkNotNullParameter(result, "result");
            cVar.a(new T());
            if (result instanceof j) {
                task.a(((j) result).f6370a);
                return;
            }
        }
        Timer timer = this$0.f6362d;
        long jM22788getInWholeMillisecondsimpl = Duration.m22788getInWholeMillisecondsimpl(this$0.f6359a.f7385a);
        d dVar = new d(task);
        timer.schedule(dVar, jM22788getInWholeMillisecondsimpl);
        task.start();
        dVar.cancel();
    }
}
