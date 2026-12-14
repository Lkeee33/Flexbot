package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderDetailsDocument.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jv\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\tHÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocument;", "", "snapshotTimestamp", "", "version", "", "driver", "Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;", "expectedNumberOfHelpers", "", "helpers", "", "pairedHelperHdsDirectedIds", "shortSessionCodePrefix", "weblabOption", "Lcom/amazon/helperdomainservice/messagebus/WeblabOption;", "(JLjava/lang/String;Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/amazon/helperdomainservice/messagebus/WeblabOption;)V", "getDriver", "()Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;", "getExpectedNumberOfHelpers", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHelpers", "()Ljava/util/List;", "getPairedHelperHdsDirectedIds", "getShortSessionCodePrefix", "()Ljava/lang/String;", "getSnapshotTimestamp", "()J", "getVersion", "getWeblabOption", "()Lcom/amazon/helperdomainservice/messagebus/WeblabOption;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JLjava/lang/String;Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/amazon/helperdomainservice/messagebus/WeblabOption;)Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocument;", "equals", "", "other", "hashCode", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ProviderDetailsDocument {
    private final ProviderDetails driver;
    private final Integer expectedNumberOfHelpers;
    private final List<ProviderDetails> helpers;
    private final List<String> pairedHelperHdsDirectedIds;
    private final String shortSessionCodePrefix;
    private final long snapshotTimestamp;
    private final String version;
    private final WeblabOption weblabOption;

    public ProviderDetailsDocument(long j2, String str) {
        this(j2, str, null, null, null, null, null, null, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC, null);
    }

    public ProviderDetailsDocument(long j2, String str, ProviderDetails providerDetails) {
        this(j2, str, providerDetails, null, null, null, null, null, 248, null);
    }

    public ProviderDetailsDocument(long j2, String str, ProviderDetails providerDetails, Integer num) {
        this(j2, str, providerDetails, num, null, null, null, null, 240, null);
    }

    public ProviderDetailsDocument(long j2, String str, ProviderDetails providerDetails, Integer num, List<ProviderDetails> list) {
        this(j2, str, providerDetails, num, list, null, null, null, 224, null);
    }

    public ProviderDetailsDocument(long j2, String str, ProviderDetails providerDetails, Integer num, List<ProviderDetails> list, List<String> list2) {
        this(j2, str, providerDetails, num, list, list2, null, null, 192, null);
    }

    public ProviderDetailsDocument(long j2, String str, ProviderDetails providerDetails, Integer num, List<ProviderDetails> list, List<String> list2, String str2) {
        this(j2, str, providerDetails, num, list, list2, str2, null, 128, null);
    }

    public ProviderDetailsDocument(long j2, String version, ProviderDetails providerDetails, Integer num, List<ProviderDetails> list, List<String> list2, String str, WeblabOption weblabOption) {
        Intrinsics.checkParameterIsNotNull(version, "version");
        this.snapshotTimestamp = j2;
        this.version = version;
        this.driver = providerDetails;
        this.expectedNumberOfHelpers = num;
        this.helpers = list;
        this.pairedHelperHdsDirectedIds = list2;
        this.shortSessionCodePrefix = str;
        this.weblabOption = weblabOption;
    }

    public /* synthetic */ ProviderDetailsDocument(long j2, String str, ProviderDetails providerDetails, Integer num, List list, List list2, String str2, WeblabOption weblabOption, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, str, (i2 & 4) != 0 ? null : providerDetails, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : list2, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? null : weblabOption);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProviderDetailsDocument copy$default(ProviderDetailsDocument providerDetailsDocument, long j2, String str, ProviderDetails providerDetails, Integer num, List list, List list2, String str2, WeblabOption weblabOption, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = providerDetailsDocument.snapshotTimestamp;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            str = providerDetailsDocument.version;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            providerDetails = providerDetailsDocument.driver;
        }
        ProviderDetails providerDetails2 = providerDetails;
        if ((i2 & 8) != 0) {
            num = providerDetailsDocument.expectedNumberOfHelpers;
        }
        return providerDetailsDocument.copy(j3, str3, providerDetails2, num, (i2 & 16) != 0 ? providerDetailsDocument.helpers : list, (i2 & 32) != 0 ? providerDetailsDocument.pairedHelperHdsDirectedIds : list2, (i2 & 64) != 0 ? providerDetailsDocument.shortSessionCodePrefix : str2, (i2 & 128) != 0 ? providerDetailsDocument.weblabOption : weblabOption);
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
    public final ProviderDetails getDriver() {
        return this.driver;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getExpectedNumberOfHelpers() {
        return this.expectedNumberOfHelpers;
    }

    public final List<ProviderDetails> component5() {
        return this.helpers;
    }

    public final List<String> component6() {
        return this.pairedHelperHdsDirectedIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShortSessionCodePrefix() {
        return this.shortSessionCodePrefix;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final WeblabOption getWeblabOption() {
        return this.weblabOption;
    }

    public final ProviderDetailsDocument copy(long snapshotTimestamp, String version, ProviderDetails driver, Integer expectedNumberOfHelpers, List<ProviderDetails> helpers, List<String> pairedHelperHdsDirectedIds, String shortSessionCodePrefix, WeblabOption weblabOption) {
        Intrinsics.checkParameterIsNotNull(version, "version");
        return new ProviderDetailsDocument(snapshotTimestamp, version, driver, expectedNumberOfHelpers, helpers, pairedHelperHdsDirectedIds, shortSessionCodePrefix, weblabOption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderDetailsDocument)) {
            return false;
        }
        ProviderDetailsDocument providerDetailsDocument = (ProviderDetailsDocument) other;
        return this.snapshotTimestamp == providerDetailsDocument.snapshotTimestamp && Intrinsics.areEqual(this.version, providerDetailsDocument.version) && Intrinsics.areEqual(this.driver, providerDetailsDocument.driver) && Intrinsics.areEqual(this.expectedNumberOfHelpers, providerDetailsDocument.expectedNumberOfHelpers) && Intrinsics.areEqual(this.helpers, providerDetailsDocument.helpers) && Intrinsics.areEqual(this.pairedHelperHdsDirectedIds, providerDetailsDocument.pairedHelperHdsDirectedIds) && Intrinsics.areEqual(this.shortSessionCodePrefix, providerDetailsDocument.shortSessionCodePrefix) && Intrinsics.areEqual(this.weblabOption, providerDetailsDocument.weblabOption);
    }

    public final ProviderDetails getDriver() {
        return this.driver;
    }

    public final Integer getExpectedNumberOfHelpers() {
        return this.expectedNumberOfHelpers;
    }

    public final List<ProviderDetails> getHelpers() {
        return this.helpers;
    }

    public final List<String> getPairedHelperHdsDirectedIds() {
        return this.pairedHelperHdsDirectedIds;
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

    public final WeblabOption getWeblabOption() {
        return this.weblabOption;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.snapshotTimestamp) * 31;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        ProviderDetails providerDetails = this.driver;
        int iHashCode3 = (iHashCode2 + (providerDetails != null ? providerDetails.hashCode() : 0)) * 31;
        Integer num = this.expectedNumberOfHelpers;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        List<ProviderDetails> list = this.helpers;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.pairedHelperHdsDirectedIds;
        int iHashCode6 = (iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str2 = this.shortSessionCodePrefix;
        int iHashCode7 = (iHashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31;
        WeblabOption weblabOption = this.weblabOption;
        return iHashCode7 + (weblabOption != null ? weblabOption.hashCode() : 0);
    }

    public String toString() {
        return "ProviderDetailsDocument(snapshotTimestamp=" + this.snapshotTimestamp + ", version=" + this.version + ", driver=" + this.driver + ", expectedNumberOfHelpers=" + this.expectedNumberOfHelpers + ", helpers=" + this.helpers + ", pairedHelperHdsDirectedIds=" + this.pairedHelperHdsDirectedIds + ", shortSessionCodePrefix=" + this.shortSessionCodePrefix + ", weblabOption=" + this.weblabOption + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
