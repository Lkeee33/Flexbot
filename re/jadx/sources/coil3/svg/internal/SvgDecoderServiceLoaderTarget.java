package coil3.svg.internal;

import coil3.svg.SvgDecoder;
import coil3.util.DecoderServiceLoaderTarget;
import kotlin.Metadata;

/* JADX INFO: compiled from: SvgDecoderServiceLoaderTarget.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/svg/internal/SvgDecoderServiceLoaderTarget;", "Lcoil3/util/DecoderServiceLoaderTarget;", "<init>", "()V", "coil-svg_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SvgDecoderServiceLoaderTarget implements DecoderServiceLoaderTarget {
    @Override // coil3.util.DecoderServiceLoaderTarget
    public final SvgDecoder.Factory factory$1() {
        return new SvgDecoder.Factory(0);
    }
}
