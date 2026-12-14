package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081@\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0004\u0010\u000fJ\r\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0005J\u0015\u0010\u0018\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u000fJ\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001cJ5\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b \u0010!J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0012\u0010\u0006\u001a\u00020\u00078Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\b\u001a\u00020\u00078Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0012\u0010\t\u001a\u00020\u00078Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0012\u0010\n\u001a\u00020\u00078Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "", "value", "Landroidx/compose/ui/unit/Constraints;", "constructor-impl", "(J)J", "mainAxisMin", "", "mainAxisMax", "crossAxisMin", "crossAxisMax", "(IIII)J", "c", "orientation", "Landroidx/compose/foundation/layout/LayoutOrientation;", "(JLandroidx/compose/foundation/layout/LayoutOrientation;)J", "J", "getMainAxisMin-impl", "(J)I", "getMainAxisMax-impl", "getCrossAxisMin-impl", "getCrossAxisMax-impl", "stretchCrossAxis", "stretchCrossAxis-q4ezo7Y", "toBoxConstraints", "toBoxConstraints-OenEA2s", ViewProps.MAX_WIDTH, "maxWidth-impl", "(JLandroidx/compose/foundation/layout/LayoutOrientation;)I", ViewProps.MAX_HEIGHT, "maxHeight-impl", "copy", "copy-yUG9Ft0", "(JIIII)J", "equals", "", "other", "hashCode", "toString", "", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class OrientationIndependentConstraints {
    private final long value;

    private /* synthetic */ OrientationIndependentConstraints(long j2) {
        this.value = j2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ OrientationIndependentConstraints m1291boximpl(long j2) {
        return new OrientationIndependentConstraints(j2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1292constructorimpl(int i2, int i3, int i4, int i5) {
        return m1293constructorimpl(ConstraintsKt.Constraints(i2, i3, i4, i5));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static long m1293constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1294constructorimpl(long j2, LayoutOrientation layoutOrientation) {
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        return m1292constructorimpl(layoutOrientation == layoutOrientation2 ? Constraints.m9460getMinWidthimpl(j2) : Constraints.m9459getMinHeightimpl(j2), layoutOrientation == layoutOrientation2 ? Constraints.m9458getMaxWidthimpl(j2) : Constraints.m9457getMaxHeightimpl(j2), layoutOrientation == layoutOrientation2 ? Constraints.m9459getMinHeightimpl(j2) : Constraints.m9460getMinWidthimpl(j2), layoutOrientation == layoutOrientation2 ? Constraints.m9457getMaxHeightimpl(j2) : Constraints.m9458getMaxWidthimpl(j2));
    }

    /* JADX INFO: renamed from: copy-yUG9Ft0, reason: not valid java name */
    public static final long m1295copyyUG9Ft0(long j2, int i2, int i3, int i4, int i5) {
        return m1292constructorimpl(i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: copy-yUG9Ft0$default, reason: not valid java name */
    public static /* synthetic */ long m1296copyyUG9Ft0$default(long j2, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = Constraints.m9460getMinWidthimpl(j2);
        }
        int i7 = i2;
        if ((i6 & 2) != 0) {
            i3 = Constraints.m9458getMaxWidthimpl(j2);
        }
        int i8 = i3;
        if ((i6 & 4) != 0) {
            i4 = Constraints.m9459getMinHeightimpl(j2);
        }
        int i9 = i4;
        if ((i6 & 8) != 0) {
            i5 = Constraints.m9457getMaxHeightimpl(j2);
        }
        return m1295copyyUG9Ft0(j2, i7, i8, i9, i5);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1297equalsimpl(long j2, Object obj) {
        return (obj instanceof OrientationIndependentConstraints) && Constraints.m9451equalsimpl0(j2, ((OrientationIndependentConstraints) obj).getValue());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1298equalsimpl0(long j2, long j3) {
        return Constraints.m9451equalsimpl0(j2, j3);
    }

    /* JADX INFO: renamed from: getCrossAxisMax-impl, reason: not valid java name */
    public static final int m1299getCrossAxisMaximpl(long j2) {
        return Constraints.m9457getMaxHeightimpl(j2);
    }

    /* JADX INFO: renamed from: getCrossAxisMin-impl, reason: not valid java name */
    public static final int m1300getCrossAxisMinimpl(long j2) {
        return Constraints.m9459getMinHeightimpl(j2);
    }

    /* JADX INFO: renamed from: getMainAxisMax-impl, reason: not valid java name */
    public static final int m1301getMainAxisMaximpl(long j2) {
        return Constraints.m9458getMaxWidthimpl(j2);
    }

    /* JADX INFO: renamed from: getMainAxisMin-impl, reason: not valid java name */
    public static final int m1302getMainAxisMinimpl(long j2) {
        return Constraints.m9460getMinWidthimpl(j2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1303hashCodeimpl(long j2) {
        return Constraints.m9461hashCodeimpl(j2);
    }

    /* JADX INFO: renamed from: maxHeight-impl, reason: not valid java name */
    public static final int m1304maxHeightimpl(long j2, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? Constraints.m9457getMaxHeightimpl(j2) : Constraints.m9458getMaxWidthimpl(j2);
    }

    /* JADX INFO: renamed from: maxWidth-impl, reason: not valid java name */
    public static final int m1305maxWidthimpl(long j2, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? Constraints.m9458getMaxWidthimpl(j2) : Constraints.m9457getMaxHeightimpl(j2);
    }

    /* JADX INFO: renamed from: stretchCrossAxis-q4ezo7Y, reason: not valid java name */
    public static final long m1306stretchCrossAxisq4ezo7Y(long j2) {
        return m1292constructorimpl(Constraints.m9460getMinWidthimpl(j2), Constraints.m9458getMaxWidthimpl(j2), Constraints.m9457getMaxHeightimpl(j2) != Integer.MAX_VALUE ? Constraints.m9457getMaxHeightimpl(j2) : Constraints.m9459getMinHeightimpl(j2), Constraints.m9457getMaxHeightimpl(j2));
    }

    /* JADX INFO: renamed from: toBoxConstraints-OenEA2s, reason: not valid java name */
    public static final long m1307toBoxConstraintsOenEA2s(long j2, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? ConstraintsKt.Constraints(Constraints.m9460getMinWidthimpl(j2), Constraints.m9458getMaxWidthimpl(j2), Constraints.m9459getMinHeightimpl(j2), Constraints.m9457getMaxHeightimpl(j2)) : ConstraintsKt.Constraints(Constraints.m9459getMinHeightimpl(j2), Constraints.m9457getMaxHeightimpl(j2), Constraints.m9460getMinWidthimpl(j2), Constraints.m9458getMaxWidthimpl(j2));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1308toStringimpl(long j2) {
        return "OrientationIndependentConstraints(value=" + ((Object) Constraints.m9463toStringimpl(j2)) + ')';
    }

    public boolean equals(Object other) {
        return m1297equalsimpl(this.value, other);
    }

    public int hashCode() {
        return m1303hashCodeimpl(this.value);
    }

    public String toString() {
        return m1308toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }
}
