package com.scandit.datacapture.core.internal.module.source;

import android.util.Range;
import com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class Q extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeCameraApi f6443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CameraProfile f6444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Range[] f6445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NativePreferredFrameRateRange f6446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(NativeCameraApi nativeCameraApi, CameraProfile cameraProfile, Range[] rangeArr, NativePreferredFrameRateRange nativePreferredFrameRateRange) {
        super(1);
        this.f6443a = nativeCameraApi;
        this.f6444b = cameraProfile;
        this.f6445c = rangeArr;
        this.f6446d = nativePreferredFrameRateRange;
    }

    public final Range a(float f2) {
        int i2;
        Range rangeA;
        NativeCameraApi nativeCameraApi = this.f6443a;
        Intrinsics.checkNotNullParameter(nativeCameraApi, "<this>");
        int[] iArr = P.f6441a;
        int i3 = iArr[nativeCameraApi.ordinal()];
        if (i3 == 1) {
            i2 = 1000;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = 1;
        }
        float f3 = f2 * i2;
        int i4 = iArr[nativeCameraApi.ordinal()];
        Range[] rangeArr = this.f6445c;
        CameraProfile cameraProfile = this.f6444b;
        if (i4 == 1) {
            rangeA = cameraProfile.a(rangeArr, f3);
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            rangeA = cameraProfile.b(rangeArr, f3);
        }
        if (rangeA != null) {
            return rangeA;
        }
        NativePreferredFrameRateRange nativePreferredFrameRateRange = this.f6446d;
        int i5 = nativePreferredFrameRateRange == null ? -1 : P.f6442b[nativePreferredFrameRateRange.ordinal()];
        if (i5 != 1) {
            return i5 != 2 ? O.b(rangeArr, f3) : O.b(rangeArr, f3);
        }
        return O.c(rangeArr, f3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Number) obj).floatValue());
    }
}
