package com.scandit.datacapture.core.internal.sdk.source.api2;

import android.hardware.camera2.CameraManager;
import com.scandit.datacapture.core.internal.module.source.api2.j0;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import com.withpersona.sdk2.camera.camera2.Camera2UtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/source/api2/CameraApi2;", "", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class CameraApi2 {
    public static final CameraApi2 INSTANCE = new CameraApi2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CameraManager f7069a;

    static {
        AppAndroidEnvironment.INSTANCE.getClass();
        Object systemService = AppAndroidEnvironment.getApplicationContext().getSystemService(Camera2UtilsKt.LOG_CATEGORY_CAMERA);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        f7069a = (CameraManager) systemService;
    }

    private CameraApi2() {
    }

    public static CameraApi2InfoProvider infoProvider$default(CameraApi2 cameraApi2, CameraManager cameraManager, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cameraManager = f7069a;
        }
        cameraApi2.getClass();
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        return new j0(cameraManager);
    }
}
