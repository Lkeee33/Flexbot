package com.amazon.rabbit.android.driversafety.reporthazard.gettosafety;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetToSafetyContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/driversafety/reporthazard/gettosafety/GetToSafetyContract;", "", "topImage", "", "headerText", "contentText", "primaryButtonText", "secondaryButtonText", "customTextView", OTPStateMachineConstants.TOOLBAR_TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTopImage", "()Ljava/lang/String;", "getHeaderText", "getContentText", "getPrimaryButtonText", "getSecondaryButtonText", "getCustomTextView", "getToolbarTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetToSafetyContract {
    private final String contentText;
    private final String customTextView;
    private final String headerText;
    private final String primaryButtonText;
    private final String secondaryButtonText;
    private final String toolbarTitle;
    private final String topImage;

    public GetToSafetyContract(String topImage, String headerText, String contentText, String primaryButtonText, String str, String customTextView, String str2) {
        Intrinsics.checkNotNullParameter(topImage, "topImage");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(customTextView, "customTextView");
        this.topImage = topImage;
        this.headerText = headerText;
        this.contentText = contentText;
        this.primaryButtonText = primaryButtonText;
        this.secondaryButtonText = str;
        this.customTextView = customTextView;
        this.toolbarTitle = str2;
    }

    public static /* synthetic */ GetToSafetyContract copy$default(GetToSafetyContract getToSafetyContract, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getToSafetyContract.topImage;
        }
        if ((i2 & 2) != 0) {
            str2 = getToSafetyContract.headerText;
        }
        if ((i2 & 4) != 0) {
            str3 = getToSafetyContract.contentText;
        }
        if ((i2 & 8) != 0) {
            str4 = getToSafetyContract.primaryButtonText;
        }
        if ((i2 & 16) != 0) {
            str5 = getToSafetyContract.secondaryButtonText;
        }
        if ((i2 & 32) != 0) {
            str6 = getToSafetyContract.customTextView;
        }
        if ((i2 & 64) != 0) {
            str7 = getToSafetyContract.toolbarTitle;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return getToSafetyContract.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopImage() {
        return this.topImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentText() {
        return this.contentText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCustomTextView() {
        return this.customTextView;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final GetToSafetyContract copy(String topImage, String headerText, String contentText, String primaryButtonText, String secondaryButtonText, String customTextView, String toolbarTitle) {
        Intrinsics.checkNotNullParameter(topImage, "topImage");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(customTextView, "customTextView");
        return new GetToSafetyContract(topImage, headerText, contentText, primaryButtonText, secondaryButtonText, customTextView, toolbarTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetToSafetyContract)) {
            return false;
        }
        GetToSafetyContract getToSafetyContract = (GetToSafetyContract) other;
        return Intrinsics.areEqual(this.topImage, getToSafetyContract.topImage) && Intrinsics.areEqual(this.headerText, getToSafetyContract.headerText) && Intrinsics.areEqual(this.contentText, getToSafetyContract.contentText) && Intrinsics.areEqual(this.primaryButtonText, getToSafetyContract.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, getToSafetyContract.secondaryButtonText) && Intrinsics.areEqual(this.customTextView, getToSafetyContract.customTextView) && Intrinsics.areEqual(this.toolbarTitle, getToSafetyContract.toolbarTitle);
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final String getCustomTextView() {
        return this.customTextView;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final String getTopImage() {
        return this.topImage;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.topImage.hashCode() * 31, 31, this.headerText), 31, this.contentText), 31, this.primaryButtonText);
        String str = this.secondaryButtonText;
        int iM2 = c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.customTextView);
        String str2 = this.toolbarTitle;
        return iM2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.topImage;
        String str2 = this.headerText;
        String str3 = this.contentText;
        String str4 = this.primaryButtonText;
        String str5 = this.secondaryButtonText;
        String str6 = this.customTextView;
        String str7 = this.toolbarTitle;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("GetToSafetyContract(topImage=", str, ", headerText=", str2, ", contentText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", primaryButtonText=", str4, ", secondaryButtonText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", customTextView=", str6, ", toolbarTitle=");
        return G$$ExternalSyntheticOutline0.m(sbM, str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
