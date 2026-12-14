package com.amazon.flex.scheduling.designsystem;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EmphasisedSurface.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/designsystem/EmphasisedSurfaceStyle;", "", "fill", "Landroidx/compose/ui/graphics/Color;", "primary", "secondary", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getFill-0d7_KjU", "()J", "J", "getPrimary-0d7_KjU", "getSecondary-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/amazon/flex/scheduling/designsystem/EmphasisedSurfaceStyle;", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EmphasisedSurfaceStyle {
    public static final int $stable = 0;
    private final long fill;
    private final long primary;
    private final long secondary;

    private EmphasisedSurfaceStyle(long j2, long j3, long j4) {
        this.fill = j2;
        this.primary = j3;
        this.secondary = j4;
    }

    public /* synthetic */ EmphasisedSurfaceStyle(long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, j3, j4);
    }

    /* JADX INFO: renamed from: copy-ysEtTa8$default, reason: not valid java name */
    public static /* synthetic */ EmphasisedSurfaceStyle m11736copyysEtTa8$default(EmphasisedSurfaceStyle emphasisedSurfaceStyle, long j2, long j3, long j4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = emphasisedSurfaceStyle.fill;
        }
        long j5 = j2;
        if ((i2 & 2) != 0) {
            j3 = emphasisedSurfaceStyle.primary;
        }
        long j6 = j3;
        if ((i2 & 4) != 0) {
            j4 = emphasisedSurfaceStyle.secondary;
        }
        return emphasisedSurfaceStyle.m11740copyysEtTa8(j5, j6, j4);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getFill() {
        return this.fill;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getSecondary() {
        return this.secondary;
    }

    /* JADX INFO: renamed from: copy-ysEtTa8, reason: not valid java name */
    public final EmphasisedSurfaceStyle m11740copyysEtTa8(long fill, long primary, long secondary) {
        return new EmphasisedSurfaceStyle(fill, primary, secondary, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmphasisedSurfaceStyle)) {
            return false;
        }
        EmphasisedSurfaceStyle emphasisedSurfaceStyle = (EmphasisedSurfaceStyle) other;
        return Color.m6605equalsimpl0(this.fill, emphasisedSurfaceStyle.fill) && Color.m6605equalsimpl0(this.primary, emphasisedSurfaceStyle.primary) && Color.m6605equalsimpl0(this.secondary, emphasisedSurfaceStyle.secondary);
    }

    /* JADX INFO: renamed from: getFill-0d7_KjU, reason: not valid java name */
    public final long m11741getFill0d7_KjU() {
        return this.fill;
    }

    /* JADX INFO: renamed from: getPrimary-0d7_KjU, reason: not valid java name */
    public final long m11742getPrimary0d7_KjU() {
        return this.primary;
    }

    /* JADX INFO: renamed from: getSecondary-0d7_KjU, reason: not valid java name */
    public final long m11743getSecondary0d7_KjU() {
        return this.secondary;
    }

    public int hashCode() {
        return Color.m6611hashCodeimpl(this.secondary) + MetricSchema$$ExternalSyntheticOutline3.m(Color.m6611hashCodeimpl(this.fill) * 31, 31, this.primary);
    }

    public String toString() {
        String strM6612toStringimpl = Color.m6612toStringimpl(this.fill);
        String strM6612toStringimpl2 = Color.m6612toStringimpl(this.primary);
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("EmphasisedSurfaceStyle(fill=", strM6612toStringimpl, ", primary=", strM6612toStringimpl2, ", secondary="), Color.m6612toStringimpl(this.secondary), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
