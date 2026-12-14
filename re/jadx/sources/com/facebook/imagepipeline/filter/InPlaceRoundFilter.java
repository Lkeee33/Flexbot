package com.facebook.imagepipeline.filter;

import android.graphics.Bitmap;
import com.facebook.common.internal.Preconditions;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InPlaceRoundFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/imagepipeline/filter/InPlaceRoundFilter;", "", "<init>", "()V", "roundBitmapInPlace", "", "bitmap", "Landroid/graphics/Bitmap;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InPlaceRoundFilter {
    public static final InPlaceRoundFilter INSTANCE = new InPlaceRoundFilter();

    private InPlaceRoundFilter() {
    }

    @JvmStatic
    public static final void roundBitmapInPlace(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iMin = Math.min(width, height) / 2;
        int i2 = width / 2;
        int i3 = height / 2;
        if (iMin == 0) {
            return;
        }
        Preconditions.checkArgument(Boolean.valueOf(iMin >= 1));
        Preconditions.checkArgument(Boolean.valueOf(width > 0 && ((float) width) <= 2048.0f));
        Preconditions.checkArgument(Boolean.valueOf(height > 0 && ((float) height) <= 2048.0f));
        Preconditions.checkArgument(Boolean.valueOf(i2 > 0 && i2 < width));
        Preconditions.checkArgument(Boolean.valueOf(i3 > 0 && i3 < height));
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i4 = iMin - 1;
        Preconditions.checkArgument(Boolean.valueOf(i2 - i4 >= 0 && i3 - i4 >= 0 && i2 + i4 < width && i3 + i4 < height));
        int i5 = (-iMin) * 2;
        int[] iArr2 = new int[width];
        int i6 = i5 + 1;
        int i7 = 1;
        int i8 = 1;
        int i9 = 0;
        while (i4 >= i9) {
            int i10 = i2 + i4;
            int i11 = i2 - i4;
            int i12 = i2 + i9;
            iMin = iMin;
            int i13 = i2 - i9;
            int i14 = i3 + i4;
            int i15 = i3 - i4;
            int i16 = i4;
            int i17 = i3 + i9;
            int i18 = i3 - i9;
            Preconditions.checkArgument(Boolean.valueOf(i16 >= 0 && i12 < width && i13 >= 0 && i17 < height && i18 >= 0));
            int i19 = i17 * width;
            int i20 = i5;
            int i21 = width * i18;
            int i22 = i6;
            int i23 = width * i14;
            int i24 = i9;
            int i25 = width * i15;
            i2 = i2;
            System.arraycopy(iArr2, 0, iArr, i19, i11);
            System.arraycopy(iArr2, 0, iArr, i21, i11);
            System.arraycopy(iArr2, 0, iArr, i23, i13);
            System.arraycopy(iArr2, 0, iArr, i25, i13);
            int i26 = width - i10;
            System.arraycopy(iArr2, 0, iArr, i19 + i10, i26);
            System.arraycopy(iArr2, 0, iArr, i21 + i10, i26);
            int i27 = width - i12;
            System.arraycopy(iArr2, 0, iArr, i23 + i12, i27);
            System.arraycopy(iArr2, 0, iArr, i25 + i12, i27);
            if (i22 <= 0) {
                i9 = i24 + 1;
                i8 += 2;
                i6 = i22 + i8;
            } else {
                i9 = i24;
                i6 = i22;
            }
            if (i6 > 0) {
                i4 = i16 - 1;
                i7 += 2;
                i6 += i7 + i20;
            } else {
                i4 = i16;
            }
            i5 = i20;
        }
        int i28 = iMin;
        for (int i29 = i3 - i28; -1 < i29; i29--) {
            System.arraycopy(iArr2, 0, iArr, i29 * width, width);
        }
        for (int i30 = i3 + i28; i30 < height; i30++) {
            System.arraycopy(iArr2, 0, iArr, i30 * width, width);
        }
        bitmap.setPixels(iArr, 0, width, 0, 0, width, height);
    }
}
