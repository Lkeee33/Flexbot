package coil3.svg.internal;

import coil3.request.Options;
import coil3.svg.SvgImage;

/* JADX INFO: compiled from: Svg.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Svg {
    SvgImage asImage(int i2, int i3);

    float getHeight();

    float[] getViewBox();

    float getWidth();

    void height();

    void options(Options options);

    void viewBox(float[] fArr);

    void width();
}
