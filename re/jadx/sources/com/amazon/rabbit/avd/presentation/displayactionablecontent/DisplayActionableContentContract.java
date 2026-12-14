package com.amazon.rabbit.avd.presentation.displayactionablecontent;

import a.C0742g$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayActionableContentContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Deprecated
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/amazon/rabbit/avd/presentation/displayactionablecontent/DisplayActionableContentContract;", "", "topImage", "", "headerText", "contentText", "customContentView", "Landroid/view/View;", "shouldUseFooter", "", "primaryButtonText", "secondaryButtonText", "acknowledgementText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTopImage", "()Ljava/lang/String;", "getHeaderText", "getContentText", "getCustomContentView", "()Landroid/view/View;", "getShouldUseFooter", "()Z", "getPrimaryButtonText", "getSecondaryButtonText", "getAcknowledgementText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayActionableContentContract {
    private final String acknowledgementText;
    private final String contentText;
    private final View customContentView;
    private final String headerText;
    private final String primaryButtonText;
    private final String secondaryButtonText;
    private final boolean shouldUseFooter;
    private final String topImage;

    public DisplayActionableContentContract(String str, String str2, String str3, View view, boolean z2, String str4, String str5, String str6) {
        this.topImage = str;
        this.headerText = str2;
        this.contentText = str3;
        this.customContentView = view;
        this.shouldUseFooter = z2;
        this.primaryButtonText = str4;
        this.secondaryButtonText = str5;
        this.acknowledgementText = str6;
    }

    public /* synthetic */ DisplayActionableContentContract(String str, String str2, String str3, View view, boolean z2, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, str2, str3, (i2 & 8) != 0 ? null : view, (i2 & 16) != 0 ? false : z2, str4, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : str6);
    }

    public static /* synthetic */ DisplayActionableContentContract copy$default(DisplayActionableContentContract displayActionableContentContract, String str, String str2, String str3, View view, boolean z2, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = displayActionableContentContract.topImage;
        }
        if ((i2 & 2) != 0) {
            str2 = displayActionableContentContract.headerText;
        }
        if ((i2 & 4) != 0) {
            str3 = displayActionableContentContract.contentText;
        }
        if ((i2 & 8) != 0) {
            view = displayActionableContentContract.customContentView;
        }
        if ((i2 & 16) != 0) {
            z2 = displayActionableContentContract.shouldUseFooter;
        }
        if ((i2 & 32) != 0) {
            str4 = displayActionableContentContract.primaryButtonText;
        }
        if ((i2 & 64) != 0) {
            str5 = displayActionableContentContract.secondaryButtonText;
        }
        if ((i2 & 128) != 0) {
            str6 = displayActionableContentContract.acknowledgementText;
        }
        String str7 = str5;
        String str8 = str6;
        boolean z3 = z2;
        String str9 = str4;
        return displayActionableContentContract.copy(str, str2, str3, view, z3, str9, str7, str8);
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
    public final View getCustomContentView() {
        return this.customContentView;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShouldUseFooter() {
        return this.shouldUseFooter;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAcknowledgementText() {
        return this.acknowledgementText;
    }

    public final DisplayActionableContentContract copy(String topImage, String headerText, String contentText, View customContentView, boolean shouldUseFooter, String primaryButtonText, String secondaryButtonText, String acknowledgementText) {
        return new DisplayActionableContentContract(topImage, headerText, contentText, customContentView, shouldUseFooter, primaryButtonText, secondaryButtonText, acknowledgementText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayActionableContentContract)) {
            return false;
        }
        DisplayActionableContentContract displayActionableContentContract = (DisplayActionableContentContract) other;
        return Intrinsics.areEqual(this.topImage, displayActionableContentContract.topImage) && Intrinsics.areEqual(this.headerText, displayActionableContentContract.headerText) && Intrinsics.areEqual(this.contentText, displayActionableContentContract.contentText) && Intrinsics.areEqual(this.customContentView, displayActionableContentContract.customContentView) && this.shouldUseFooter == displayActionableContentContract.shouldUseFooter && Intrinsics.areEqual(this.primaryButtonText, displayActionableContentContract.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, displayActionableContentContract.secondaryButtonText) && Intrinsics.areEqual(this.acknowledgementText, displayActionableContentContract.acknowledgementText);
    }

    public final String getAcknowledgementText() {
        return this.acknowledgementText;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final View getCustomContentView() {
        return this.customContentView;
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

    public final boolean getShouldUseFooter() {
        return this.shouldUseFooter;
    }

    public final String getTopImage() {
        return this.topImage;
    }

    public int hashCode() {
        String str = this.topImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        View view = this.customContentView;
        int iM = J$$ExternalSyntheticOutline0.m((iHashCode3 + (view == null ? 0 : view.hashCode())) * 31, 31, this.shouldUseFooter);
        String str4 = this.primaryButtonText;
        int iHashCode4 = (iM + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryButtonText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.acknowledgementText;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        String str = this.topImage;
        String str2 = this.headerText;
        String str3 = this.contentText;
        View view = this.customContentView;
        boolean z2 = this.shouldUseFooter;
        String str4 = this.primaryButtonText;
        String str5 = this.secondaryButtonText;
        String str6 = this.acknowledgementText;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DisplayActionableContentContract(topImage=", str, ", headerText=", str2, ", contentText=");
        sbM.append(str3);
        sbM.append(", customContentView=");
        sbM.append(view);
        sbM.append(", shouldUseFooter=");
        CanvasKt$$ExternalSyntheticOutline0.m(", primaryButtonText=", str4, ", secondaryButtonText=", sbM, z2);
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", acknowledgementText=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
