package com.withpersona.sdk2.inquiry.governmentid.cameraScreen;

import com.withpersona.sdk2.camera.ParsedIdSideOrNone;
import com.withpersona.sdk2.inquiry.governmentid.IdConfig;

/* JADX INFO: compiled from: CameraScreenRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CameraScreenRunnerKt {

    /* JADX INFO: compiled from: CameraScreenRunner.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IdConfig.Side.values().length];
            try {
                iArr[IdConfig.Side.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdConfig.Side.FrontOrBack.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParsedIdSideOrNone.Side toParsedIdSideOrNone(IdConfig.Side side) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
        if (i2 != 1 && i2 != 2) {
            return ParsedIdSideOrNone.Side.Back;
        }
        return ParsedIdSideOrNone.Side.Front;
    }
}
