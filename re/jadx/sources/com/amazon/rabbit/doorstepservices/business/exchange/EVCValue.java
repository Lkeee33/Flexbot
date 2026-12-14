package com.amazon.rabbit.doorstepservices.business.exchange;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: EVCValue.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "", "adjustedVC", "", "convertToRegularPrice", "isEvcChanged", "", "<init>", "(FFZ)V", "getAdjustedVC", "()F", "getConvertToRegularPrice", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EVCValue {
    private final float adjustedVC;
    private final float convertToRegularPrice;
    private final boolean isEvcChanged;

    public EVCValue(float f2, float f3, boolean z2) {
        this.adjustedVC = f2;
        this.convertToRegularPrice = f3;
        this.isEvcChanged = z2;
    }

    public static /* synthetic */ EVCValue copy$default(EVCValue eVCValue, float f2, float f3, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = eVCValue.adjustedVC;
        }
        if ((i2 & 2) != 0) {
            f3 = eVCValue.convertToRegularPrice;
        }
        if ((i2 & 4) != 0) {
            z2 = eVCValue.isEvcChanged;
        }
        return eVCValue.copy(f2, f3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getAdjustedVC() {
        return this.adjustedVC;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getConvertToRegularPrice() {
        return this.convertToRegularPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEvcChanged() {
        return this.isEvcChanged;
    }

    public final EVCValue copy(float adjustedVC, float convertToRegularPrice, boolean isEvcChanged) {
        return new EVCValue(adjustedVC, convertToRegularPrice, isEvcChanged);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EVCValue)) {
            return false;
        }
        EVCValue eVCValue = (EVCValue) other;
        return Float.compare(this.adjustedVC, eVCValue.adjustedVC) == 0 && Float.compare(this.convertToRegularPrice, eVCValue.convertToRegularPrice) == 0 && this.isEvcChanged == eVCValue.isEvcChanged;
    }

    public final float getAdjustedVC() {
        return this.adjustedVC;
    }

    public final float getConvertToRegularPrice() {
        return this.convertToRegularPrice;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isEvcChanged) + MetricSchema$$ExternalSyntheticOutline1.m(this.convertToRegularPrice, Float.hashCode(this.adjustedVC) * 31, 31);
    }

    public final boolean isEvcChanged() {
        return this.isEvcChanged;
    }

    public String toString() {
        float f2 = this.adjustedVC;
        float f3 = this.convertToRegularPrice;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CubicBezierEasing$$ExternalSyntheticOutline0.m("EVCValue(adjustedVC=", f2, ", convertToRegularPrice=", f3, ", isEvcChanged="), this.isEvcChanged, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
