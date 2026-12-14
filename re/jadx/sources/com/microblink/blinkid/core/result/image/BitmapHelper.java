package com.microblink.blinkid.core.result.image;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/microblink/blinkid/core/result/image/BitmapHelper;", "", "()V", "Companion", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BitmapHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/microblink/blinkid/core/result/image/BitmapHelper$Companion;", "", "<init>", "()V", "", "nativeContext", "Landroid/graphics/Bitmap;", "bitmap", "", "nativeConvertToBitmap", "(JLandroid/graphics/Bitmap;)Z", "", "nativeGetWidth", "(J)I", "nativeGetHeight", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native boolean nativeConvertToBitmap(long nativeContext, Bitmap bitmap);

        private final native int nativeGetHeight(long nativeContext);

        private final native int nativeGetWidth(long nativeContext);

        public final Bitmap createFromBgraImagePointer(long j2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nativeGetWidth(j2), nativeGetHeight(j2), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            if (nativeConvertToBitmap(j2, bitmapCreateBitmap)) {
                return bitmapCreateBitmap;
            }
            return null;
        }
    }
}
