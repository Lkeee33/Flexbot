package com.scandit.datacapture.core.internal.module.device.profiles.camera.vendors.nokia;

import android.util.Range;
import com.scandit.datacapture.core.internal.module.device.profiles.camera.e;
import com.scandit.datacapture.core.internal.module.device.profiles.camera.f;
import com.scandit.datacapture.core.internal.module.source.O;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f6043e;

    static {
        b bVar = new b();
        f6041c = bVar;
        f6042d = "nokia 7\\.2";
        f6043e = f.a(bVar.f5900a, false, 0.0f, false, false, 0, 125);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final Range a(Range[] frameRateRanges, float f2) {
        Intrinsics.checkNotNullParameter(frameRateRanges, "frameRateRanges");
        return O.c(frameRateRanges, f2);
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.e, com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final f a() {
        return f6043e;
    }

    @Override // com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile
    public final String f() {
        return f6042d;
    }
}
