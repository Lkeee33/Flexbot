package com.amazon.flex.scheduling.offers.requestoffers.data;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.offer.commonmodel.OfferGroupStatus;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.offers.offerdetails.presentation.configuration.OfferDetailsViewConfiguration;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferGroupModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\n\u0010&\u001a\u00020\u0003H\u0096\u0080\u0004J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\u0015\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\u0081\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0001J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u000eHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00066"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/data/OfferGroupModel;", "", "offerGroupId", "", "offers", "", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "status", "Lcom/amazon/flex/offer/commonmodel/OfferGroupStatus;", "openFromTime", "", "closedUntilTime", "timeZoneId", "availableRequestCount", "", "totalRequestCount", "submittedRequestCount", "offerDetailsViewConfigurations", "", "Lcom/amazon/flex/scheduling/offers/offerdetails/presentation/configuration/OfferDetailsViewConfiguration;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/flex/offer/commonmodel/OfferGroupStatus;JJLjava/lang/String;IIILjava/util/Map;)V", "getOfferGroupId", "()Ljava/lang/String;", "getOffers", "()Ljava/util/List;", "getStatus", "()Lcom/amazon/flex/offer/commonmodel/OfferGroupStatus;", "getOpenFromTime", "()J", "getClosedUntilTime", "getTimeZoneId", "getAvailableRequestCount", "()I", "getTotalRequestCount", "getSubmittedRequestCount", "getOfferDetailsViewConfigurations", "()Ljava/util/Map;", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfferGroupModel {
    public static final int $stable = 8;
    private final int availableRequestCount;
    private final long closedUntilTime;
    private final Map<String, OfferDetailsViewConfiguration> offerDetailsViewConfigurations;
    private final String offerGroupId;
    private final List<Offer> offers;
    private final long openFromTime;
    private final OfferGroupStatus status;
    private final int submittedRequestCount;
    private final String timeZoneId;
    private final int totalRequestCount;

    /* JADX WARN: Multi-variable type inference failed */
    public OfferGroupModel(String str, List<Offer> offers, OfferGroupStatus status, long j2, long j3, String timeZoneId, int i2, int i3, int i4, Map<String, ? extends OfferDetailsViewConfiguration> offerDetailsViewConfigurations) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(timeZoneId, "timeZoneId");
        Intrinsics.checkNotNullParameter(offerDetailsViewConfigurations, "offerDetailsViewConfigurations");
        this.offerGroupId = str;
        this.offers = offers;
        this.status = status;
        this.openFromTime = j2;
        this.closedUntilTime = j3;
        this.timeZoneId = timeZoneId;
        this.availableRequestCount = i2;
        this.totalRequestCount = i3;
        this.submittedRequestCount = i4;
        this.offerDetailsViewConfigurations = offerDetailsViewConfigurations;
    }

    public /* synthetic */ OfferGroupModel(String str, List list, OfferGroupStatus offerGroupStatus, long j2, long j3, String str2, int i2, int i3, int i4, Map map, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, offerGroupStatus, j2, j3, str2, i2, i3, i4, (i5 & 512) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferGroupModel copy$default(OfferGroupModel offerGroupModel, String str, List list, OfferGroupStatus offerGroupStatus, long j2, long j3, String str2, int i2, int i3, int i4, Map map, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = offerGroupModel.offerGroupId;
        }
        if ((i5 & 2) != 0) {
            list = offerGroupModel.offers;
        }
        if ((i5 & 4) != 0) {
            offerGroupStatus = offerGroupModel.status;
        }
        if ((i5 & 8) != 0) {
            j2 = offerGroupModel.openFromTime;
        }
        if ((i5 & 16) != 0) {
            j3 = offerGroupModel.closedUntilTime;
        }
        if ((i5 & 32) != 0) {
            str2 = offerGroupModel.timeZoneId;
        }
        if ((i5 & 64) != 0) {
            i2 = offerGroupModel.availableRequestCount;
        }
        if ((i5 & 128) != 0) {
            i3 = offerGroupModel.totalRequestCount;
        }
        if ((i5 & 256) != 0) {
            i4 = offerGroupModel.submittedRequestCount;
        }
        if ((i5 & 512) != 0) {
            map = offerGroupModel.offerDetailsViewConfigurations;
        }
        Map map2 = map;
        int i6 = i3;
        String str3 = str2;
        long j4 = j3;
        long j5 = j2;
        OfferGroupStatus offerGroupStatus2 = offerGroupStatus;
        return offerGroupModel.copy(str, list, offerGroupStatus2, j5, j4, str3, i2, i6, i4, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferGroupId() {
        return this.offerGroupId;
    }

    public final Map<String, OfferDetailsViewConfiguration> component10() {
        return this.offerDetailsViewConfigurations;
    }

    public final List<Offer> component2() {
        return this.offers;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OfferGroupStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getOpenFromTime() {
        return this.openFromTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getClosedUntilTime() {
        return this.closedUntilTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTimeZoneId() {
        return this.timeZoneId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAvailableRequestCount() {
        return this.availableRequestCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getTotalRequestCount() {
        return this.totalRequestCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSubmittedRequestCount() {
        return this.submittedRequestCount;
    }

    public final OfferGroupModel copy(String offerGroupId, List<Offer> offers, OfferGroupStatus status, long openFromTime, long closedUntilTime, String timeZoneId, int availableRequestCount, int totalRequestCount, int submittedRequestCount, Map<String, ? extends OfferDetailsViewConfiguration> offerDetailsViewConfigurations) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(timeZoneId, "timeZoneId");
        Intrinsics.checkNotNullParameter(offerDetailsViewConfigurations, "offerDetailsViewConfigurations");
        return new OfferGroupModel(offerGroupId, offers, status, openFromTime, closedUntilTime, timeZoneId, availableRequestCount, totalRequestCount, submittedRequestCount, offerDetailsViewConfigurations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferGroupModel)) {
            return false;
        }
        OfferGroupModel offerGroupModel = (OfferGroupModel) other;
        return Intrinsics.areEqual(this.offerGroupId, offerGroupModel.offerGroupId) && Intrinsics.areEqual(this.offers, offerGroupModel.offers) && this.status == offerGroupModel.status && this.openFromTime == offerGroupModel.openFromTime && this.closedUntilTime == offerGroupModel.closedUntilTime && Intrinsics.areEqual(this.timeZoneId, offerGroupModel.timeZoneId) && this.availableRequestCount == offerGroupModel.availableRequestCount && this.totalRequestCount == offerGroupModel.totalRequestCount && this.submittedRequestCount == offerGroupModel.submittedRequestCount && Intrinsics.areEqual(this.offerDetailsViewConfigurations, offerGroupModel.offerDetailsViewConfigurations);
    }

    public final int getAvailableRequestCount() {
        return this.availableRequestCount;
    }

    public final long getClosedUntilTime() {
        return this.closedUntilTime;
    }

    public final Map<String, OfferDetailsViewConfiguration> getOfferDetailsViewConfigurations() {
        return this.offerDetailsViewConfigurations;
    }

    public final String getOfferGroupId() {
        return this.offerGroupId;
    }

    public final List<Offer> getOffers() {
        return this.offers;
    }

    public final long getOpenFromTime() {
        return this.openFromTime;
    }

    public final OfferGroupStatus getStatus() {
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
        String str = this.offerGroupId;
        return this.offerDetailsViewConfigurations.hashCode() + F$$ExternalSyntheticOutline0.m(this.submittedRequestCount, F$$ExternalSyntheticOutline0.m(this.totalRequestCount, F$$ExternalSyntheticOutline0.m(this.availableRequestCount, c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m((this.status.hashCode() + B$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.offers)) * 31, 31, this.openFromTime), 31, this.closedUntilTime), 31, this.timeZoneId), 31), 31), 31);
    }

    public String toString() {
        return "OfferGroup(offerCount:" + this.offers.size() + ", status:" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
