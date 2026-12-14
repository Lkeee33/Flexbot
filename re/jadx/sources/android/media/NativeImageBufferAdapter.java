package android.media;

import com.scandit.datacapture.core.common.graphic.ImagePlane;
import com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeImageBufferAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
public final class NativeImageBufferAdapter extends Image {
    public final NativeImageBuffer imageBuffer;

    public NativeImageBufferAdapter(NativeImageBuffer imageBuffer) {
        Intrinsics.checkNotNullParameter(imageBuffer, "imageBuffer");
        this.imageBuffer = imageBuffer;
    }

    @Override // android.media.Image, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.Image
    public final int getFormat() {
        return 35;
    }

    @Override // android.media.Image
    public final int getHeight() {
        return this.imageBuffer.getHeight();
    }

    @Override // android.media.Image
    public final Image.Plane[] getPlanes() {
        ArrayList<ImagePlane> planes = this.imageBuffer.getPlanes();
        Intrinsics.checkNotNullExpressionValue(planes, "getPlanes(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(planes, 10));
        for (ImagePlane imagePlane : planes) {
            Intrinsics.checkNotNull(imagePlane);
            arrayList.add(new ImagePlaneAdapter(imagePlane));
        }
        return (Image.Plane[]) arrayList.toArray(new Image.Plane[0]);
    }

    @Override // android.media.Image
    public final long getTimestamp() {
        return 0L;
    }

    @Override // android.media.Image
    public final int getWidth() {
        return this.imageBuffer.getWidth();
    }
}
