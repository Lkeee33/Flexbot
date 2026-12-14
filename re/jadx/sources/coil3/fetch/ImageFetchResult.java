package coil3.fetch;

import a.J$$ExternalSyntheticOutline0;
import coil3.Image;
import coil3.decode.DataSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchResult.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ImageFetchResult implements FetchResult {
    public final DataSource dataSource;
    public final Image image;
    public final boolean isSampled;

    public ImageFetchResult(Image image, boolean z2, DataSource dataSource) {
        this.image = image;
        this.isSampled = z2;
        this.dataSource = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageFetchResult)) {
            return false;
        }
        ImageFetchResult imageFetchResult = (ImageFetchResult) obj;
        return Intrinsics.areEqual(this.image, imageFetchResult.image) && this.isSampled == imageFetchResult.isSampled && this.dataSource == imageFetchResult.dataSource;
    }

    public final int hashCode() {
        return this.dataSource.hashCode() + J$$ExternalSyntheticOutline0.m(this.image.hashCode() * 31, 31, this.isSampled);
    }

    public final String toString() {
        return "ImageFetchResult(image=" + this.image + ", isSampled=" + this.isSampled + ", dataSource=" + this.dataSource + ')';
    }
}
