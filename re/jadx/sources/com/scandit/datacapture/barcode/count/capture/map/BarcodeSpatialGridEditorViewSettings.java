package com.scandit.datacapture.barcode.count.capture.map;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeSpatialGridEditorViewSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/barcode/count/capture/map/BarcodeSpatialGridEditorViewSettings;", "", "<init>", "()V", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeSpatialGridEditorViewSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeSpatialGridEditorViewSettingsProxyAdapter f3876a;

    public BarcodeSpatialGridEditorViewSettings() {
        NativeBarcodeSpatialGridEditorViewSettings nativeBarcodeSpatialGridEditorViewSettingsCreate = NativeBarcodeSpatialGridEditorViewSettings.create();
        Intrinsics.checkNotNullExpressionValue(nativeBarcodeSpatialGridEditorViewSettingsCreate, "create(...)");
        this.f3876a = new BarcodeSpatialGridEditorViewSettingsProxyAdapter(nativeBarcodeSpatialGridEditorViewSettingsCreate);
    }
}
