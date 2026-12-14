package coil3.svg.internal;

import android.graphics.RectF;
import coil3.request.Options;
import coil3.svg.ImageRequests_androidKt;
import coil3.svg.SvgImage;
import com.caverock.androidsvg.RenderOptions;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGParser;

/* JADX INFO: compiled from: Svg.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AndroidSvg implements Svg {
    public RenderOptions renderOptions;
    public final SVG svg;

    public AndroidSvg(SVG svg) {
        this.svg = svg;
    }

    @Override // coil3.svg.internal.Svg
    public final SvgImage asImage(int i2, int i3) {
        return new SvgImage(this.svg, this.renderOptions, i2, i3);
    }

    @Override // coil3.svg.internal.Svg
    public final float getHeight() {
        SVG svg = this.svg;
        if (svg.rootElement != null) {
            return svg.getDocumentDimensions().height;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    @Override // coil3.svg.internal.Svg
    public final float[] getViewBox() {
        SVG.Svg svg = this.svg.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        SVG.Box box = svg.viewBox;
        RectF rectF = box == null ? null : new RectF(box.minX, box.minY, box.maxX(), box.maxY());
        if (rectF != null) {
            return new float[]{rectF.left, rectF.top, rectF.right, rectF.bottom};
        }
        return null;
    }

    @Override // coil3.svg.internal.Svg
    public final float getWidth() {
        SVG svg = this.svg;
        if (svg.rootElement != null) {
            return svg.getDocumentDimensions().width;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    @Override // coil3.svg.internal.Svg
    public final void height() {
        SVG.Svg svg = this.svg.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.height = SVGParser.parseLength("100%");
    }

    @Override // coil3.svg.internal.Svg
    public final void options(Options options) {
        String css = ImageRequests_androidKt.getCss(options);
        if (css != null) {
            RenderOptions renderOptions = new RenderOptions();
            renderOptions.css(css);
            this.renderOptions = renderOptions;
        }
    }

    @Override // coil3.svg.internal.Svg
    public final void viewBox(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2] - f2;
        float f5 = fArr[3] - f3;
        SVG.Svg svg = this.svg.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.viewBox = new SVG.Box(f2, f3, f4, f5);
    }

    @Override // coil3.svg.internal.Svg
    public final void width() {
        SVG.Svg svg = this.svg.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.width = SVGParser.parseLength("100%");
    }
}
