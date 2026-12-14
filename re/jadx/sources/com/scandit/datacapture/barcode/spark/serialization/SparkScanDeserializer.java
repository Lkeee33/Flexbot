package com.scandit.datacapture.barcode.spark.serialization;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/barcode/spark/serialization/SparkScanDeserializer;", "", "<init>", "()V", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class SparkScanDeserializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.spark.serialization.a f5744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5746c;

    public SparkScanDeserializer() {
        com.scandit.datacapture.barcode.internal.module.spark.serialization.a settingsDeserializer = new com.scandit.datacapture.barcode.internal.module.spark.serialization.a();
        a settingsFactory = a.f5747a;
        b modeFactory = b.f5748a;
        Intrinsics.checkNotNullParameter(settingsDeserializer, "settingsDeserializer");
        Intrinsics.checkNotNullParameter(settingsFactory, "settingsFactory");
        Intrinsics.checkNotNullParameter(modeFactory, "modeFactory");
        this.f5744a = settingsDeserializer;
        this.f5745b = settingsFactory;
        this.f5746c = modeFactory;
    }
}
