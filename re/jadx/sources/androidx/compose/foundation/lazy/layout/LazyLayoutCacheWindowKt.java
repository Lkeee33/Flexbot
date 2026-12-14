package androidx.compose.foundation.lazy.layout;

import androidx.annotation.FloatRange;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutCacheWindow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0000\u001a\u00020\u00012\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\bH\u0007¨\u0006\n"}, d2 = {"LazyLayoutCacheWindow", "Landroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindow;", "ahead", "Landroidx/compose/ui/unit/Dp;", "behind", "LazyLayoutCacheWindow-YgX7TsA", "(FF)Landroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindow;", "aheadFraction", "", "behindFraction", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LazyLayoutCacheWindowKt {
    @ExperimentalFoundationApi
    public static final LazyLayoutCacheWindow LazyLayoutCacheWindow(@FloatRange(from = 0.0d) float f2, @FloatRange(from = 0.0d) float f3) {
        return new FractionLazyLayoutCacheWindow(f2, f3);
    }

    public static /* synthetic */ LazyLayoutCacheWindow LazyLayoutCacheWindow$default(float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return LazyLayoutCacheWindow(f2, f3);
    }

    @ExperimentalFoundationApi
    /* JADX INFO: renamed from: LazyLayoutCacheWindow-YgX7TsA, reason: not valid java name */
    public static final LazyLayoutCacheWindow m1531LazyLayoutCacheWindowYgX7TsA(float f2, float f3) {
        return new DpLazyLayoutCacheWindow(f2, f3, null);
    }

    /* JADX INFO: renamed from: LazyLayoutCacheWindow-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ LazyLayoutCacheWindow m1532LazyLayoutCacheWindowYgX7TsA$default(float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = Dp.m9505constructorimpl(0);
        }
        if ((i2 & 2) != 0) {
            f3 = Dp.m9505constructorimpl(0);
        }
        return m1531LazyLayoutCacheWindowYgX7TsA(f2, f3);
    }
}
