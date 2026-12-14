package com.scandit.datacapture.core.common.graphic;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer;
import com.scandit.datacapture.core.internal.sdk.common.graphic.ImageBufferFormat;
import com.scandit.datacapture.core.internal.sdk.common.graphic.ImageBufferUtilsKt;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ImageBuffer {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageBufferProxyAdapter f5877a;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageBufferFormat.values().length];
            try {
                iArr[ImageBufferFormat.ARGB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageBufferFormat.YUV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ImageBuffer(NativeImageBuffer impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f5877a = new ImageBufferProxyAdapter(impl);
    }

    public final int getHeight() {
        return this.f5877a.f5878a.getHeight();
    }

    public final int getWidth() {
        return this.f5877a.f5878a.getWidth();
    }

    public final Bitmap toBitmap() {
        ImageBufferProxyAdapter imageBufferProxyAdapter = this.f5877a;
        int i2 = WhenMappings.$EnumSwitchMapping$0[ImageBufferUtilsKt.getFormat(imageBufferProxyAdapter.f5878a).ordinal()];
        if (i2 == 1) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(imageBufferProxyAdapter.f5878a.toBitmap()));
            return bitmapCreateBitmap;
        }
        if (i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        YuvImage yuvImage = new YuvImage(imageBufferProxyAdapter.f5878a.toBitmap(), 17, getWidth(), getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, getWidth(), getHeight()), 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "decodeByteArray(...)");
        return bitmapDecodeByteArray;
    }
}
