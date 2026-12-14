package com.scandit.datacapture.barcode.find.ui;

import a.J$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/barcode/find/ui/BarcodeFindViewSettings;", "", "Companion", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeFindViewSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3994f;

    public BarcodeFindViewSettings() {
        this(0);
    }

    public BarcodeFindViewSettings(int i2) {
        this.f3989a = -13712946;
        this.f3990b = -1;
        this.f3991c = -449920562;
        this.f3992d = -443031322;
        this.f3993e = true;
        this.f3994f = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(BarcodeFindViewSettings.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.scandit.datacapture.barcode.find.ui.BarcodeFindViewSettings");
        BarcodeFindViewSettings barcodeFindViewSettings = (BarcodeFindViewSettings) obj;
        return this.f3989a == barcodeFindViewSettings.f3989a && this.f3990b == barcodeFindViewSettings.f3990b && this.f3991c == barcodeFindViewSettings.f3991c && this.f3992d == barcodeFindViewSettings.f3992d && this.f3993e == barcodeFindViewSettings.f3993e && this.f3994f == barcodeFindViewSettings.f3994f && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(((((((this.f3989a * 31) + this.f3990b) * 31) + this.f3991c) * 31) + this.f3992d) * 31, 31, this.f3993e), 31, this.f3994f), 961, false);
    }
}
