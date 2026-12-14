package com.amazon.meridian.compose.tokens.fundamental;

import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: MeridianSpacing.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0012\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Lcom/amazon/meridian/compose/tokens/fundamental/MeridianSpacing;", "", "dp", "Landroidx/compose/ui/unit/Dp;", "(Ljava/lang/String;IF)V", "getDp-D9Ej5fM", "()F", "F", "Spacing100", "Spacing200", "Spacing300", "Spacing350", "Spacing400", "Spacing450", "Spacing500", "Spacing600", "SpacingNone", "MeridianTokensAndroid_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum MeridianSpacing {
    Spacing100(Dp.m9505constructorimpl(2)),
    Spacing200(Dp.m9505constructorimpl(4)),
    Spacing300(Dp.m9505constructorimpl(8)),
    Spacing350(Dp.m9505constructorimpl(12)),
    Spacing400(Dp.m9505constructorimpl(16)),
    Spacing450(Dp.m9505constructorimpl(24)),
    Spacing500(Dp.m9505constructorimpl(32)),
    Spacing600(Dp.m9505constructorimpl(64)),
    SpacingNone(Dp.m9505constructorimpl(0));

    private final float dp;

    MeridianSpacing(float f2) {
        this.dp = f2;
    }

    /* JADX INFO: renamed from: getDp-D9Ej5fM, reason: not valid java name and from getter */
    public final float getDp() {
        return this.dp;
    }
}
