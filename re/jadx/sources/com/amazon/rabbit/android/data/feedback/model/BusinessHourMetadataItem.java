package com.amazon.rabbit.android.data.feedback.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHourMetadataItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataItem;", "", "dayOfWeek", "Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataDay;", "status", "Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataStatus;", Extras.INSTANT_OFFER_START_TIME, "Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataTime;", "endTime", "<init>", "(Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataDay;Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataStatus;Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataTime;Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataTime;)V", "getDayOfWeek", "()Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataDay;", "getStatus", "()Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataStatus;", "getStartTime", "()Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataTime;", "getEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHourMetadataItem {
    public static final int $stable = 0;

    @SerializedName("dayOfWeek")
    private final BusinessHourMetadataDay dayOfWeek;

    @SerializedName("endTime")
    private final BusinessHourMetadataTime endTime;

    @SerializedName(Extras.INSTANT_OFFER_START_TIME)
    private final BusinessHourMetadataTime startTime;

    @SerializedName("status")
    private final BusinessHourMetadataStatus status;

    public BusinessHourMetadataItem(BusinessHourMetadataDay dayOfWeek, BusinessHourMetadataStatus status, BusinessHourMetadataTime businessHourMetadataTime, BusinessHourMetadataTime businessHourMetadataTime2) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Intrinsics.checkNotNullParameter(status, "status");
        this.dayOfWeek = dayOfWeek;
        this.status = status;
        this.startTime = businessHourMetadataTime;
        this.endTime = businessHourMetadataTime2;
    }

    public static /* synthetic */ BusinessHourMetadataItem copy$default(BusinessHourMetadataItem businessHourMetadataItem, BusinessHourMetadataDay businessHourMetadataDay, BusinessHourMetadataStatus businessHourMetadataStatus, BusinessHourMetadataTime businessHourMetadataTime, BusinessHourMetadataTime businessHourMetadataTime2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            businessHourMetadataDay = businessHourMetadataItem.dayOfWeek;
        }
        if ((i2 & 2) != 0) {
            businessHourMetadataStatus = businessHourMetadataItem.status;
        }
        if ((i2 & 4) != 0) {
            businessHourMetadataTime = businessHourMetadataItem.startTime;
        }
        if ((i2 & 8) != 0) {
            businessHourMetadataTime2 = businessHourMetadataItem.endTime;
        }
        return businessHourMetadataItem.copy(businessHourMetadataDay, businessHourMetadataStatus, businessHourMetadataTime, businessHourMetadataTime2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BusinessHourMetadataDay getDayOfWeek() {
        return this.dayOfWeek;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BusinessHourMetadataStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BusinessHourMetadataTime getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BusinessHourMetadataTime getEndTime() {
        return this.endTime;
    }

    public final BusinessHourMetadataItem copy(BusinessHourMetadataDay dayOfWeek, BusinessHourMetadataStatus status, BusinessHourMetadataTime startTime, BusinessHourMetadataTime endTime) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Intrinsics.checkNotNullParameter(status, "status");
        return new BusinessHourMetadataItem(dayOfWeek, status, startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHourMetadataItem)) {
            return false;
        }
        BusinessHourMetadataItem businessHourMetadataItem = (BusinessHourMetadataItem) other;
        return this.dayOfWeek == businessHourMetadataItem.dayOfWeek && this.status == businessHourMetadataItem.status && Intrinsics.areEqual(this.startTime, businessHourMetadataItem.startTime) && Intrinsics.areEqual(this.endTime, businessHourMetadataItem.endTime);
    }

    public final BusinessHourMetadataDay getDayOfWeek() {
        return this.dayOfWeek;
    }

    public final BusinessHourMetadataTime getEndTime() {
        return this.endTime;
    }

    public final BusinessHourMetadataTime getStartTime() {
        return this.startTime;
    }

    public final BusinessHourMetadataStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = (this.status.hashCode() + (this.dayOfWeek.hashCode() * 31)) * 31;
        BusinessHourMetadataTime businessHourMetadataTime = this.startTime;
        int iHashCode2 = (iHashCode + (businessHourMetadataTime == null ? 0 : businessHourMetadataTime.hashCode())) * 31;
        BusinessHourMetadataTime businessHourMetadataTime2 = this.endTime;
        return iHashCode2 + (businessHourMetadataTime2 != null ? businessHourMetadataTime2.hashCode() : 0);
    }

    public String toString() {
        return "BusinessHourMetadataItem(dayOfWeek=" + this.dayOfWeek + ", status=" + this.status + ", startTime=" + this.startTime + ", endTime=" + this.endTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
