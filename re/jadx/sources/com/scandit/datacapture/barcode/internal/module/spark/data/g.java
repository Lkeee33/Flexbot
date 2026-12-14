package com.scandit.datacapture.barcode.internal.module.spark.data;

import android.content.SharedPreferences;
import com.scandit.datacapture.barcode.internal.module.spark.internal.c;
import com.scandit.datacapture.barcode.spark.serialization.SparkScanScanningModeSerializer;
import com.scandit.datacapture.core.source.CameraPositionSerializer;
import com.scandit.datacapture.core.source.TorchStateSerializer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.spark.internal.g f5178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.spark.internal.g f5179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.spark.internal.g f5180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.spark.internal.g f5181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.spark.internal.g f5182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.spark.internal.g f5183h;

    public g(SparkScanStateManager stateManager) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.f5177b = new c();
        this.f5178c = new com.scandit.datacapture.barcode.internal.module.spark.internal.g("torch_state", TorchStateSerializer.toJson(stateManager.x()));
        SharedPreferences sharedPreferences = stateManager.f5159d;
        stateManager.f5156a.getClass();
        this.f5179d = new com.scandit.datacapture.barcode.internal.module.spark.internal.g("sound_enabled", String.valueOf(sharedPreferences.getBoolean("spark-scan-feedback-sound-enabled", true)));
        this.f5180e = new com.scandit.datacapture.barcode.internal.module.spark.internal.g("haptic_enabled", String.valueOf(sharedPreferences.getBoolean("spark-scan-feedback-haptic-enabled", true)));
        this.f5181f = new com.scandit.datacapture.barcode.internal.module.spark.internal.g("session_stop_reason", null);
        this.f5182g = new com.scandit.datacapture.barcode.internal.module.spark.internal.g("scanning_mode", SparkScanScanningModeSerializer.toJson(stateManager.s(), true));
        this.f5183h = new com.scandit.datacapture.barcode.internal.module.spark.internal.g("camera_position", CameraPositionSerializer.toJson(stateManager.a()));
    }
}
