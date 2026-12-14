package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderDetailsDocumentV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tHÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J^\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006&"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocumentV2;", "", "snapshotTimestamp", "", "version", "", "expectedNumberOfRoutePartners", "", "pairedRoutePartnerHdsDirectedIds", "", "routeAssignments", "Lcom/amazon/helperdomainservice/messagebus/RouteAssignmentDetails;", "shortSessionCodePrefix", "(JLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getExpectedNumberOfRoutePartners", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPairedRoutePartnerHdsDirectedIds", "()Ljava/util/List;", "getRouteAssignments", "getShortSessionCodePrefix", "()Ljava/lang/String;", "getSnapshotTimestamp", "()J", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocumentV2;", "equals", "", "other", "hashCode", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ProviderDetailsDocumentV2 {
    private final Integer expectedNumberOfRoutePartners;
    private final List<String> pairedRoutePartnerHdsDirectedIds;
    private final List<RouteAssignmentDetails> routeAssignments;
    private final String shortSessionCodePrefix;
    private final long snapshotTimestamp;
    private final String version;

    public ProviderDetailsDocumentV2(long j2, String str) {
        this(j2, str, null, null, null, null, 60, null);
    }

    public ProviderDetailsDocumentV2(long j2, String str, Integer num) {
        this(j2, str, num, null, null, null, 56, null);
    }

    public ProviderDetailsDocumentV2(long j2, String str, Integer num, List<String> list) {
        this(j2, str, num, list, null, null, 48, null);
    }

    public ProviderDetailsDocumentV2(long j2, String str, Integer num, List<String> list, List<RouteAssignmentDetails> list2) {
        this(j2, str, num, list, list2, null, 32, null);
    }

    public ProviderDetailsDocumentV2(long j2, String version, Integer num, List<String> list, List<RouteAssignmentDetails> list2, String str) {
        Intrinsics.checkParameterIsNotNull(version, "version");
        this.snapshotTimestamp = j2;
        this.version = version;
        this.expectedNumberOfRoutePartners = num;
        this.pairedRoutePartnerHdsDirectedIds = list;
        this.routeAssignments = list2;
        this.shortSessionCodePrefix = str;
    }

    public /* synthetic */ ProviderDetailsDocumentV2(long j2, String str, Integer num, List list, List list2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, str, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : list2, (i2 & 32) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProviderDetailsDocumentV2 copy$default(ProviderDetailsDocumentV2 providerDetailsDocumentV2, long j2, String str, Integer num, List list, List list2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = providerDetailsDocumentV2.snapshotTimestamp;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            str = providerDetailsDocumentV2.version;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            num = providerDetailsDocumentV2.expectedNumberOfRoutePartners;
        }
        Integer num2 = num;
        if ((i2 & 8) != 0) {
            list = providerDetailsDocumentV2.pairedRoutePartnerHdsDirectedIds;
        }
        List list3 = list;
        if ((i2 & 16) != 0) {
            list2 = providerDetailsDocumentV2.routeAssignments;
        }
        List list4 = list2;
        if ((i2 & 32) != 0) {
            str2 = providerDetailsDocumentV2.shortSessionCodePrefix;
        }
        return providerDetailsDocumentV2.copy(j3, str3, num2, list3, list4, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSnapshotTimestamp() {
        return this.snapshotTimestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getExpectedNumberOfRoutePartners() {
        return this.expectedNumberOfRoutePartners;
    }

    public final List<String> component4() {
        return this.pairedRoutePartnerHdsDirectedIds;
    }

    public final List<RouteAssignmentDetails> component5() {
        return this.routeAssignments;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShortSessionCodePrefix() {
        return this.shortSessionCodePrefix;
    }

    public final ProviderDetailsDocumentV2 copy(long snapshotTimestamp, String version, Integer expectedNumberOfRoutePartners, List<String> pairedRoutePartnerHdsDirectedIds, List<RouteAssignmentDetails> routeAssignments, String shortSessionCodePrefix) {
        Intrinsics.checkParameterIsNotNull(version, "version");
        return new ProviderDetailsDocumentV2(snapshotTimestamp, version, expectedNumberOfRoutePartners, pairedRoutePartnerHdsDirectedIds, routeAssignments, shortSessionCodePrefix);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderDetailsDocumentV2)) {
            return false;
        }
        ProviderDetailsDocumentV2 providerDetailsDocumentV2 = (ProviderDetailsDocumentV2) other;
        return this.snapshotTimestamp == providerDetailsDocumentV2.snapshotTimestamp && Intrinsics.areEqual(this.version, providerDetailsDocumentV2.version) && Intrinsics.areEqual(this.expectedNumberOfRoutePartners, providerDetailsDocumentV2.expectedNumberOfRoutePartners) && Intrinsics.areEqual(this.pairedRoutePartnerHdsDirectedIds, providerDetailsDocumentV2.pairedRoutePartnerHdsDirectedIds) && Intrinsics.areEqual(this.routeAssignments, providerDetailsDocumentV2.routeAssignments) && Intrinsics.areEqual(this.shortSessionCodePrefix, providerDetailsDocumentV2.shortSessionCodePrefix);
    }

    public final Integer getExpectedNumberOfRoutePartners() {
        return this.expectedNumberOfRoutePartners;
    }

    public final List<String> getPairedRoutePartnerHdsDirectedIds() {
        return this.pairedRoutePartnerHdsDirectedIds;
    }

    public final List<RouteAssignmentDetails> getRouteAssignments() {
        return this.routeAssignments;
    }

    public final String getShortSessionCodePrefix() {
        return this.shortSessionCodePrefix;
    }

    public final long getSnapshotTimestamp() {
        return this.snapshotTimestamp;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.snapshotTimestamp) * 31;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.expectedNumberOfRoutePartners;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        List<String> list = this.pairedRoutePartnerHdsDirectedIds;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        List<RouteAssignmentDetails> list2 = this.routeAssignments;
        int iHashCode5 = (iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str2 = this.shortSessionCodePrefix;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ProviderDetailsDocumentV2(snapshotTimestamp=");
        sb.append(this.snapshotTimestamp);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", expectedNumberOfRoutePartners=");
        sb.append(this.expectedNumberOfRoutePartners);
        sb.append(", pairedRoutePartnerHdsDirectedIds=");
        sb.append(this.pairedRoutePartnerHdsDirectedIds);
        sb.append(", routeAssignments=");
        sb.append(this.routeAssignments);
        sb.append(", shortSessionCodePrefix=");
        return G$$ExternalSyntheticOutline0.m(sb, this.shortSessionCodePrefix, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
