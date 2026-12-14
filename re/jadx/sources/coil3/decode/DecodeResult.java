package coil3.decode;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import coil3.Image;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DecodeResult.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DecodeResult {
    public final Image image;
    public final boolean isSampled;

    public DecodeResult(Image image, boolean z2) {
        this.image = image;
        this.isSampled = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecodeResult)) {
            return false;
        }
        DecodeResult decodeResult = (DecodeResult) obj;
        return Intrinsics.areEqual(this.image, decodeResult.image) && this.isSampled == decodeResult.isSampled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSampled) + (this.image.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DecodeResult(image=");
        sb.append(this.image);
        sb.append(", isSampled=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.isSampled);
    }
}
