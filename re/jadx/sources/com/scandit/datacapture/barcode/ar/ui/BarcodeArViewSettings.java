package com.scandit.datacapture.barcode.ar.ui;

import com.google.android.play.core.appupdate.zzi;
import com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings;
import com.scandit.datacapture.core.source.CameraPosition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/barcode/ar/ui/BarcodeArViewSettings;", "", "<init>", "()V", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BarcodeArViewSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzi f3499a;

    public BarcodeArViewSettings() {
        NativeBarcodeArViewSettings impl = NativeBarcodeArViewSettings.create();
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f3499a = new zzi(impl);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(BarcodeArViewSettings.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.scandit.datacapture.barcode.ar.ui.BarcodeArViewSettings");
        BarcodeArViewSettings barcodeArViewSettings = (BarcodeArViewSettings) obj;
        return getSoundEnabled() == barcodeArViewSettings.getSoundEnabled() && getHapticEnabled() == barcodeArViewSettings.getHapticEnabled() && getDefaultCameraPosition() == barcodeArViewSettings.getDefaultCameraPosition();
    }

    public final CameraPosition getDefaultCameraPosition() {
        CameraPosition cameraPosition = ((NativeBarcodeArViewSettings) this.f3499a.zza).getCameraPosition();
        Intrinsics.checkNotNull(cameraPosition);
        return cameraPosition;
    }

    public final boolean getHapticEnabled() {
        return ((NativeBarcodeArViewSettings) this.f3499a.zza).getHapticEnabled();
    }

    public final boolean getSoundEnabled() {
        return ((NativeBarcodeArViewSettings) this.f3499a.zza).getSoundEnabled();
    }

    public final int hashCode() {
        return getDefaultCameraPosition().hashCode() + ((Boolean.hashCode(getHapticEnabled()) + (Boolean.hashCode(getSoundEnabled()) * 31)) * 31);
    }
}
