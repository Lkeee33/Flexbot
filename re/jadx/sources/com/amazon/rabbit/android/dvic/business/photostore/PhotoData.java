package com.amazon.rabbit.android.dvic.business.photostore;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoData.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoData;", "", "srcImage", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getSrcImage", "()Landroid/graphics/Bitmap;", "setSrcImage", "convertToJpeg", "", "compressionQuality", "", "resize", "largestDimension", "", "asResizedPhotoAndThumbnail", "Lkotlin/Pair;", "Companion", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoData {
    public static final float DEFAULT_JPEG_COMPRESSION_QUALITY = 0.75f;
    public static final int DEFAULT_PHOTO_MAXIMUM_DIMENSION = 1280;
    public static final int MAX_COMPRESSION_QUALITY = 100;
    public static final int PREVIEW_MAX_DIMENSION = 2560;
    private Bitmap srcImage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PhotoData.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J.\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoData$Companion;", "", "<init>", "()V", "DEFAULT_PHOTO_MAXIMUM_DIMENSION", "", "PREVIEW_MAX_DIMENSION", "MAX_COMPRESSION_QUALITY", "DEFAULT_JPEG_COMPRESSION_QUALITY", "", "capForPreview", "Landroid/graphics/Bitmap;", "bitmap", "maxDimension", "fromByteArray", "Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoData;", "data", "", "recommendResizing", "Lkotlin/Pair;", "originalSize", "largest", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bitmap capForPreview$default(Companion companion, Bitmap bitmap, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = PhotoData.PREVIEW_MAX_DIMENSION;
            }
            return companion.capForPreview(bitmap, i2);
        }

        public final Bitmap capForPreview(Bitmap bitmap, int maxDimension) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (Math.max(bitmap.getWidth(), bitmap.getHeight()) <= maxDimension) {
                return bitmap;
            }
            Bitmap srcImage = new PhotoData(bitmap).resize(maxDimension).getSrcImage();
            if (srcImage != bitmap) {
                bitmap.recycle();
            }
            return srcImage;
        }

        public final PhotoData fromByteArray(byte[] data) throws ProcessingException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (data.length == 0) {
                throw new ProcessingException("Empty byte array, cannot convert to bitmap");
            }
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(data, 0, data.length);
            if (bitmapDecodeByteArray != null) {
                return new PhotoData(bitmapDecodeByteArray);
            }
            throw new ProcessingException("Invalid byte array, cannot convert to bitmap");
        }

        public final Pair<Integer, Integer> recommendResizing(Pair<Integer, Integer> originalSize, int largest) {
            Intrinsics.checkNotNullParameter(originalSize, "originalSize");
            int iIntValue = originalSize.first.intValue();
            int iIntValue2 = originalSize.second.intValue();
            int iMax = Math.max(iIntValue, iIntValue2);
            int iMin = Math.min(iIntValue, iIntValue2);
            if (iMax <= largest || iMax <= 0.0d || iMin <= 0.0d) {
                return originalSize;
            }
            int i2 = (iMin * largest) / iMax;
            return iIntValue > iIntValue2 ? new Pair<>(Integer.valueOf(largest), Integer.valueOf(i2)) : new Pair<>(Integer.valueOf(i2), Integer.valueOf(largest));
        }
    }

    public PhotoData(Bitmap srcImage) {
        Intrinsics.checkNotNullParameter(srcImage, "srcImage");
        this.srcImage = srcImage;
    }

    public static /* synthetic */ byte[] convertToJpeg$default(PhotoData photoData, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = 0.75f;
        }
        return photoData.convertToJpeg(f2);
    }

    public final Pair<byte[], byte[]> asResizedPhotoAndThumbnail() throws ProcessingException {
        PhotoData photoDataResize = resize(1280);
        byte[] bArrConvertToJpeg = photoDataResize.convertToJpeg(0.75f);
        PhotoData photoDataResize2 = photoDataResize.resize(100);
        byte[] bArrConvertToJpeg2 = photoDataResize2.convertToJpeg(0.75f);
        photoDataResize.srcImage.recycle();
        photoDataResize2.srcImage.recycle();
        return new Pair<>(bArrConvertToJpeg, bArrConvertToJpeg2);
    }

    public final byte[] convertToJpeg(float compressionQuality) throws ProcessingException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!this.srcImage.compress(Bitmap.CompressFormat.JPEG, (int) (compressionQuality * 100), byteArrayOutputStream)) {
            throw new ProcessingException("Failed to compress image to JPEG");
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final Bitmap getSrcImage() {
        return this.srcImage;
    }

    public final PhotoData resize(int largestDimension) {
        Pair<Integer, Integer> pairRecommendResizing = INSTANCE.recommendResizing(new Pair<>(Integer.valueOf(this.srcImage.getWidth()), Integer.valueOf(this.srcImage.getHeight())), largestDimension);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.srcImage, pairRecommendResizing.first.intValue(), pairRecommendResizing.second.intValue(), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return new PhotoData(bitmapCreateScaledBitmap);
    }

    public final void setSrcImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
        this.srcImage = bitmap;
    }
}
