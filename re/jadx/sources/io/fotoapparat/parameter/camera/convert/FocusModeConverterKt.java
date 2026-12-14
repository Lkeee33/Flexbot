package io.fotoapparat.parameter.camera.convert;

import io.fotoapparat.parameter.FocusMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FocusModeConverter.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FocusModeConverterKt {
    public static final String toCode(FocusMode receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        if (Intrinsics.areEqual(receiver$0, FocusMode.Edof.INSTANCE)) {
            return "edof";
        }
        if (Intrinsics.areEqual(receiver$0, FocusMode.Auto.INSTANCE)) {
            return "auto";
        }
        if (Intrinsics.areEqual(receiver$0, FocusMode.Macro.INSTANCE)) {
            return "macro";
        }
        if (Intrinsics.areEqual(receiver$0, FocusMode.Fixed.INSTANCE)) {
            return "fixed";
        }
        if (Intrinsics.areEqual(receiver$0, FocusMode.Infinity.INSTANCE)) {
            return "infinity";
        }
        if (Intrinsics.areEqual(receiver$0, FocusMode.ContinuousFocusVideo.INSTANCE)) {
            return "continuous-video";
        }
        if (Intrinsics.areEqual(receiver$0, FocusMode.ContinuousFocusPicture.INSTANCE)) {
            return "continuous-picture";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final FocusMode toFocusMode(String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        switch (receiver$0.hashCode()) {
            case -194628547:
                if (receiver$0.equals("continuous-video")) {
                    return FocusMode.ContinuousFocusVideo.INSTANCE;
                }
                return null;
            case 3005871:
                if (receiver$0.equals("auto")) {
                    return FocusMode.Auto.INSTANCE;
                }
                return null;
            case 3108534:
                if (receiver$0.equals("edof")) {
                    return FocusMode.Edof.INSTANCE;
                }
                return null;
            case 97445748:
                if (receiver$0.equals("fixed")) {
                    return FocusMode.Fixed.INSTANCE;
                }
                return null;
            case 103652300:
                if (receiver$0.equals("macro")) {
                    return FocusMode.Macro.INSTANCE;
                }
                return null;
            case 173173288:
                if (receiver$0.equals("infinity")) {
                    return FocusMode.Infinity.INSTANCE;
                }
                return null;
            case 910005312:
                if (receiver$0.equals("continuous-picture")) {
                    return FocusMode.ContinuousFocusPicture.INSTANCE;
                }
                return null;
            default:
                return null;
        }
    }
}
