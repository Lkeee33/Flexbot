package com.amazon.flex.scheduling.data.offer.model;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline3;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferGroupMetadata.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003Je\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OfferGroupMetadata;", "", "id", "", "status", "Lcom/amazon/flex/scheduling/data/offer/model/GroupStatus;", "openFromTime", "", "closedUntilTime", "timeZoneId", "availableRequestCount", "", "totalRequestCount", "submittedRequestCount", "offersDateRange", "Lcom/amazon/flex/scheduling/data/offer/model/DateRange;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/data/offer/model/GroupStatus;JJLjava/lang/String;IIILcom/amazon/flex/scheduling/data/offer/model/DateRange;)V", "getId", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/flex/scheduling/data/offer/model/GroupStatus;", "getOpenFromTime", "()J", "getClosedUntilTime", "getTimeZoneId", "getAvailableRequestCount", "()I", "getTotalRequestCount", "getSubmittedRequestCount", "getOffersDateRange", "()Lcom/amazon/flex/scheduling/data/offer/model/DateRange;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfferGroupMetadata {
    public static final int $stable = 0;
    private final int availableRequestCount;
    private final long closedUntilTime;
    private final String id;
    private final DateRange offersDateRange;
    private final long openFromTime;
    private final GroupStatus status;
    private final int submittedRequestCount;
    private final String timeZoneId;
    private final int totalRequestCount;

    public OfferGroupMetadata(String id, GroupStatus status, long j2, long j3, String str, int i2, int i3, int i4, DateRange offersDateRange) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(offersDateRange, "offersDateRange");
        this.id = id;
        this.status = status;
        this.openFromTime = j2;
        this.closedUntilTime = j3;
        this.timeZoneId = str;
        this.availableRequestCount = i2;
        this.totalRequestCount = i3;
        this.submittedRequestCount = i4;
        this.offersDateRange = offersDateRange;
    }

    public /* synthetic */ OfferGroupMetadata(String str, GroupStatus groupStatus, long j2, long j3, String str2, int i2, int i3, int i4, DateRange dateRange, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "default" : str, groupStatus, j2, j3, str2, i2, i3, i4, dateRange);
    }

    public static /* synthetic */ OfferGroupMetadata copy$default(OfferGroupMetadata offerGroupMetadata, String str, GroupStatus groupStatus, long j2, long j3, String str2, int i2, int i3, int i4, DateRange dateRange, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = offerGroupMetadata.id;
        }
        if ((i5 & 2) != 0) {
            groupStatus = offerGroupMetadata.status;
        }
        if ((i5 & 4) != 0) {
            j2 = offerGroupMetadata.openFromTime;
        }
        if ((i5 & 8) != 0) {
            j3 = offerGroupMetadata.closedUntilTime;
        }
        if ((i5 & 16) != 0) {
            str2 = offerGroupMetadata.timeZoneId;
        }
        if ((i5 & 32) != 0) {
            i2 = offerGroupMetadata.availableRequestCount;
        }
        if ((i5 & 64) != 0) {
            i3 = offerGroupMetadata.totalRequestCount;
        }
        if ((i5 & 128) != 0) {
            i4 = offerGroupMetadata.submittedRequestCount;
        }
        if ((i5 & 256) != 0) {
            dateRange = offerGroupMetadata.offersDateRange;
        }
        DateRange dateRange2 = dateRange;
        int i6 = i3;
        String str3 = str2;
        long j4 = j3;
        long j5 = j2;
        return offerGroupMetadata.copy(str, groupStatus, j5, j4, str3, i2, i6, i4, dateRange2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GroupStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getOpenFromTime() {
        return this.openFromTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getClosedUntilTime() {
        return this.closedUntilTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTimeZoneId() {
        return this.timeZoneId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAvailableRequestCount() {
        return this.availableRequestCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTotalRequestCount() {
        return this.totalRequestCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSubmittedRequestCount() {
        return this.submittedRequestCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DateRange getOffersDateRange() {
        return this.offersDateRange;
    }

    public final OfferGroupMetadata copy(String id, GroupStatus status, long openFromTime, long closedUntilTime, String timeZoneId, int availableRequestCount, int totalRequestCount, int submittedRequestCount, DateRange offersDateRange) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(offersDateRange, "offersDateRange");
        return new OfferGroupMetadata(id, status, openFromTime, closedUntilTime, timeZoneId, availableRequestCount, totalRequestCount, submittedRequestCount, offersDateRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferGroupMetadata)) {
            return false;
        }
        OfferGroupMetadata offerGroupMetadata = (OfferGroupMetadata) other;
        return Intrinsics.areEqual(this.id, offerGroupMetadata.id) && this.status == offerGroupMetadata.status && this.openFromTime == offerGroupMetadata.openFromTime && this.closedUntilTime == offerGroupMetadata.closedUntilTime && Intrinsics.areEqual(this.timeZoneId, offerGroupMetadata.timeZoneId) && this.availableRequestCount == offerGroupMetadata.availableRequestCount && this.totalRequestCount == offerGroupMetadata.totalRequestCount && this.submittedRequestCount == offerGroupMetadata.submittedRequestCount && Intrinsics.areEqual(this.offersDateRange, offerGroupMetadata.offersDateRange);
    }

    public final int getAvailableRequestCount() {
        return this.availableRequestCount;
    }

    public final long getClosedUntilTime() {
        return this.closedUntilTime;
    }

    public final String getId() {
        return this.id;
    }

    public final DateRange getOffersDateRange() {
        return this.offersDateRange;
    }

    public final long getOpenFromTime() {
        return this.openFromTime;
    }

    public final GroupStatus getStatus() {
        return this.status;
    }

    public final int getSubmittedRequestCount() {
        return this.submittedRequestCount;
    }

    public final String getTimeZoneId() {
        return this.timeZoneId;
    }

    public final int getTotalRequestCount() {
        return this.totalRequestCount;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m((this.status.hashCode() + (this.id.hashCode() * 31)) * 31, 31, this.openFromTime), 31, this.closedUntilTime);
        String str = this.timeZoneId;
        return this.offersDateRange.hashCode() + F$$ExternalSyntheticOutline0.m(this.submittedRequestCount, F$$ExternalSyntheticOutline0.m(this.totalRequestCount, F$$ExternalSyntheticOutline0.m(this.availableRequestCount, (iM + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
    }

    public String toString() {
        String str = this.id;
        GroupStatus groupStatus = this.status;
        long j2 = this.openFromTime;
        long j3 = this.closedUntilTime;
        String str2 = this.timeZoneId;
        int i2 = this.availableRequestCount;
        int i3 = this.totalRequestCount;
        int i4 = this.submittedRequestCount;
        DateRange dateRange = this.offersDateRange;
        StringBuilder sb = new StringBuilder("OfferGroupMetadata(id=");
        sb.append(str);
        sb.append(", status=");
        sb.append(groupStatus);
        sb.append(", openFromTime=");
        sb.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", closedUntilTime=", ", timeZoneId=", sb);
        F$$ExternalSyntheticOutline3.m(i2, str2, ", availableRequestCount=", ", totalRequestCount=", sb);
        MetricSchema$$ExternalSyntheticOutline1.m(i3, i4, ", submittedRequestCount=", ", offersDateRange=", sb);
        sb.append(dateRange);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
