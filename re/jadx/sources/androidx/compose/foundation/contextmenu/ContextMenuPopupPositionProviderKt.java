package androidx.compose.foundation.contextmenu;

import androidx.annotation.VisibleForTesting;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: ContextMenuPopupPositionProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0001\u001a(\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a(\u0010\b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a \u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a \u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a \u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a \u0010\f\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\r"}, d2 = {"alignPopupAxis", "", ViewProps.POSITION, "popupLength", "windowLength", "closeAffinity", "", "popupFitsBetweenPositionAndStartEdge", "popupFitsBetweenPositionAndEndEdge", "alignPopupStartEdgeToPosition", "alignPopupEndEdgeToPosition", "alignStartEdges", "alignEndEdges", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContextMenuPopupPositionProviderKt {
    private static final int alignEndEdges(int i2, int i3, boolean z2) {
        return alignStartEdges(i2, i3, !z2);
    }

    @VisibleForTesting
    public static final int alignPopupAxis(int i2, int i3, int i4, boolean z2) {
        if (i3 >= i4) {
            return alignStartEdges(i3, i4, z2);
        }
        if (popupFitsBetweenPositionAndEndEdge(i2, i3, i4, z2)) {
            return alignPopupStartEdgeToPosition(i2, i3, z2);
        }
        return popupFitsBetweenPositionAndStartEdge(i2, i3, i4, z2) ? alignPopupEndEdgeToPosition(i2, i3, z2) : alignEndEdges(i3, i4, z2);
    }

    public static /* synthetic */ int alignPopupAxis$default(int i2, int i3, int i4, boolean z2, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            z2 = true;
        }
        return alignPopupAxis(i2, i3, i4, z2);
    }

    private static final int alignPopupEndEdgeToPosition(int i2, int i3, boolean z2) {
        return alignPopupStartEdgeToPosition(i2, i3, !z2);
    }

    private static final int alignPopupStartEdgeToPosition(int i2, int i3, boolean z2) {
        return z2 ? i2 : i2 - i3;
    }

    private static final int alignStartEdges(int i2, int i3, boolean z2) {
        if (z2) {
            return 0;
        }
        return i3 - i2;
    }

    private static final boolean popupFitsBetweenPositionAndEndEdge(int i2, int i3, int i4, boolean z2) {
        return popupFitsBetweenPositionAndStartEdge(i2, i3, i4, !z2);
    }

    private static final boolean popupFitsBetweenPositionAndStartEdge(int i2, int i3, int i4, boolean z2) {
        if (z2) {
            return i3 <= i2;
        }
        return i4 - i3 > i2;
    }
}
