package coil3.decode;

/* JADX INFO: compiled from: ExifUtils.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ExifUtilsKt {
    public static final boolean isRotated(ExifData exifData) {
        return exifData.rotationDegrees > 0;
    }

    public static final boolean isSwapped(ExifData exifData) {
        int i2 = exifData.rotationDegrees;
        return i2 == 90 || i2 == 270;
    }
}
