package com.scandit.datacapture.core.common.graphic;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import java.nio.ByteBuffer;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class ImagePlane {
    final Channel channel;
    final ByteBuffer data;
    final int pixelStride;
    final int rowStride;
    final int subsamplingX;
    final int subsamplingY;

    public ImagePlane(Channel channel, int i2, int i3, int i4, int i5, ByteBuffer byteBuffer) {
        this.channel = channel;
        this.subsamplingX = i2;
        this.subsamplingY = i3;
        this.rowStride = i4;
        this.pixelStride = i5;
        this.data = byteBuffer;
    }

    public Channel getChannel() {
        return this.channel;
    }

    public ByteBuffer getData() {
        return this.data;
    }

    public int getPixelStride() {
        return this.pixelStride;
    }

    public int getRowStride() {
        return this.rowStride;
    }

    public int getSubsamplingX() {
        return this.subsamplingX;
    }

    public int getSubsamplingY() {
        return this.subsamplingY;
    }

    public String toString() {
        return "ImagePlane{channel=" + this.channel + ",subsamplingX=" + this.subsamplingX + ",subsamplingY=" + this.subsamplingY + ",rowStride=" + this.rowStride + ",pixelStride=" + this.pixelStride + ",data=" + this.data + VectorFormat.DEFAULT_SUFFIX;
    }
}
