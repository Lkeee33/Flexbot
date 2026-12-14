package com.scandit.datacapture.barcode.batch.data;

import com.scandit.datacapture.barcode.batch.internal.module.data.NativeTrackedBarcode;
import com.scandit.datacapture.barcode.data.Barcode;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class TrackedBarcode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TrackedBarcodeProxyAdapter f3733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f3734b;

    public TrackedBarcode(NativeTrackedBarcode impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f3733a = new TrackedBarcodeProxyAdapter(impl);
        this.f3734b = LazyKt.lazy(new a(impl));
    }

    public final Barcode getBarcode() {
        return (Barcode) this.f3734b.getValue();
    }

    public final int getGlobalId$scandit_barcode_capture() {
        Integer globalId = getBarcode().a().getGlobalId();
        if (globalId == null) {
            return -1;
        }
        return globalId.intValue();
    }

    public final int getIdentifier() {
        return this.f3733a.f3735a.getIdentifier();
    }

    public final Quadrilateral getLocation() {
        Quadrilateral location = this.f3733a.f3735a.getLocation();
        Intrinsics.checkNotNull(location);
        return location;
    }

    public final Quadrilateral getLocationIgnoringLicense$scandit_barcode_capture() {
        Quadrilateral locationIgnoringLicense = this.f3733a.f3735a.getLocationIgnoringLicense();
        Intrinsics.checkNotNullExpressionValue(locationIgnoringLicense, "getLocationIgnoringLicense(...)");
        return locationIgnoringLicense;
    }
}
