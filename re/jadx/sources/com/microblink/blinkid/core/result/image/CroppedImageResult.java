package com.microblink.blinkid.core.result.image;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes16.dex */
public final class CroppedImageResult {
    public static final Companion Companion = new Companion(0);
    public final Bitmap bitmap;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/microblink/blinkid/core/result/image/CroppedImageResult$Companion;", "", "<init>", "()V", "", "nativePointer", "nativeGetImage", "(J)J", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native long nativeGetImage(long nativePointer);

        public final CroppedImageResult createFromNativePointer$blinkid_core_distribute(long j2) {
            return new CroppedImageResult(BitmapHelper.INSTANCE.createFromBgraImagePointer(nativeGetImage(j2)));
        }
    }

    public CroppedImageResult(Bitmap bitmap) {
        this.bitmap = bitmap;
    }
}
