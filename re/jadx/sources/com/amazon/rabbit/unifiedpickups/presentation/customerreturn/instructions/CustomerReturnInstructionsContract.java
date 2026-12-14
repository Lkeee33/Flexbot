package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.instructions;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerReturnInstructionsContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsContract;", "", "title", "", "alertMessage", "header", ExtendedNewsfeedRow.BODY, "image", "primaryButtonTitle", "secondaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getAlertMessage", "getHeader", "getBody", "getImage", "getPrimaryButtonTitle", "getSecondaryButtonTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomerReturnInstructionsContract {
    private final String alertMessage;
    private final String body;
    private final String header;
    private final String image;
    private final String primaryButtonTitle;
    private final String secondaryButtonTitle;
    private final String title;

    public CustomerReturnInstructionsContract(String title, String str, String str2, String str3, String str4, String primaryButtonTitle, String str5) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        this.title = title;
        this.alertMessage = str;
        this.header = str2;
        this.body = str3;
        this.image = str4;
        this.primaryButtonTitle = primaryButtonTitle;
        this.secondaryButtonTitle = str5;
    }

    public /* synthetic */ CustomerReturnInstructionsContract(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, str6, (i2 & 64) != 0 ? null : str7);
    }

    public static /* synthetic */ CustomerReturnInstructionsContract copy$default(CustomerReturnInstructionsContract customerReturnInstructionsContract, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = customerReturnInstructionsContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = customerReturnInstructionsContract.alertMessage;
        }
        if ((i2 & 4) != 0) {
            str3 = customerReturnInstructionsContract.header;
        }
        if ((i2 & 8) != 0) {
            str4 = customerReturnInstructionsContract.body;
        }
        if ((i2 & 16) != 0) {
            str5 = customerReturnInstructionsContract.image;
        }
        if ((i2 & 32) != 0) {
            str6 = customerReturnInstructionsContract.primaryButtonTitle;
        }
        if ((i2 & 64) != 0) {
            str7 = customerReturnInstructionsContract.secondaryButtonTitle;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return customerReturnInstructionsContract.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public final CustomerReturnInstructionsContract copy(String title, String alertMessage, String header, String body, String image, String primaryButtonTitle, String secondaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        return new CustomerReturnInstructionsContract(title, alertMessage, header, body, image, primaryButtonTitle, secondaryButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerReturnInstructionsContract)) {
            return false;
        }
        CustomerReturnInstructionsContract customerReturnInstructionsContract = (CustomerReturnInstructionsContract) other;
        return Intrinsics.areEqual(this.title, customerReturnInstructionsContract.title) && Intrinsics.areEqual(this.alertMessage, customerReturnInstructionsContract.alertMessage) && Intrinsics.areEqual(this.header, customerReturnInstructionsContract.header) && Intrinsics.areEqual(this.body, customerReturnInstructionsContract.body) && Intrinsics.areEqual(this.image, customerReturnInstructionsContract.image) && Intrinsics.areEqual(this.primaryButtonTitle, customerReturnInstructionsContract.primaryButtonTitle) && Intrinsics.areEqual(this.secondaryButtonTitle, customerReturnInstructionsContract.secondaryButtonTitle);
    }

    public final String getAlertMessage() {
        return this.alertMessage;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.alertMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.header;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.body;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.image;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.primaryButtonTitle);
        String str5 = this.secondaryButtonTitle;
        return iM + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.alertMessage;
        String str3 = this.header;
        String str4 = this.body;
        String str5 = this.image;
        String str6 = this.primaryButtonTitle;
        String str7 = this.secondaryButtonTitle;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CustomerReturnInstructionsContract(title=", str, ", alertMessage=", str2, ", header=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", body=", str4, ", image=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", primaryButtonTitle=", str6, ", secondaryButtonTitle=");
        return G$$ExternalSyntheticOutline0.m(sbM, str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
