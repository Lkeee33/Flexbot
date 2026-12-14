package com.amazon.rabbit.android.data.feedback.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: BusinessHourMetadataTime.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataTime;", "", "hours", "", "minutes", "<init>", "(II)V", "getHours", "()I", "getMinutes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHourMetadataTime {
    public static final int $stable = 0;

    @SerializedName("hours")
    private final int hours;

    @SerializedName("minutes")
    private final int minutes;

    public BusinessHourMetadataTime(int i2, int i3) {
        this.hours = i2;
        this.minutes = i3;
    }

    public static /* synthetic */ BusinessHourMetadataTime copy$default(BusinessHourMetadataTime businessHourMetadataTime, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = businessHourMetadataTime.hours;
        }
        if ((i4 & 2) != 0) {
            i3 = businessHourMetadataTime.minutes;
        }
        return businessHourMetadataTime.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMinutes() {
        return this.minutes;
    }

    public final BusinessHourMetadataTime copy(int hours, int minutes) {
        return new BusinessHourMetadataTime(hours, minutes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHourMetadataTime)) {
            return false;
        }
        BusinessHourMetadataTime businessHourMetadataTime = (BusinessHourMetadataTime) other;
        return this.hours == businessHourMetadataTime.hours && this.minutes == businessHourMetadataTime.minutes;
    }

    public final int getHours() {
        return this.hours;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    public int hashCode() {
        return Integer.hashCode(this.minutes) + (Integer.hashCode(this.hours) * 31);
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("BusinessHourMetadataTime(hours=", this.hours, ", minutes=", this.minutes, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
