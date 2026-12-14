package com.amazon.rabbit.android.driversafety.hazardfeedback.models;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureSpecificData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardfeedback/models/FeatureSpecificData;", "", "countryCode", "", "marketplaceId", "hazardType", "stopsData", "", "Lcom/amazon/rabbit/android/driversafety/hazardfeedback/models/StopInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCountryCode", "()Ljava/lang/String;", "getMarketplaceId", "getHazardType", "getStopsData", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeatureSpecificData {
    private final String countryCode;
    private final String hazardType;
    private final String marketplaceId;
    private final List<StopInfo> stopsData;

    public FeatureSpecificData(String countryCode, String marketplaceId, String hazardType, List<StopInfo> stopsData) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(hazardType, "hazardType");
        Intrinsics.checkNotNullParameter(stopsData, "stopsData");
        this.countryCode = countryCode;
        this.marketplaceId = marketplaceId;
        this.hazardType = hazardType;
        this.stopsData = stopsData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeatureSpecificData copy$default(FeatureSpecificData featureSpecificData, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = featureSpecificData.countryCode;
        }
        if ((i2 & 2) != 0) {
            str2 = featureSpecificData.marketplaceId;
        }
        if ((i2 & 4) != 0) {
            str3 = featureSpecificData.hazardType;
        }
        if ((i2 & 8) != 0) {
            list = featureSpecificData.stopsData;
        }
        return featureSpecificData.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHazardType() {
        return this.hazardType;
    }

    public final List<StopInfo> component4() {
        return this.stopsData;
    }

    public final FeatureSpecificData copy(String countryCode, String marketplaceId, String hazardType, List<StopInfo> stopsData) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(hazardType, "hazardType");
        Intrinsics.checkNotNullParameter(stopsData, "stopsData");
        return new FeatureSpecificData(countryCode, marketplaceId, hazardType, stopsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureSpecificData)) {
            return false;
        }
        FeatureSpecificData featureSpecificData = (FeatureSpecificData) other;
        return Intrinsics.areEqual(this.countryCode, featureSpecificData.countryCode) && Intrinsics.areEqual(this.marketplaceId, featureSpecificData.marketplaceId) && Intrinsics.areEqual(this.hazardType, featureSpecificData.hazardType) && Intrinsics.areEqual(this.stopsData, featureSpecificData.stopsData);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getHazardType() {
        return this.hazardType;
    }

    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    public final List<StopInfo> getStopsData() {
        return this.stopsData;
    }

    public int hashCode() {
        return this.stopsData.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.countryCode.hashCode() * 31, 31, this.marketplaceId), 31, this.hazardType);
    }

    public String toString() {
        String str = this.countryCode;
        String str2 = this.marketplaceId;
        return Z$$ExternalSyntheticOutline0.m(this.hazardType, ", stopsData=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("FeatureSpecificData(countryCode=", str, ", marketplaceId=", str2, ", hazardType="), this.stopsData);
    }
}
