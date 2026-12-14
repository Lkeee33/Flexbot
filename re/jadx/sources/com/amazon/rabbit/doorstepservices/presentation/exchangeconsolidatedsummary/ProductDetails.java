package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.hermes.intl.Constants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ProductDetails;", "", "brand", "", "model", Constants.SENSITIVITY_VARIANT, "productCondition", "type", "displayType", "processor", "generation", MetricsConfigurationConstants.SIZE_KEY, "capacity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "getModel", "getVariant", "getProductCondition", "getType", "getDisplayType", "getProcessor", "getGeneration", "getSize", "getCapacity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProductDetails {
    private final String brand;
    private final String capacity;
    private final String displayType;
    private final String generation;
    private final String model;
    private final String processor;
    private final String productCondition;
    private final String size;
    private final String type;
    private final String variant;

    public ProductDetails() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public ProductDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.brand = str;
        this.model = str2;
        this.variant = str3;
        this.productCondition = str4;
        this.type = str5;
        this.displayType = str6;
        this.processor = str7;
        this.generation = str8;
        this.size = str9;
        this.capacity = str10;
    }

    public /* synthetic */ ProductDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? null : str9, (i2 & 512) != 0 ? null : str10);
    }

    public static /* synthetic */ ProductDetails copy$default(ProductDetails productDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = productDetails.brand;
        }
        if ((i2 & 2) != 0) {
            str2 = productDetails.model;
        }
        if ((i2 & 4) != 0) {
            str3 = productDetails.variant;
        }
        if ((i2 & 8) != 0) {
            str4 = productDetails.productCondition;
        }
        if ((i2 & 16) != 0) {
            str5 = productDetails.type;
        }
        if ((i2 & 32) != 0) {
            str6 = productDetails.displayType;
        }
        if ((i2 & 64) != 0) {
            str7 = productDetails.processor;
        }
        if ((i2 & 128) != 0) {
            str8 = productDetails.generation;
        }
        if ((i2 & 256) != 0) {
            str9 = productDetails.size;
        }
        if ((i2 & 512) != 0) {
            str10 = productDetails.capacity;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return productDetails.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCapacity() {
        return this.capacity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductCondition() {
        return this.productCondition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayType() {
        return this.displayType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProcessor() {
        return this.processor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGeneration() {
        return this.generation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    public final ProductDetails copy(String brand, String model, String variant, String productCondition, String type, String displayType, String processor, String generation, String size, String capacity) {
        return new ProductDetails(brand, model, variant, productCondition, type, displayType, processor, generation, size, capacity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetails)) {
            return false;
        }
        ProductDetails productDetails = (ProductDetails) other;
        return Intrinsics.areEqual(this.brand, productDetails.brand) && Intrinsics.areEqual(this.model, productDetails.model) && Intrinsics.areEqual(this.variant, productDetails.variant) && Intrinsics.areEqual(this.productCondition, productDetails.productCondition) && Intrinsics.areEqual(this.type, productDetails.type) && Intrinsics.areEqual(this.displayType, productDetails.displayType) && Intrinsics.areEqual(this.processor, productDetails.processor) && Intrinsics.areEqual(this.generation, productDetails.generation) && Intrinsics.areEqual(this.size, productDetails.size) && Intrinsics.areEqual(this.capacity, productDetails.capacity);
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getCapacity() {
        return this.capacity;
    }

    public final String getDisplayType() {
        return this.displayType;
    }

    public final String getGeneration() {
        return this.generation;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getProcessor() {
        return this.processor;
    }

    public final String getProductCondition() {
        return this.productCondition;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVariant() {
        return this.variant;
    }

    public int hashCode() {
        String str = this.brand;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.model;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.variant;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productCondition;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.type;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.displayType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.processor;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.generation;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.size;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.capacity;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        String str = this.brand;
        String str2 = this.model;
        String str3 = this.variant;
        String str4 = this.productCondition;
        String str5 = this.type;
        String str6 = this.displayType;
        String str7 = this.processor;
        String str8 = this.generation;
        String str9 = this.size;
        String str10 = this.capacity;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ProductDetails(brand=", str, ", model=", str2, ", variant=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", productCondition=", str4, ", type=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", displayType=", str6, ", processor=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", generation=", str8, ", size=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str9, ", capacity=", str10, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
