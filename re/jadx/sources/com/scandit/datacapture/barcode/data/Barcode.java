package com.scandit.datacapture.barcode.data;

import a.C0738d;
import com.scandit.datacapture.barcode.internal.module.data.NativeBarcodeRecord;
import com.scandit.datacapture.barcode.internal.sdk.data.NativeBarcode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class Barcode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0738d f3975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f3976b;

    public Barcode(NativeBarcode impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f3975a = new C0738d(impl);
        this.f3976b = LazyKt.lazy(new a(this, 0));
    }

    public final NativeBarcodeRecord a() {
        Object value = this.f3976b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NativeBarcodeRecord) value;
    }

    public final String getData() {
        return a().getUtf8String();
    }

    public final byte[] getRawData() {
        byte[] data = a().getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        return data;
    }

    public final Symbology getSymbology() {
        Symbology symbology = a().getSymbology();
        Intrinsics.checkNotNullExpressionValue(symbology, "getSymbology(...)");
        return symbology;
    }
}
