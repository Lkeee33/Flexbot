package com.amazon.maps.engagement.model.places;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHours.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/maps/engagement/model/places/ServiceBusinessHours;", "", FSMConstants.SNOW_APP_HOST, "", "openHoursAsInt", "", "closeHoursAsInt", "<init>", "(ZLjava/lang/Integer;Ljava/lang/Integer;)V", "getOpen", "()Z", "getOpenHoursAsInt", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCloseHoursAsInt", "component1", "component2", "component3", "copy", "(ZLjava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/maps/engagement/model/places/ServiceBusinessHours;", "equals", "other", "hashCode", "toString", "", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceBusinessHours {
    private final Integer closeHoursAsInt;
    private final boolean open;
    private final Integer openHoursAsInt;

    public ServiceBusinessHours(boolean z2, Integer num, Integer num2) {
        this.open = z2;
        this.openHoursAsInt = num;
        this.closeHoursAsInt = num2;
    }

    public static /* synthetic */ ServiceBusinessHours copy$default(ServiceBusinessHours serviceBusinessHours, boolean z2, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = serviceBusinessHours.open;
        }
        if ((i2 & 2) != 0) {
            num = serviceBusinessHours.openHoursAsInt;
        }
        if ((i2 & 4) != 0) {
            num2 = serviceBusinessHours.closeHoursAsInt;
        }
        return serviceBusinessHours.copy(z2, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getOpenHoursAsInt() {
        return this.openHoursAsInt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCloseHoursAsInt() {
        return this.closeHoursAsInt;
    }

    public final ServiceBusinessHours copy(boolean open, Integer openHoursAsInt, Integer closeHoursAsInt) {
        return new ServiceBusinessHours(open, openHoursAsInt, closeHoursAsInt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceBusinessHours)) {
            return false;
        }
        ServiceBusinessHours serviceBusinessHours = (ServiceBusinessHours) other;
        return this.open == serviceBusinessHours.open && Intrinsics.areEqual(this.openHoursAsInt, serviceBusinessHours.openHoursAsInt) && Intrinsics.areEqual(this.closeHoursAsInt, serviceBusinessHours.closeHoursAsInt);
    }

    public final Integer getCloseHoursAsInt() {
        return this.closeHoursAsInt;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final Integer getOpenHoursAsInt() {
        return this.openHoursAsInt;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.open) * 31;
        Integer num = this.openHoursAsInt;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.closeHoursAsInt;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        boolean z2 = this.open;
        Integer num = this.openHoursAsInt;
        Integer num2 = this.closeHoursAsInt;
        StringBuilder sb = new StringBuilder("ServiceBusinessHours(open=");
        sb.append(z2);
        sb.append(", openHoursAsInt=");
        sb.append(num);
        sb.append(", closeHoursAsInt=");
        return Transition$$ExternalSyntheticLambda2.m(sb, num2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
