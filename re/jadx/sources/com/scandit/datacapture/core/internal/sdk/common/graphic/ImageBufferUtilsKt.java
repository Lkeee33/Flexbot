package com.scandit.datacapture.core.internal.sdk.common.graphic;

import com.scandit.datacapture.core.common.graphic.Channel;
import com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ImageBufferUtilsKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Channel.values().length];
            try {
                iArr[Channel.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Channel.R.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Channel.G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Channel.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Channel.Y.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Channel.U.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Channel.V.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Channel.D.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ImageBufferFormat getFormat(NativeImageBuffer nativeImageBuffer) {
        Intrinsics.checkNotNullParameter(nativeImageBuffer, "<this>");
        Channel channel = nativeImageBuffer.getPlanes().get(0).getChannel();
        switch (channel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[channel.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return ImageBufferFormat.ARGB;
            case 5:
            case 6:
            case 7:
            case 8:
                return ImageBufferFormat.YUV;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ void getFormat$annotations(NativeImageBuffer nativeImageBuffer) {
    }
}
