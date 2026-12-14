package com.amazon.rabbit.android.presentation.displayactionablecontent;

import a.J$$ExternalSyntheticOutline0;
import a.Z$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import com.amazon.rds.bulletlist.RDSBulletListItem;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayActionableContentContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J \u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00105J\u0014\u00106\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u00020\tHÖ\u0081\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006:"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displayactionablecontent/DisplayActionableContentContract;", "", "topImage", "", "headerText", "contentText", "customContentView", "Landroid/view/View;", "customContentViewId", "", "shouldUseFooter", "", "primaryButtonText", "secondaryButtonText", "acknowledgementText", "enableBackpress", OTPStateMachineConstants.TOOLBAR_TITLE, "bulletText", "", "Lcom/amazon/rds/bulletlist/RDSBulletListItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;)V", "getTopImage", "()Ljava/lang/String;", "getHeaderText", "getContentText", "getCustomContentView", "()Landroid/view/View;", "getCustomContentViewId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShouldUseFooter", "()Z", "getPrimaryButtonText", "getSecondaryButtonText", "getAcknowledgementText", "getEnableBackpress", "getToolbarTitle", "getBulletText", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;)Lcom/amazon/rabbit/android/presentation/displayactionablecontent/DisplayActionableContentContract;", "equals", "other", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayActionableContentContract {
    public static final int $stable = 8;
    private final String acknowledgementText;
    private final List<RDSBulletListItem> bulletText;
    private final String contentText;
    private final transient View customContentView;
    private final Integer customContentViewId;
    private final boolean enableBackpress;
    private final String headerText;
    private final String primaryButtonText;
    private final String secondaryButtonText;
    private final boolean shouldUseFooter;
    private final String toolbarTitle;
    private final String topImage;

    public DisplayActionableContentContract(String str, String str2, String str3, View view, @LayoutRes Integer num, boolean z2, String str4, String str5, String str6, boolean z3, String str7, List<RDSBulletListItem> list) {
        this.topImage = str;
        this.headerText = str2;
        this.contentText = str3;
        this.customContentView = view;
        this.customContentViewId = num;
        this.shouldUseFooter = z2;
        this.primaryButtonText = str4;
        this.secondaryButtonText = str5;
        this.acknowledgementText = str6;
        this.enableBackpress = z3;
        this.toolbarTitle = str7;
        this.bulletText = list;
    }

    public /* synthetic */ DisplayActionableContentContract(String str, String str2, String str3, View view, Integer num, boolean z2, String str4, String str5, String str6, boolean z3, String str7, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, str2, str3, (i2 & 8) != 0 ? null : view, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? false : z2, str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? true : z3, (i2 & 1024) != 0 ? null : str7, (i2 & 2048) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisplayActionableContentContract copy$default(DisplayActionableContentContract displayActionableContentContract, String str, String str2, String str3, View view, Integer num, boolean z2, String str4, String str5, String str6, boolean z3, String str7, List list, int i2, Object obj) {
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
            num = displayActionableContentContract.customContentViewId;
        }
        if ((i2 & 32) != 0) {
            z2 = displayActionableContentContract.shouldUseFooter;
        }
        if ((i2 & 64) != 0) {
            str4 = displayActionableContentContract.primaryButtonText;
        }
        if ((i2 & 128) != 0) {
            str5 = displayActionableContentContract.secondaryButtonText;
        }
        if ((i2 & 256) != 0) {
            str6 = displayActionableContentContract.acknowledgementText;
        }
        if ((i2 & 512) != 0) {
            z3 = displayActionableContentContract.enableBackpress;
        }
        if ((i2 & 1024) != 0) {
            str7 = displayActionableContentContract.toolbarTitle;
        }
        if ((i2 & 2048) != 0) {
            list = displayActionableContentContract.bulletText;
        }
        String str8 = str7;
        List list2 = list;
        String str9 = str6;
        boolean z4 = z3;
        String str10 = str4;
        String str11 = str5;
        Integer num2 = num;
        boolean z5 = z2;
        return displayActionableContentContract.copy(str, str2, str3, view, num2, z5, str10, str11, str9, z4, str8, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopImage() {
        return this.topImage;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getEnableBackpress() {
        return this.enableBackpress;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final List<RDSBulletListItem> component12() {
        return this.bulletText;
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
    public final Integer getCustomContentViewId() {
        return this.customContentViewId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShouldUseFooter() {
        return this.shouldUseFooter;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAcknowledgementText() {
        return this.acknowledgementText;
    }

    public final DisplayActionableContentContract copy(String topImage, String headerText, String contentText, View customContentView, @LayoutRes Integer customContentViewId, boolean shouldUseFooter, String primaryButtonText, String secondaryButtonText, String acknowledgementText, boolean enableBackpress, String toolbarTitle, List<RDSBulletListItem> bulletText) {
        return new DisplayActionableContentContract(topImage, headerText, contentText, customContentView, customContentViewId, shouldUseFooter, primaryButtonText, secondaryButtonText, acknowledgementText, enableBackpress, toolbarTitle, bulletText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayActionableContentContract)) {
            return false;
        }
        DisplayActionableContentContract displayActionableContentContract = (DisplayActionableContentContract) other;
        return Intrinsics.areEqual(this.topImage, displayActionableContentContract.topImage) && Intrinsics.areEqual(this.headerText, displayActionableContentContract.headerText) && Intrinsics.areEqual(this.contentText, displayActionableContentContract.contentText) && Intrinsics.areEqual(this.customContentView, displayActionableContentContract.customContentView) && Intrinsics.areEqual(this.customContentViewId, displayActionableContentContract.customContentViewId) && this.shouldUseFooter == displayActionableContentContract.shouldUseFooter && Intrinsics.areEqual(this.primaryButtonText, displayActionableContentContract.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, displayActionableContentContract.secondaryButtonText) && Intrinsics.areEqual(this.acknowledgementText, displayActionableContentContract.acknowledgementText) && this.enableBackpress == displayActionableContentContract.enableBackpress && Intrinsics.areEqual(this.toolbarTitle, displayActionableContentContract.toolbarTitle) && Intrinsics.areEqual(this.bulletText, displayActionableContentContract.bulletText);
    }

    public final String getAcknowledgementText() {
        return this.acknowledgementText;
    }

    public final List<RDSBulletListItem> getBulletText() {
        return this.bulletText;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final View getCustomContentView() {
        return this.customContentView;
    }

    public final Integer getCustomContentViewId() {
        return this.customContentViewId;
    }

    public final boolean getEnableBackpress() {
        return this.enableBackpress;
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

    public final String getToolbarTitle() {
        return this.toolbarTitle;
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
        int iHashCode4 = (iHashCode3 + (view == null ? 0 : view.hashCode())) * 31;
        Integer num = this.customContentViewId;
        int iM = J$$ExternalSyntheticOutline0.m((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31, 31, this.shouldUseFooter);
        String str4 = this.primaryButtonText;
        int iHashCode5 = (iM + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryButtonText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.acknowledgementText;
        int iM2 = J$$ExternalSyntheticOutline0.m((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.enableBackpress);
        String str7 = this.toolbarTitle;
        int iHashCode7 = (iM2 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<RDSBulletListItem> list = this.bulletText;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.topImage;
        String str2 = this.headerText;
        String str3 = this.contentText;
        View view = this.customContentView;
        Integer num = this.customContentViewId;
        boolean z2 = this.shouldUseFooter;
        String str4 = this.primaryButtonText;
        String str5 = this.secondaryButtonText;
        String str6 = this.acknowledgementText;
        boolean z3 = this.enableBackpress;
        String str7 = this.toolbarTitle;
        List<RDSBulletListItem> list = this.bulletText;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DisplayActionableContentContract(topImage=", str, ", headerText=", str2, ", contentText=");
        sbM.append(str3);
        sbM.append(", customContentView=");
        sbM.append(view);
        sbM.append(", customContentViewId=");
        sbM.append(num);
        sbM.append(", shouldUseFooter=");
        sbM.append(z2);
        sbM.append(", primaryButtonText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", secondaryButtonText=", str5, ", acknowledgementText=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str6, ", enableBackpress=", ", toolbarTitle=", sbM, z3);
        return Z$$ExternalSyntheticOutline0.m(str7, ", bulletText=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, list);
    }
}
