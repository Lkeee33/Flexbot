package io.fotoapparat.parameter.camera.convert;

import io.fotoapparat.parameter.Flash;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlashConverter.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FlashConverterKt {
    public static final String toCode(Flash receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        if (Intrinsics.areEqual(receiver$0, Flash.On.INSTANCE)) {
            return "on";
        }
        if (Intrinsics.areEqual(receiver$0, Flash.Off.INSTANCE)) {
            return "off";
        }
        if (Intrinsics.areEqual(receiver$0, Flash.Auto.INSTANCE)) {
            return "auto";
        }
        if (Intrinsics.areEqual(receiver$0, Flash.Torch.INSTANCE)) {
            return "torch";
        }
        if (Intrinsics.areEqual(receiver$0, Flash.AutoRedEye.INSTANCE)) {
            return "red-eye";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Flash toFlash(String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        switch (receiver$0.hashCode()) {
            case 3551:
                if (receiver$0.equals("on")) {
                    return Flash.On.INSTANCE;
                }
                return null;
            case 109935:
                if (receiver$0.equals("off")) {
                    return Flash.Off.INSTANCE;
                }
                return null;
            case 3005871:
                if (receiver$0.equals("auto")) {
                    return Flash.Auto.INSTANCE;
                }
                return null;
            case 110547964:
                if (receiver$0.equals("torch")) {
                    return Flash.Torch.INSTANCE;
                }
                return null;
            case 1081542389:
                if (receiver$0.equals("red-eye")) {
                    return Flash.AutoRedEye.INSTANCE;
                }
                return null;
            default:
                return null;
        }
    }
}
