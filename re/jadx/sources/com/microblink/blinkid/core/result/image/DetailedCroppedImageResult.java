package com.microblink.blinkid.core.result.image;

import android.graphics.Bitmap;
import com.microblink.blinkid.core.result.Rectangle;
import com.microblink.blinkid.core.result.ScanningSide;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes16.dex */
public final class DetailedCroppedImageResult {
    public static final Companion Companion = new Companion(0);
    public final Bitmap bitmap;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0082 ¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/microblink/blinkid/core/result/image/DetailedCroppedImageResult$Companion;", "", "<init>", "()V", "", "nativePointer", "nativeGetImage", "(J)J", "", "nativeGetSide", "(J)I", "", "location", "", "nativeGetLocation", "(J[F)Z", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native long nativeGetImage(long nativePointer);

        private final native boolean nativeGetLocation(long nativePointer, float[] location);

        private final native int nativeGetSide(long nativePointer);

        public final DetailedCroppedImageResult createFromNativePointer$blinkid_core_distribute(long j2) {
            Bitmap bitmapCreateFromBgraImagePointer = BitmapHelper.INSTANCE.createFromBgraImagePointer(nativeGetImage(j2));
            float[] fArr = new float[4];
            if (nativeGetLocation(j2, fArr)) {
                new Rectangle(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            ScanningSide.getEntries().get(nativeGetSide(j2));
            return new DetailedCroppedImageResult(bitmapCreateFromBgraImagePointer);
        }
    }

    public DetailedCroppedImageResult(Bitmap bitmap) {
        this.bitmap = bitmap;
    }
}
