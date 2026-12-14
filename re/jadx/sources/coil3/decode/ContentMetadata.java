package coil3.decode;

import android.content.res.AssetFileDescriptor;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ContentMetadata extends ImageSource.Metadata {
    public final AssetFileDescriptor assetFileDescriptor;

    public ContentMetadata(AssetFileDescriptor assetFileDescriptor) {
        this.assetFileDescriptor = assetFileDescriptor;
    }
}
