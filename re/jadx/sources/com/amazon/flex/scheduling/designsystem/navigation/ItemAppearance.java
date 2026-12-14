package com.amazon.flex.scheduling.designsystem.navigation;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TopNavigationStrip.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000bJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/flex/scheduling/designsystem/navigation/ItemAppearance;", "", "isSelected", "", "fill", "Landroidx/compose/ui/graphics/Color;", "foreground", "<init>", "(ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "()Z", "getFill-0d7_KjU", "()J", "J", "getForeground-0d7_KjU", "component1", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-WkMS-hQ", "(ZJJ)Lcom/amazon/flex/scheduling/designsystem/navigation/ItemAppearance;", "equals", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItemAppearance {
    public static final int $stable = 0;
    private final long fill;
    private final long foreground;
    private final boolean isSelected;

    private ItemAppearance(boolean z2, long j2, long j3) {
        this.isSelected = z2;
        this.fill = j2;
        this.foreground = j3;
    }

    public /* synthetic */ ItemAppearance(boolean z2, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, j2, j3);
    }

    /* JADX INFO: renamed from: copy-WkMS-hQ$default, reason: not valid java name */
    public static /* synthetic */ ItemAppearance m11777copyWkMShQ$default(ItemAppearance itemAppearance, boolean z2, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = itemAppearance.isSelected;
        }
        if ((i2 & 2) != 0) {
            j2 = itemAppearance.fill;
        }
        if ((i2 & 4) != 0) {
            j3 = itemAppearance.foreground;
        }
        return itemAppearance.m11780copyWkMShQ(z2, j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getFill() {
        return this.fill;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: copy-WkMS-hQ, reason: not valid java name */
    public final ItemAppearance m11780copyWkMShQ(boolean isSelected, long fill, long foreground) {
        return new ItemAppearance(isSelected, fill, foreground, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemAppearance)) {
            return false;
        }
        ItemAppearance itemAppearance = (ItemAppearance) other;
        return this.isSelected == itemAppearance.isSelected && Color.m6605equalsimpl0(this.fill, itemAppearance.fill) && Color.m6605equalsimpl0(this.foreground, itemAppearance.foreground);
    }

    /* JADX INFO: renamed from: getFill-0d7_KjU, reason: not valid java name */
    public final long m11781getFill0d7_KjU() {
        return this.fill;
    }

    /* JADX INFO: renamed from: getForeground-0d7_KjU, reason: not valid java name */
    public final long m11782getForeground0d7_KjU() {
        return this.foreground;
    }

    public int hashCode() {
        return Color.m6611hashCodeimpl(this.foreground) + MetricSchema$$ExternalSyntheticOutline3.m(Boolean.hashCode(this.isSelected) * 31, 31, this.fill);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public String toString() {
        boolean z2 = this.isSelected;
        String strM6612toStringimpl = Color.m6612toStringimpl(this.fill);
        return G$$ExternalSyntheticOutline0.m(GraphLocation$$ExternalSyntheticOutline0.m("ItemAppearance(isSelected=", ", fill=", strM6612toStringimpl, ", foreground=", z2), Color.m6612toStringimpl(this.foreground), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
