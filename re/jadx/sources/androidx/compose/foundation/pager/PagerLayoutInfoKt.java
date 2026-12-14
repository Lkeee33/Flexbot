package androidx.compose.foundation.pager;

import androidx.collection.SieveCacheKt;
import androidx.compose.foundation.gestures.Orientation;
import kotlin.Metadata;

/* JADX INFO: compiled from: PagerLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"mainAxisViewportSize", "", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "getMainAxisViewportSize", "(Landroidx/compose/foundation/pager/PagerLayoutInfo;)I", "calculateContentSize", "pageCount", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PagerLayoutInfoKt {
    public static final int calculateContentSize(PagerLayoutInfo pagerLayoutInfo, int i2) {
        int afterContentPadding = pagerLayoutInfo.getAfterContentPadding() + pagerLayoutInfo.getBeforeContentPadding();
        if (i2 == 0) {
            return afterContentPadding;
        }
        long j2 = i2;
        long pageSpacing = ((j2 - 1) * ((long) pagerLayoutInfo.getPageSpacing())) + (((long) pagerLayoutInfo.getPageSize()) * j2) + ((long) afterContentPadding);
        if (pageSpacing > SieveCacheKt.NodeLinkMask) {
            pageSpacing = 2147483647L;
        }
        return (int) pageSpacing;
    }

    public static final int getMainAxisViewportSize(PagerLayoutInfo pagerLayoutInfo) {
        return (int) (pagerLayoutInfo.getOrientation() == Orientation.Vertical ? pagerLayoutInfo.mo1650getViewportSizeYbymL2g() & 4294967295L : pagerLayoutInfo.mo1650getViewportSizeYbymL2g() >> 32);
    }
}
