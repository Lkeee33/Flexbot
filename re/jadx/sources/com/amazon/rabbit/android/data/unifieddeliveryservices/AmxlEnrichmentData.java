package com.amazon.rabbit.android.data.unifieddeliveryservices;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AmxlEnrichmentData.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/AmxlEnrichmentData;", "", "productDescription", "", "productType", "isFreeReplacementFlagAsString", "isHighValueFlagAsString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductDescription", "()Ljava/lang/String;", "getProductType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AmxlEnrichmentData {
    private final String isFreeReplacementFlagAsString;
    private final String isHighValueFlagAsString;
    private final String productDescription;
    private final String productType;

    public AmxlEnrichmentData() {
        this(null, null, null, null, 15, null);
    }

    public AmxlEnrichmentData(String str, String str2, String str3, String str4) {
        this.productDescription = str;
        this.productType = str2;
        this.isFreeReplacementFlagAsString = str3;
        this.isHighValueFlagAsString = str4;
    }

    public /* synthetic */ AmxlEnrichmentData(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ AmxlEnrichmentData copy$default(AmxlEnrichmentData amxlEnrichmentData, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = amxlEnrichmentData.productDescription;
        }
        if ((i2 & 2) != 0) {
            str2 = amxlEnrichmentData.productType;
        }
        if ((i2 & 4) != 0) {
            str3 = amxlEnrichmentData.isFreeReplacementFlagAsString;
        }
        if ((i2 & 8) != 0) {
            str4 = amxlEnrichmentData.isHighValueFlagAsString;
        }
        return amxlEnrichmentData.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIsFreeReplacementFlagAsString() {
        return this.isFreeReplacementFlagAsString;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIsHighValueFlagAsString() {
        return this.isHighValueFlagAsString;
    }

    public final AmxlEnrichmentData copy(String productDescription, String productType, String isFreeReplacementFlagAsString, String isHighValueFlagAsString) {
        return new AmxlEnrichmentData(productDescription, productType, isFreeReplacementFlagAsString, isHighValueFlagAsString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmxlEnrichmentData)) {
            return false;
        }
        AmxlEnrichmentData amxlEnrichmentData = (AmxlEnrichmentData) other;
        return Intrinsics.areEqual(this.productDescription, amxlEnrichmentData.productDescription) && Intrinsics.areEqual(this.productType, amxlEnrichmentData.productType) && Intrinsics.areEqual(this.isFreeReplacementFlagAsString, amxlEnrichmentData.isFreeReplacementFlagAsString) && Intrinsics.areEqual(this.isHighValueFlagAsString, amxlEnrichmentData.isHighValueFlagAsString);
    }

    public final String getProductDescription() {
        return this.productDescription;
    }

    public final String getProductType() {
        return this.productType;
    }

    public int hashCode() {
        String str = this.productDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.isFreeReplacementFlagAsString;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.isHighValueFlagAsString;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String isFreeReplacementFlagAsString() {
        return this.isFreeReplacementFlagAsString;
    }

    public final String isHighValueFlagAsString() {
        return this.isHighValueFlagAsString;
    }

    public String toString() {
        String str = this.productDescription;
        String str2 = this.productType;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AmxlEnrichmentData(productDescription=", str, ", productType=", str2, ", isFreeReplacementFlagAsString="), this.isFreeReplacementFlagAsString, ", isHighValueFlagAsString=", this.isHighValueFlagAsString, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
