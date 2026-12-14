package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung;

import android.hardware.Camera;
import android.util.Range;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.samsung.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3093q extends com.scandit.datacapture.core.internal.module.device.profiles.camera.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3093q f6178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.scandit.datacapture.core.internal.module.device.profiles.camera.f f6180e;

    static {
        C3093q c3093q = new C3093q();
        f6178c = c3093q;
        f6179d = "sm-g350.*";
        f6180e = com.scandit.datacapture.core.internal.module.device.profiles.camera.f.a(c3093q.f5900a, false, 0.0f, false, false, 0, 123);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final Range a(Range[] frameRateRanges, float f2) {
        Intrinsics.checkNotNullParameter(frameRateRanges, "frameRateRanges");
        if (frameRateRanges.length == 0) {
            return null;
        }
        Range range = null;
        for (Range range2 : frameRateRanges) {
            Integer num = (Integer) range2.getUpper();
            if ((num != null ? Float.valueOf(num.intValue()) : null).floatValue() <= f2) {
                Object lower = range2.getLower();
                Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
                if (((Number) lower).intValue() < 16000) {
                    if (range != null) {
                        Object upper = range2.getUpper();
                        Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
                        int iIntValue = ((Number) upper).intValue();
                        Object upper2 = range.getUpper();
                        Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
                        if (iIntValue > ((Number) upper2).intValue()) {
                            range = range2;
                        } else if (Intrinsics.areEqual(range2.getUpper(), range.getUpper())) {
                            Object lower2 = range2.getLower();
                            Intrinsics.checkNotNullExpressionValue(lower2, "getLower(...)");
                            int iIntValue2 = ((Number) lower2).intValue();
                            Object lower3 = range.getLower();
                            Intrinsics.checkNotNullExpressionValue(lower3, "getLower(...)");
                            if (iIntValue2 > ((Number) lower3).intValue()) {
                                range = range2;
                            }
                        }
                    } else {
                        range = range2;
                    }
                }
            }
        }
        return range != null ? range : com.scandit.datacapture.core.internal.module.source.O.b(frameRateRanges, f2);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final com.scandit.datacapture.core.internal.module.device.profiles.camera.f a() {
        return f6180e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final void a(Camera.Parameters camParams) {
        Intrinsics.checkNotNullParameter(camParams, "camParams");
        com.scandit.datacapture.core.internal.module.device.profiles.camera.e.a(camParams, Math.max(f6180e.f5905d, -1.0f));
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6179d;
    }
}
