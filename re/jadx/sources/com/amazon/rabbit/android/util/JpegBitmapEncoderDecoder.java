package com.amazon.rabbit.android.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpegBitmapEncoderDecoder.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0019\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/util/JpegBitmapEncoderDecoder;", "Lcom/amazon/rabbit/android/util/BytesEncoderDecoder;", "Landroid/graphics/Bitmap;", "bitmapUtils", "Lcom/amazon/rabbit/android/util/BitmapUtils;", "maxCompressedBytes", "", "<init>", "(Lcom/amazon/rabbit/android/util/BitmapUtils;I)V", "encode", "", "originalBitmap", "decode", "encodedData", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JpegBitmapEncoderDecoder implements BytesEncoderDecoder<Bitmap> {
    private static final int MIN_SIZE_LIMIT = 1024;
    private final BitmapUtils bitmapUtils;
    private final int maxCompressedBytes;
    public static final int $stable = 8;
    private static final String TAG = "JpegBitmapEncoderDecoder";

    public JpegBitmapEncoderDecoder(BitmapUtils bitmapUtils, int i2) {
        Intrinsics.checkNotNullParameter(bitmapUtils, "bitmapUtils");
        this.bitmapUtils = bitmapUtils;
        this.maxCompressedBytes = i2;
        if (i2 >= 1024) {
            return;
        }
        RLog.i(TAG, "Size limit is too small for JPEG");
        throw new IllegalArgumentException("Size limit is too small for JPEG");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.rabbit.android.util.BytesEncoderDecoder
    public Bitmap decode(byte[] encodedData) {
        Intrinsics.checkNotNullParameter(encodedData, "encodedData");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(encodedData, 0, encodedData.length);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new BitmapDecodeException(j$a$$ExternalSyntheticOutline1.m(encodedData.length, "Failed to decode JPEG bitmap - bytes may be corrupted. Size: "));
    }

    @Override // com.amazon.rabbit.android.util.BytesEncoderDecoder
    public byte[] encode(Bitmap originalBitmap) {
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        return this.bitmapUtils.encodeBitmapWithSizeLimit(originalBitmap, Bitmap.CompressFormat.JPEG, this.maxCompressedBytes);
    }
}
