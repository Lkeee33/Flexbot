package com.amazon.flex.scheduling.analytics.metrics;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.common.callercontext.ContextChain;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UIMetric.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JL\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "", ContextChain.TAG_PRODUCT, "", "v", "", "isEnabled", "isToolEnabled", "x", "y", "<init>", "(FZZLjava/lang/Boolean;FF)V", "getP", "()F", "getV", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getX", "getY", "toString", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(FZZLjava/lang/Boolean;FF)Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "equals", "other", "hashCode", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UIMetric {
    public static final int $stable = 0;
    private final boolean isEnabled;
    private final Boolean isToolEnabled;
    private final float p;
    private final boolean v;
    private final float x;
    private final float y;

    public UIMetric(float f2, boolean z2, boolean z3, Boolean bool, float f3, float f4) {
        this.p = f2;
        this.v = z2;
        this.isEnabled = z3;
        this.isToolEnabled = bool;
        this.x = f3;
        this.y = f4;
    }

    public static /* synthetic */ UIMetric copy$default(UIMetric uIMetric, float f2, boolean z2, boolean z3, Boolean bool, float f3, float f4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = uIMetric.p;
        }
        if ((i2 & 2) != 0) {
            z2 = uIMetric.v;
        }
        if ((i2 & 4) != 0) {
            z3 = uIMetric.isEnabled;
        }
        if ((i2 & 8) != 0) {
            bool = uIMetric.isToolEnabled;
        }
        if ((i2 & 16) != 0) {
            f3 = uIMetric.x;
        }
        if ((i2 & 32) != 0) {
            f4 = uIMetric.y;
        }
        float f5 = f3;
        float f6 = f4;
        return uIMetric.copy(f2, z2, z3, bool, f5, f6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getP() {
        return this.p;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getV() {
        return this.v;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsToolEnabled() {
        return this.isToolEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public final UIMetric copy(float p2, boolean v2, boolean isEnabled, Boolean isToolEnabled, float x2, float y2) {
        return new UIMetric(p2, v2, isEnabled, isToolEnabled, x2, y2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIMetric)) {
            return false;
        }
        UIMetric uIMetric = (UIMetric) other;
        return Float.compare(this.p, uIMetric.p) == 0 && this.v == uIMetric.v && this.isEnabled == uIMetric.isEnabled && Intrinsics.areEqual(this.isToolEnabled, uIMetric.isToolEnabled) && Float.compare(this.x, uIMetric.x) == 0 && Float.compare(this.y, uIMetric.y) == 0;
    }

    public final float getP() {
        return this.p;
    }

    public final boolean getV() {
        return this.v;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Float.hashCode(this.p) * 31, 31, this.v), 31, this.isEnabled);
        Boolean bool = this.isToolEnabled;
        return Float.hashCode(this.y) + MetricSchema$$ExternalSyntheticOutline1.m(this.x, (iM + (bool == null ? 0 : bool.hashCode())) * 31, 31);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final Boolean isToolEnabled() {
        return this.isToolEnabled;
    }

    public String toString() {
        return "";
    }
}
