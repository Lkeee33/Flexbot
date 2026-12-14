package coil3.svg;

import coil3.Image;
import coil3.ImageLoader;
import coil3.Image_androidKt;
import coil3.decode.DecodeResult;
import coil3.decode.DecodeUtils;
import coil3.decode.Decoder;
import coil3.decode.ImageSource;
import coil3.fetch.SourceFetchResult;
import coil3.request.ImageRequestsKt;
import coil3.request.Options;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.svg.internal.Svg;
import coil3.svg.internal.Svg_androidKt;
import coil3.svg.internal.UtilsKt;
import coil3.util.IntPair;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.InterruptibleKt;
import okio.BufferedSource;

/* JADX INFO: compiled from: SvgDecoder.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SvgDecoder implements Decoder {
    public final Options options;
    public final boolean renderToBitmap;
    public final ImageSource source;
    public final boolean useViewBoundsAsIntrinsicSize;

    /* JADX INFO: compiled from: SvgDecoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/svg/SvgDecoder$Factory;", "Lcoil3/decode/Decoder$Factory;", "coil-svg_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory implements Decoder.Factory {
        public final boolean renderToBitmap;
        public final boolean useViewBoundsAsIntrinsicSize;

        public Factory() {
            this(0);
        }

        public Factory(int i2) {
            this.useViewBoundsAsIntrinsicSize = true;
            this.renderToBitmap = true;
        }

        @Override // coil3.decode.Decoder.Factory
        public final Decoder create(SourceFetchResult sourceFetchResult, Options options, ImageLoader imageLoader) {
            String str = sourceFetchResult.mimeType;
            ImageSource imageSource = sourceFetchResult.source;
            if (Intrinsics.areEqual(str, UtilsKt.MIME_TYPE_SVG) || DecodeUtilsKt.isSvg(DecodeUtils.INSTANCE, imageSource.source())) {
                return new SvgDecoder(imageSource, options, this.useViewBoundsAsIntrinsicSize, this.renderToBitmap);
            }
            return null;
        }
    }

    public SvgDecoder(ImageSource imageSource, Options options, boolean z2, boolean z3) {
        this.source = imageSource;
        this.options = options;
        this.useViewBoundsAsIntrinsicSize = z2;
        this.renderToBitmap = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DecodeResult decode$lambda$0(SvgDecoder svgDecoder) throws Throwable {
        Throwable th;
        Svg svg;
        float width;
        float height;
        ImageSource imageSource = svgDecoder.source;
        boolean z2 = svgDecoder.renderToBitmap;
        Options options = svgDecoder.options;
        BufferedSource bufferedSourceSource = imageSource.source();
        try {
            svg = Svg_androidKt.parseSvg(bufferedSourceSource);
            if (bufferedSourceSource != null) {
                try {
                    bufferedSourceSource.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = null;
        } catch (Throwable th3) {
            if (bufferedSourceSource != null) {
                try {
                    bufferedSourceSource.close();
                } catch (Throwable th4) {
                    ExceptionsKt__ExceptionsKt.addSuppressed(th3, th4);
                }
            }
            th = th3;
            svg = null;
        }
        if (th != null) {
            throw th;
        }
        float[] viewBox = svg.getViewBox();
        if (!svgDecoder.useViewBoundsAsIntrinsicSize || viewBox == null) {
            width = svg.getWidth();
            height = svg.getHeight();
        } else {
            width = viewBox[2] - viewBox[0];
            height = viewBox[3] - viewBox[1];
        }
        int iRoundToInt = width > 0.0f ? MathKt__MathJVMKt.roundToInt(width) : 512;
        int iRoundToInt2 = height > 0.0f ? MathKt__MathJVMKt.roundToInt(height) : 512;
        Size size = options.size;
        Scale scale = options.scale;
        long jM10554computeDstSizesEdh43o = DecodeUtils.m10554computeDstSizesEdh43o(iRoundToInt, iRoundToInt2, size, scale, ImageRequestsKt.getMaxBitmapSize(options));
        int iM10604getFirstimpl = IntPair.m10604getFirstimpl(jM10554computeDstSizesEdh43o);
        int iM10605getSecondimpl = IntPair.m10605getSecondimpl(jM10554computeDstSizesEdh43o);
        if (width > 0.0f && height > 0.0f) {
            float fComputeSizeMultiplier = DecodeUtils.computeSizeMultiplier(width, height, iM10604getFirstimpl, iM10605getSecondimpl, scale);
            int i2 = (int) (fComputeSizeMultiplier * width);
            int i3 = (int) (fComputeSizeMultiplier * height);
            if (viewBox == null) {
                svg.viewBox(new float[]{0.0f, 0.0f, width, height});
            }
            iM10605getSecondimpl = i3;
            iM10604getFirstimpl = i2;
        }
        svg.width();
        svg.height();
        svg.options(options);
        Image imageAsImage = svg.asImage(iM10604getFirstimpl, iM10605getSecondimpl);
        if (z2) {
            imageAsImage = Image_androidKt.asImage$default(Image_androidKt.toBitmap$default(imageAsImage, 0, 0, 3, null), false, 1, null);
        }
        return new DecodeResult(imageAsImage, z2);
    }

    @Override // coil3.decode.Decoder
    public final Object decode(Continuation<? super DecodeResult> continuation) {
        return InterruptibleKt.runInterruptible(EmptyCoroutineContext.INSTANCE, new SvgDecoder$$ExternalSyntheticLambda0(this, 0), continuation);
    }
}
