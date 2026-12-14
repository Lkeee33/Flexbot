package coil3.size;

import coil3.RealImageLoader$execute$3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealSizeResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RealSizeResolver implements SizeResolver {
    public final Size size;

    public RealSizeResolver(Size size) {
        this.size = size;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RealSizeResolver) && Intrinsics.areEqual(this.size, ((RealSizeResolver) obj).size);
    }

    public final int hashCode() {
        return this.size.hashCode();
    }

    @Override // coil3.size.SizeResolver
    public final Object size(RealImageLoader$execute$3 realImageLoader$execute$3) {
        return this.size;
    }

    public final String toString() {
        return "RealSizeResolver(size=" + this.size + ')';
    }
}
