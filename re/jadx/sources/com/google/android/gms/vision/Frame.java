package com.google.android.gms.vision;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class Frame {
    public static final int ROTATION_0 = 0;
    public static final int ROTATION_180 = 2;
    public static final int ROTATION_270 = 3;
    public static final int ROTATION_90 = 1;
    public final Metadata zzap;
    public ByteBuffer zzaq;
    public Bitmap zzar;

    public static class Builder {
        public final Frame zzas = new Frame(0);

        public final Frame build() {
            Frame frame = this.zzas;
            if (frame.zzaq == null && frame.zzar == null) {
                throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
            }
            return frame;
        }

        public final void setBitmap(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Frame frame = this.zzas;
            frame.zzar = bitmap;
            Metadata metadata = frame.zzap;
            metadata.width = width;
            metadata.height = height;
        }
    }

    public static class Metadata {
        public int height;
        public int id;
        public int rotation;
        public int width;
        public long zzat;

        public static /* synthetic */ int zzc(Metadata metadata, int i2) {
            metadata.getClass();
            return i2;
        }
    }

    private Frame() {
        this.zzap = new Metadata();
        this.zzaq = null;
        this.zzar = null;
    }

    public /* synthetic */ Frame(int i2) {
        this();
    }
}
