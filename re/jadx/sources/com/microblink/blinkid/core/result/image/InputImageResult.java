package com.microblink.blinkid.core.result.image;

import com.microblink.core.image.ImageRotation;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes16.dex */
public final class InputImageResult {
    public static final Companion Companion = new Companion(0);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/microblink/blinkid/core/result/image/InputImageResult$Companion;", "", "<init>", "()V", "", "nativePointer", "nativeGetImage", "(J)J", "", "nativeGetImageRotation", "(J)I", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native long nativeGetImage(long nativePointer);

        private final native int nativeGetImageRotation(long nativePointer);

        public final InputImageResult createFromNativePointer$blinkid_core_distribute(long j2) {
            BitmapHelper.INSTANCE.createFromBgraImagePointer(nativeGetImage(j2));
            int iNativeGetImageRotation = nativeGetImageRotation(j2);
            if (iNativeGetImageRotation == 0 || iNativeGetImageRotation == 1 || iNativeGetImageRotation == 2 || iNativeGetImageRotation != 3) {
                ImageRotation.Companion companion = ImageRotation.INSTANCE;
            } else {
                ImageRotation.Companion companion2 = ImageRotation.INSTANCE;
            }
            return new InputImageResult();
        }
    }
}
