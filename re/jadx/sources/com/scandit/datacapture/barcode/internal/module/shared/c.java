package com.scandit.datacapture.barcode.internal.module.shared;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FunctionReferenceImpl f5135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FunctionReferenceImpl f5136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f5137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FunctionReferenceImpl f5138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FunctionReferenceImpl f5139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f5140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f5141g;

    /* JADX WARN: Multi-variable type inference failed */
    public c(Function0 startScanning, Function0 stopScanning, Function0 onFreezeScanning, Function0 release, Function0 resetScanning, b initialScanState) {
        a initialLifecycleState = a.Initialized;
        Intrinsics.checkNotNullParameter(startScanning, "startScanning");
        Intrinsics.checkNotNullParameter(stopScanning, "stopScanning");
        Intrinsics.checkNotNullParameter(onFreezeScanning, "onFreezeScanning");
        Intrinsics.checkNotNullParameter(release, "release");
        Intrinsics.checkNotNullParameter(resetScanning, "resetScanning");
        Intrinsics.checkNotNullParameter(initialScanState, "initialScanState");
        Intrinsics.checkNotNullParameter(initialLifecycleState, "initialLifecycleState");
        this.f5135a = (FunctionReferenceImpl) startScanning;
        this.f5136b = (FunctionReferenceImpl) stopScanning;
        this.f5137c = onFreezeScanning;
        this.f5138d = (FunctionReferenceImpl) release;
        this.f5139e = (FunctionReferenceImpl) resetScanning;
        this.f5140f = initialLifecycleState;
        this.f5141g = initialScanState;
    }

    public final synchronized a b() {
        return this.f5140f;
    }

    public final synchronized b c() {
        return this.f5141g;
    }
}
