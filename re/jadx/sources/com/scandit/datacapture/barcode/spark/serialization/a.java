package com.scandit.datacapture.barcode.spark.serialization;

import com.scandit.datacapture.barcode.spark.capture.SparkScanSettings;
import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanSettings;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5747a = new a();

    public a() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Set capturePresets = (Set) obj;
        if (capturePresets == null) {
            return new SparkScanSettings();
        }
        Intrinsics.checkNotNullParameter(capturePresets, "capturePresets");
        NativeSparkScanSettings nativeSparkScanSettingsCreateWithPresets = NativeSparkScanSettings.createWithPresets(CollectionsKt___CollectionsKt.toHashSet(capturePresets));
        Intrinsics.checkNotNullExpressionValue(nativeSparkScanSettingsCreateWithPresets, "createWithPresets(...)");
        return new SparkScanSettings(nativeSparkScanSettingsCreateWithPresets);
    }
}
