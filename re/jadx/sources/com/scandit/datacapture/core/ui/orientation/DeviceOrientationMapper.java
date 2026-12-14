package com.scandit.datacapture.core.ui.orientation;

import android.content.Context;
import android.view.WindowManager;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import com.scandit.datacapture.core.internal.sdk.extensions.ContextExtensionsKt;
import com.scandit.datacapture.core.internal.sdk.ui.orientation.InternalDeviceOrientationMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/core/ui/orientation/DeviceOrientationMapper;", "", "<init>", "()V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class DeviceOrientationMapper {
    public static DeviceOrientation mapRotationToOrientation(int i2) {
        InternalDeviceOrientationMapper internalDeviceOrientationMapper = InternalDeviceOrientationMapper.INSTANCE;
        AppAndroidEnvironment.INSTANCE.getClass();
        Context applicationContext = AppAndroidEnvironment.getApplicationContext();
        Object systemService = applicationContext.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
        int orientation = ContextExtensionsKt.getOrientation(applicationContext);
        internalDeviceOrientationMapper.getClass();
        char c2 = ((orientation == 2 && rotation == 2) || (orientation == 1 && rotation == 3) || ((orientation == 2 && rotation == 0) || (orientation == 1 && rotation == 1))) ? (char) 2 : (char) 1;
        if ((c2 == 1 && i2 == 0) || (c2 == 2 && i2 == 3)) {
            return DeviceOrientation.PORTRAIT;
        }
        if ((c2 == 2 && i2 == 0) || (c2 == 1 && i2 == 1)) {
            return DeviceOrientation.LANDSCAPE_RIGHT;
        }
        if ((c2 == 1 && i2 == 2) || (c2 == 2 && i2 == 1)) {
            return DeviceOrientation.PORTRAIT_UPSIDE_DOWN;
        }
        return ((c2 == 2 && i2 == 2) || (c2 == 1 && i2 == 3)) ? DeviceOrientation.LANDSCAPE_LEFT : DeviceOrientation.PORTRAIT;
    }
}
