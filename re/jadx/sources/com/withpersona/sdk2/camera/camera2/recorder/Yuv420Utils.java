package com.withpersona.sdk2.camera.camera2.recorder;

import android.media.Image;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Yuv420Utils.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/camera/camera2/recorder/Yuv420Utils;", "", "<init>", "()V", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Yuv420Utils {
    public static final Yuv420Utils INSTANCE = new Yuv420Utils();

    private Yuv420Utils() {
    }

    public static void copyPlane(Image.Plane plane, Image.Plane plane2, int i2, int i3) {
        if (plane.getPixelStride() == 1 && plane2.getPixelStride() == 1) {
            copyRows(plane, plane2, i2, i3);
            return;
        }
        if (plane.getPixelStride() == 2 && plane2.getPixelStride() == 2) {
            copyRows(plane, plane2, (i2 * 2) - 1, i3);
            return;
        }
        ByteBuffer byteBufferDuplicate = plane.getBuffer().duplicate();
        ByteBuffer byteBufferDuplicate2 = plane2.getBuffer().duplicate();
        int iPosition = byteBufferDuplicate.position();
        int iPosition2 = byteBufferDuplicate2.position();
        for (int i4 = 0; i4 < i3; i4++) {
            int rowStride = (plane.getRowStride() * i4) + iPosition;
            int rowStride2 = (plane2.getRowStride() * i4) + iPosition2;
            for (int i5 = 0; i5 < i2; i5++) {
                byteBufferDuplicate2.put(rowStride2, byteBufferDuplicate.get(rowStride));
                rowStride += plane.getPixelStride();
                rowStride2 += plane2.getPixelStride();
            }
        }
    }

    public static void copyRows(Image.Plane plane, Image.Plane plane2, int i2, int i3) {
        ByteBuffer byteBufferDuplicate = plane.getBuffer().duplicate();
        ByteBuffer byteBufferDuplicate2 = plane2.getBuffer().duplicate();
        int iPosition = byteBufferDuplicate.position();
        int iPosition2 = byteBufferDuplicate2.position();
        if (plane.getRowStride() == i2 && plane2.getRowStride() == i2) {
            byteBufferDuplicate.limit((i2 * i3) + iPosition);
            byteBufferDuplicate2.put(byteBufferDuplicate);
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int rowStride = (plane.getRowStride() * i4) + iPosition;
            byteBufferDuplicate.limit(rowStride + i2);
            byteBufferDuplicate.position(rowStride);
            byteBufferDuplicate2.position((plane2.getRowStride() * i4) + iPosition2);
            byteBufferDuplicate2.put(byteBufferDuplicate);
        }
    }

    public static void copyYuv420Image(Image source, Image destination) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        int width = source.getWidth() / 2;
        int height = source.getHeight() / 2;
        Image.Plane plane = source.getPlanes()[0];
        Intrinsics.checkNotNullExpressionValue(plane, "get(...)");
        Image.Plane plane2 = destination.getPlanes()[0];
        Intrinsics.checkNotNullExpressionValue(plane2, "get(...)");
        copyPlane(plane, plane2, source.getWidth(), source.getHeight());
        Image.Plane plane3 = source.getPlanes()[1];
        Intrinsics.checkNotNullExpressionValue(plane3, "get(...)");
        Image.Plane plane4 = destination.getPlanes()[1];
        Intrinsics.checkNotNullExpressionValue(plane4, "get(...)");
        copyPlane(plane3, plane4, width, height);
        Image.Plane plane5 = source.getPlanes()[2];
        Intrinsics.checkNotNullExpressionValue(plane5, "get(...)");
        Image.Plane plane6 = destination.getPlanes()[2];
        Intrinsics.checkNotNullExpressionValue(plane6, "get(...)");
        copyPlane(plane5, plane6, width, height);
    }
}
