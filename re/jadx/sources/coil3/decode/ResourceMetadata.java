package coil3.decode;

import androidx.annotation.DrawableRes;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ResourceMetadata extends ImageSource.Metadata {
    public final String packageName;
    public final int resId;

    public ResourceMetadata(String str, @DrawableRes int i2) {
        this.packageName = str;
        this.resId = i2;
    }
}
