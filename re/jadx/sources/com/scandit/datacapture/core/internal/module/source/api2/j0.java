package com.scandit.datacapture.core.internal.module.source.api2;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import com.scandit.datacapture.core.internal.sdk.source.api2.CameraApi2InfoProvider;
import com.scandit.datacapture.core.logger.CameraInfoProviderEvent;
import com.scandit.datacapture.core.logger.SdcLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class j0 implements CameraApi2InfoProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraManager f6540a;

    public j0(CameraManager cameraManager) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        this.f6540a = cameraManager;
    }

    public final List cameraInfos() {
        CameraAccessException e2;
        String[] cameraIdList;
        CameraManager cameraManager = this.f6540a;
        try {
            cameraIdList = cameraManager.getCameraIdList();
            try {
                if (cameraIdList.length == 0) {
                    CameraInfoProviderEvent cameraInfoProviderEvent = new CameraInfoProviderEvent("No exception thrown, 0 cameras available");
                    SdcLogger.INSTANCE.getClass();
                    SdcLogger.Companion.get().onEvent$scandit_capture_core(cameraInfoProviderEvent);
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList(cameraIdList.length);
                for (String str : cameraIdList) {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "getCameraCharacteristics(...)");
                    arrayList.add(new i0(cameraCharacteristics, str));
                }
                return arrayList;
            } catch (CameraAccessException e3) {
                e2 = e3;
                String[] strArr = cameraIdList;
                Intrinsics.checkNotNullParameter(e2, "e");
                e2.printStackTrace();
                String strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(e2);
                if (strArr != null) {
                    ArraysKt___ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                }
                CameraInfoProviderEvent cameraInfoProviderEvent2 = new CameraInfoProviderEvent(strStackTraceToString);
                SdcLogger.INSTANCE.getClass();
                SdcLogger.Companion.get().onEvent$scandit_capture_core(cameraInfoProviderEvent2);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (CameraAccessException e4) {
            e2 = e4;
            cameraIdList = null;
        }
    }
}
