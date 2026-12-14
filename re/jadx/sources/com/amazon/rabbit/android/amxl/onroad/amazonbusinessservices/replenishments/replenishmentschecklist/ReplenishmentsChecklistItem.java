package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplenishmentsChecklistContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014JL\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistItem;", "", "name", "", "asin", "imageUrl", "quantity", "", "targetQuantity", "innerQuantity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "getAsin", "getImageUrl", "getQuantity", "()I", "getTargetQuantity", "getInnerQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Integer;)Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistItem;", "equals", "", "other", "hashCode", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReplenishmentsChecklistItem {
    private final String asin;
    private final String imageUrl;
    private final Integer innerQuantity;
    private final String name;
    private final int quantity;
    private final int targetQuantity;

    public ReplenishmentsChecklistItem(String name, String asin, String imageUrl, int i2, int i3, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(asin, "asin");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.name = name;
        this.asin = asin;
        this.imageUrl = imageUrl;
        this.quantity = i2;
        this.targetQuantity = i3;
        this.innerQuantity = num;
    }

    public /* synthetic */ ReplenishmentsChecklistItem(String str, String str2, String str3, int i2, int i3, Integer num, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i2, i3, (i4 & 32) != 0 ? null : num);
    }

    public static /* synthetic */ ReplenishmentsChecklistItem copy$default(ReplenishmentsChecklistItem replenishmentsChecklistItem, String str, String str2, String str3, int i2, int i3, Integer num, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = replenishmentsChecklistItem.name;
        }
        if ((i4 & 2) != 0) {
            str2 = replenishmentsChecklistItem.asin;
        }
        if ((i4 & 4) != 0) {
            str3 = replenishmentsChecklistItem.imageUrl;
        }
        if ((i4 & 8) != 0) {
            i2 = replenishmentsChecklistItem.quantity;
        }
        if ((i4 & 16) != 0) {
            i3 = replenishmentsChecklistItem.targetQuantity;
        }
        if ((i4 & 32) != 0) {
            num = replenishmentsChecklistItem.innerQuantity;
        }
        int i5 = i3;
        Integer num2 = num;
        return replenishmentsChecklistItem.copy(str, str2, str3, i2, i5, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAsin() {
        return this.asin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTargetQuantity() {
        return this.targetQuantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getInnerQuantity() {
        return this.innerQuantity;
    }

    public final ReplenishmentsChecklistItem copy(String name, String asin, String imageUrl, int quantity, int targetQuantity, Integer innerQuantity) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(asin, "asin");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new ReplenishmentsChecklistItem(name, asin, imageUrl, quantity, targetQuantity, innerQuantity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplenishmentsChecklistItem)) {
            return false;
        }
        ReplenishmentsChecklistItem replenishmentsChecklistItem = (ReplenishmentsChecklistItem) other;
        return Intrinsics.areEqual(this.name, replenishmentsChecklistItem.name) && Intrinsics.areEqual(this.asin, replenishmentsChecklistItem.asin) && Intrinsics.areEqual(this.imageUrl, replenishmentsChecklistItem.imageUrl) && this.quantity == replenishmentsChecklistItem.quantity && this.targetQuantity == replenishmentsChecklistItem.targetQuantity && Intrinsics.areEqual(this.innerQuantity, replenishmentsChecklistItem.innerQuantity);
    }

    public final String getAsin() {
        return this.asin;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Integer getInnerQuantity() {
        return this.innerQuantity;
    }

    public final String getName() {
        return this.name;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final int getTargetQuantity() {
        return this.targetQuantity;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.targetQuantity, F$$ExternalSyntheticOutline0.m(this.quantity, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.asin), 31, this.imageUrl), 31), 31);
        Integer num = this.innerQuantity;
        return iM + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        String str = this.name;
        String str2 = this.asin;
        String str3 = this.imageUrl;
        int i2 = this.quantity;
        int i3 = this.targetQuantity;
        Integer num = this.innerQuantity;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ReplenishmentsChecklistItem(name=", str, ", asin=", str2, ", imageUrl=");
        F$$ExternalSyntheticOutline3.m(i2, str3, ", quantity=", ", targetQuantity=", sbM);
        sbM.append(i3);
        sbM.append(", innerQuantity=");
        sbM.append(num);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
