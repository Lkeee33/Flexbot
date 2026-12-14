package android.media;

import com.scandit.datacapture.core.common.graphic.ImagePlane;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeImageBufferAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
public final class ImagePlaneAdapter extends Image.Plane {
    public final ImagePlane plane;

    public ImagePlaneAdapter(ImagePlane plane) {
        Intrinsics.checkNotNullParameter(plane, "plane");
        this.plane = plane;
    }

    @Override // android.media.Image.Plane
    public final ByteBuffer getBuffer() {
        ByteBuffer data = this.plane.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        return data;
    }

    @Override // android.media.Image.Plane
    public final int getPixelStride() {
        return this.plane.getPixelStride();
    }

    @Override // android.media.Image.Plane
    public final int getRowStride() {
        return this.plane.getRowStride();
    }
}
