package com.amazon.flex.scheduling.offercards;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.hermes.intl.Constants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OfferCard.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/offercards/OfferCardInk;", "", "primary", "Landroidx/compose/ui/graphics/Color;", "secondary", Constants.SENSITIVITY_ACCENT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPrimary-0d7_KjU", "()J", "J", "getSecondary-0d7_KjU", "getAccent-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/amazon/flex/scheduling/offercards/OfferCardInk;", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfferCardInk {
    public static final int $stable = 0;
    private final long accent;
    private final long primary;
    private final long secondary;

    private OfferCardInk(long j2, long j3, long j4) {
        this.primary = j2;
        this.secondary = j3;
        this.accent = j4;
    }

    public /* synthetic */ OfferCardInk(long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, j3, j4);
    }

    /* JADX INFO: renamed from: copy-ysEtTa8$default, reason: not valid java name */
    public static /* synthetic */ OfferCardInk m11873copyysEtTa8$default(OfferCardInk offerCardInk, long j2, long j3, long j4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = offerCardInk.primary;
        }
        long j5 = j2;
        if ((i2 & 2) != 0) {
            j3 = offerCardInk.secondary;
        }
        long j6 = j3;
        if ((i2 & 4) != 0) {
            j4 = offerCardInk.accent;
        }
        return offerCardInk.m11877copyysEtTa8(j5, j6, j4);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getSecondary() {
        return this.secondary;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccent() {
        return this.accent;
    }

    /* JADX INFO: renamed from: copy-ysEtTa8, reason: not valid java name */
    public final OfferCardInk m11877copyysEtTa8(long primary, long secondary, long accent) {
        return new OfferCardInk(primary, secondary, accent, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferCardInk)) {
            return false;
        }
        OfferCardInk offerCardInk = (OfferCardInk) other;
        return Color.m6605equalsimpl0(this.primary, offerCardInk.primary) && Color.m6605equalsimpl0(this.secondary, offerCardInk.secondary) && Color.m6605equalsimpl0(this.accent, offerCardInk.accent);
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m11878getAccent0d7_KjU() {
        return this.accent;
    }

    /* JADX INFO: renamed from: getPrimary-0d7_KjU, reason: not valid java name */
    public final long m11879getPrimary0d7_KjU() {
        return this.primary;
    }

    /* JADX INFO: renamed from: getSecondary-0d7_KjU, reason: not valid java name */
    public final long m11880getSecondary0d7_KjU() {
        return this.secondary;
    }

    public int hashCode() {
        return Color.m6611hashCodeimpl(this.accent) + MetricSchema$$ExternalSyntheticOutline3.m(Color.m6611hashCodeimpl(this.primary) * 31, 31, this.secondary);
    }

    public String toString() {
        String strM6612toStringimpl = Color.m6612toStringimpl(this.primary);
        String strM6612toStringimpl2 = Color.m6612toStringimpl(this.secondary);
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("OfferCardInk(primary=", strM6612toStringimpl, ", secondary=", strM6612toStringimpl2, ", accent="), Color.m6612toStringimpl(this.accent), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
