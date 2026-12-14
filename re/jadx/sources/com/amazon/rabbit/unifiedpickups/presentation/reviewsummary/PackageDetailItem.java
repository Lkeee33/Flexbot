package com.amazon.rabbit.unifiedpickups.presentation.reviewsummary;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewSummaryRows.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"H\u0016J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003Jz\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00062"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/PackageDetailItem;", "Lcom/amazon/treeadapter/TreeNodeValue;", "index", "", "returnLabelTitle", "", "returnLabelValue", "trackingId", "productDescription", "productDimensions", "productWeight", "productQuantity", "productImageUrl", "showDivider", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Z)V", "getIndex", "()I", "getReturnLabelTitle", "()Ljava/lang/String;", "getReturnLabelValue", "getTrackingId", "getProductDescription", "getProductDimensions", "getProductWeight", "getProductQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProductImageUrl", "getShowDivider", "()Z", "isSameItemAs", "other", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/PackageDetailItem;", "equals", "hashCode", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageDetailItem implements TreeNodeValue {
    private final int index;
    private final String productDescription;
    private final String productDimensions;
    private final String productImageUrl;
    private final Integer productQuantity;
    private final String productWeight;
    private final String returnLabelTitle;
    private final String returnLabelValue;
    private final boolean showDivider;
    private final String trackingId;

    public PackageDetailItem() {
        this(0, null, null, null, null, null, null, null, null, false, 1023, null);
    }

    public PackageDetailItem(int i2, String returnLabelTitle, String returnLabelValue, String trackingId, String productDescription, String str, String str2, Integer num, String str3, boolean z2) {
        Intrinsics.checkNotNullParameter(returnLabelTitle, "returnLabelTitle");
        Intrinsics.checkNotNullParameter(returnLabelValue, "returnLabelValue");
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(productDescription, "productDescription");
        this.index = i2;
        this.returnLabelTitle = returnLabelTitle;
        this.returnLabelValue = returnLabelValue;
        this.trackingId = trackingId;
        this.productDescription = productDescription;
        this.productDimensions = str;
        this.productWeight = str2;
        this.productQuantity = num;
        this.productImageUrl = str3;
        this.showDivider = z2;
    }

    public /* synthetic */ PackageDetailItem(int i2, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? null : str6, (i3 & 128) != 0 ? null : num, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? false : z2);
    }

    public static /* synthetic */ PackageDetailItem copy$default(PackageDetailItem packageDetailItem, int i2, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = packageDetailItem.index;
        }
        if ((i3 & 2) != 0) {
            str = packageDetailItem.returnLabelTitle;
        }
        if ((i3 & 4) != 0) {
            str2 = packageDetailItem.returnLabelValue;
        }
        if ((i3 & 8) != 0) {
            str3 = packageDetailItem.trackingId;
        }
        if ((i3 & 16) != 0) {
            str4 = packageDetailItem.productDescription;
        }
        if ((i3 & 32) != 0) {
            str5 = packageDetailItem.productDimensions;
        }
        if ((i3 & 64) != 0) {
            str6 = packageDetailItem.productWeight;
        }
        if ((i3 & 128) != 0) {
            num = packageDetailItem.productQuantity;
        }
        if ((i3 & 256) != 0) {
            str7 = packageDetailItem.productImageUrl;
        }
        if ((i3 & 512) != 0) {
            z2 = packageDetailItem.showDivider;
        }
        String str8 = str7;
        boolean z3 = z2;
        String str9 = str6;
        Integer num2 = num;
        String str10 = str4;
        String str11 = str5;
        return packageDetailItem.copy(i2, str, str2, str3, str10, str11, str9, num2, str8, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShowDivider() {
        return this.showDivider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReturnLabelTitle() {
        return this.returnLabelTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReturnLabelValue() {
        return this.returnLabelValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductDimensions() {
        return this.productDimensions;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductWeight() {
        return this.productWeight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getProductQuantity() {
        return this.productQuantity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductImageUrl() {
        return this.productImageUrl;
    }

    public final PackageDetailItem copy(int index, String returnLabelTitle, String returnLabelValue, String trackingId, String productDescription, String productDimensions, String productWeight, Integer productQuantity, String productImageUrl, boolean showDivider) {
        Intrinsics.checkNotNullParameter(returnLabelTitle, "returnLabelTitle");
        Intrinsics.checkNotNullParameter(returnLabelValue, "returnLabelValue");
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(productDescription, "productDescription");
        return new PackageDetailItem(index, returnLabelTitle, returnLabelValue, trackingId, productDescription, productDimensions, productWeight, productQuantity, productImageUrl, showDivider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageDetailItem)) {
            return false;
        }
        PackageDetailItem packageDetailItem = (PackageDetailItem) other;
        return this.index == packageDetailItem.index && Intrinsics.areEqual(this.returnLabelTitle, packageDetailItem.returnLabelTitle) && Intrinsics.areEqual(this.returnLabelValue, packageDetailItem.returnLabelValue) && Intrinsics.areEqual(this.trackingId, packageDetailItem.trackingId) && Intrinsics.areEqual(this.productDescription, packageDetailItem.productDescription) && Intrinsics.areEqual(this.productDimensions, packageDetailItem.productDimensions) && Intrinsics.areEqual(this.productWeight, packageDetailItem.productWeight) && Intrinsics.areEqual(this.productQuantity, packageDetailItem.productQuantity) && Intrinsics.areEqual(this.productImageUrl, packageDetailItem.productImageUrl) && this.showDivider == packageDetailItem.showDivider;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getProductDescription() {
        return this.productDescription;
    }

    public final String getProductDimensions() {
        return this.productDimensions;
    }

    public final String getProductImageUrl() {
        return this.productImageUrl;
    }

    public final Integer getProductQuantity() {
        return this.productQuantity;
    }

    public final String getProductWeight() {
        return this.productWeight;
    }

    public final String getReturnLabelTitle() {
        return this.returnLabelTitle;
    }

    public final String getReturnLabelValue() {
        return this.returnLabelValue;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final String getTrackingId() {
        return this.trackingId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.index) * 31, 31, this.returnLabelTitle), 31, this.returnLabelValue), 31, this.trackingId), 31, this.productDescription);
        String str = this.productDimensions;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productWeight;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.productQuantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.productImageUrl;
        return Boolean.hashCode(this.showDivider) + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof PackageDetailItem)) {
            return false;
        }
        PackageDetailItem packageDetailItem = (PackageDetailItem) other;
        return Intrinsics.areEqual(this.trackingId, packageDetailItem.trackingId) && this.index == packageDetailItem.index;
    }

    public String toString() {
        int i2 = this.index;
        String str = this.returnLabelTitle;
        String str2 = this.returnLabelValue;
        String str3 = this.trackingId;
        String str4 = this.productDescription;
        String str5 = this.productDimensions;
        String str6 = this.productWeight;
        Integer num = this.productQuantity;
        String str7 = this.productImageUrl;
        boolean z2 = this.showDivider;
        StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(i2, "PackageDetailItem(index=", ", returnLabelTitle=", str, ", returnLabelValue=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", trackingId=", str3, ", productDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", productDimensions=", str5, ", productWeight=");
        FtsTableInfo$$ExternalSyntheticOutline0.m(num, str6, ", productQuantity=", ", productImageUrl=", sbM);
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str7, ", showDivider=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, z2);
    }
}
