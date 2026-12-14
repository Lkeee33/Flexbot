package com.scandit.datacapture.barcode.internal.module.count.ui.mode;

import com.scandit.datacapture.barcode.count.capture.map.BarcodeCountMappingFlowSettings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class b implements BarcodeCountInternalMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BarcodeCountMappingFlowSettings f4629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow.a f4630b;

    public b(BarcodeCountMappingFlowSettings mappingFlowSettings, com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow.a screen) {
        Intrinsics.checkNotNullParameter(mappingFlowSettings, "mappingFlowSettings");
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.f4629a = mappingFlowSettings;
        this.f4630b = screen;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f4629a, bVar.f4629a) && this.f4630b == bVar.f4630b;
    }

    public final int hashCode() {
        return this.f4630b.hashCode() + (this.f4629a.hashCode() * 31);
    }

    public final String toString() {
        return "MappingFlow(mappingFlowSettings=" + this.f4629a + ", screen=" + this.f4630b + ')';
    }
}
