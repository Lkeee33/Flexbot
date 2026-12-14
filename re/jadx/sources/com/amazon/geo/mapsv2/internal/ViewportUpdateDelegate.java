package com.amazon.geo.mapsv2.internal;

import com.amazon.maps.visual.internal.IViewportUpdateDelegate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.camera.CameraUpdate;

/* JADX INFO: compiled from: ViewportUpdateDelegate.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geo/mapsv2/internal/ViewportUpdateDelegate;", "Lcom/amazon/maps/visual/internal/IViewportUpdateDelegate;", "internalUpdate", "Lorg/maplibre/android/camera/CameraUpdate;", "<init>", "(Lorg/maplibre/android/camera/CameraUpdate;)V", "getInternalUpdate", "()Lorg/maplibre/android/camera/CameraUpdate;", "id", "", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewportUpdateDelegate implements IViewportUpdateDelegate {
    private final String id;
    private final CameraUpdate internalUpdate;

    public ViewportUpdateDelegate(CameraUpdate internalUpdate) {
        Intrinsics.checkNotNullParameter(internalUpdate, "internalUpdate");
        this.internalUpdate = internalUpdate;
        this.id = AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)");
    }

    public static /* synthetic */ ViewportUpdateDelegate copy$default(ViewportUpdateDelegate viewportUpdateDelegate, CameraUpdate cameraUpdate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cameraUpdate = viewportUpdateDelegate.internalUpdate;
        }
        return viewportUpdateDelegate.copy(cameraUpdate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CameraUpdate getInternalUpdate() {
        return this.internalUpdate;
    }

    public final ViewportUpdateDelegate copy(CameraUpdate internalUpdate) {
        Intrinsics.checkNotNullParameter(internalUpdate, "internalUpdate");
        return new ViewportUpdateDelegate(internalUpdate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ViewportUpdateDelegate) && Intrinsics.areEqual(this.internalUpdate, ((ViewportUpdateDelegate) other).internalUpdate);
    }

    @Override // com.amazon.maps.visual.internal.IViewportUpdateDelegate
    public String getId() {
        return this.id;
    }

    public final CameraUpdate getInternalUpdate() {
        return this.internalUpdate;
    }

    public int hashCode() {
        return this.internalUpdate.hashCode();
    }

    public String toString() {
        return "ViewportUpdateDelegate(internalUpdate=" + this.internalUpdate + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
