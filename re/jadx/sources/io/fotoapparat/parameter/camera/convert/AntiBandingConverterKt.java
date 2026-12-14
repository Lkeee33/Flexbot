package io.fotoapparat.parameter.camera.convert;

import io.fotoapparat.parameter.AntiBandingMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AntiBandingConverter.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AntiBandingConverterKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final AntiBandingMode toAntiBandingMode(String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        switch (receiver$0.hashCode()) {
            case 109935:
                if (receiver$0.equals("off")) {
                    return AntiBandingMode.None.INSTANCE;
                }
                return null;
            case 1628397:
                if (receiver$0.equals("50hz")) {
                    return AntiBandingMode.HZ50.INSTANCE;
                }
                return null;
            case 1658188:
                if (receiver$0.equals("60hz")) {
                    return AntiBandingMode.HZ60.INSTANCE;
                }
                return null;
            case 3005871:
                if (receiver$0.equals("auto")) {
                    return AntiBandingMode.Auto.INSTANCE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final String toCode(AntiBandingMode receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        if (Intrinsics.areEqual(receiver$0, AntiBandingMode.Auto.INSTANCE)) {
            return "auto";
        }
        if (Intrinsics.areEqual(receiver$0, AntiBandingMode.HZ50.INSTANCE)) {
            return "50hz";
        }
        if (Intrinsics.areEqual(receiver$0, AntiBandingMode.HZ60.INSTANCE)) {
            return "60hz";
        }
        if (Intrinsics.areEqual(receiver$0, AntiBandingMode.None.INSTANCE)) {
            return "off";
        }
        throw new NoWhenBranchMatchedException();
    }
}
