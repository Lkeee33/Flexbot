package coil3.svg.internal;

import com.caverock.androidsvg.SVG;
import okio.BufferedSource;

/* JADX INFO: compiled from: Svg.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Svg_androidKt {
    public static final Svg parseSvg(BufferedSource bufferedSource) {
        return new AndroidSvg(SVG.getFromInputStream(bufferedSource.inputStream()));
    }
}
