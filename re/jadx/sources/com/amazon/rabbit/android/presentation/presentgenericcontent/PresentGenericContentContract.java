package com.amazon.rabbit.android.presentation.presentgenericcontent;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.breaks.business.BreaksMetricsHelper;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentGenericContentContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u009d\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0014\u00102\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u000205HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00067"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentContract;", "", "title", "", "iconResourceUrl", "header", ExtendedNewsfeedRow.BODY, "caption", "mediaResourceUri", "primaryButtonTitle", "showPrimarySwipeButton", "", "secondaryButtonTitle", "showProgressBar", RabbitGeoStudioLaunchContext.PARAM_THEME, "disableBackAction", BreaksMetricsHelper.ALERT_METRIC_TAG, "Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentAlert;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;ZLcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentAlert;)V", "getTitle", "()Ljava/lang/String;", "getIconResourceUrl", "getHeader", "getBody", "getCaption", "getMediaResourceUri", "getPrimaryButtonTitle", "getShowPrimarySwipeButton", "()Z", "getSecondaryButtonTitle", "getShowProgressBar", "getTheme", "getDisableBackAction", "getAlert", "()Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentAlert;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentGenericContentContract {
    public static final int $stable = 0;
    private final PresentGenericContentAlert alert;
    private final String body;
    private final String caption;
    private final boolean disableBackAction;
    private final String header;
    private final String iconResourceUrl;
    private final String mediaResourceUri;
    private final String primaryButtonTitle;
    private final String secondaryButtonTitle;
    private final boolean showPrimarySwipeButton;
    private final boolean showProgressBar;
    private final String theme;
    private final String title;

    public PresentGenericContentContract(String title, String str, String str2, String str3, String str4, String str5, String str6, boolean z2, String str7, boolean z3, String str8, boolean z4, PresentGenericContentAlert presentGenericContentAlert) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.iconResourceUrl = str;
        this.header = str2;
        this.body = str3;
        this.caption = str4;
        this.mediaResourceUri = str5;
        this.primaryButtonTitle = str6;
        this.showPrimarySwipeButton = z2;
        this.secondaryButtonTitle = str7;
        this.showProgressBar = z3;
        this.theme = str8;
        this.disableBackAction = z4;
        this.alert = presentGenericContentAlert;
    }

    public /* synthetic */ PresentGenericContentContract(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z2, String str8, boolean z3, String str9, boolean z4, PresentGenericContentAlert presentGenericContentAlert, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i2 & 128) != 0 ? false : z2, str8, (i2 & 512) != 0 ? false : z3, (i2 & 1024) != 0 ? null : str9, (i2 & 2048) != 0 ? false : z4, (i2 & 4096) != 0 ? null : presentGenericContentAlert);
    }

    public static /* synthetic */ PresentGenericContentContract copy$default(PresentGenericContentContract presentGenericContentContract, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z2, String str8, boolean z3, String str9, boolean z4, PresentGenericContentAlert presentGenericContentAlert, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = presentGenericContentContract.title;
        }
        return presentGenericContentContract.copy(str, (i2 & 2) != 0 ? presentGenericContentContract.iconResourceUrl : str2, (i2 & 4) != 0 ? presentGenericContentContract.header : str3, (i2 & 8) != 0 ? presentGenericContentContract.body : str4, (i2 & 16) != 0 ? presentGenericContentContract.caption : str5, (i2 & 32) != 0 ? presentGenericContentContract.mediaResourceUri : str6, (i2 & 64) != 0 ? presentGenericContentContract.primaryButtonTitle : str7, (i2 & 128) != 0 ? presentGenericContentContract.showPrimarySwipeButton : z2, (i2 & 256) != 0 ? presentGenericContentContract.secondaryButtonTitle : str8, (i2 & 512) != 0 ? presentGenericContentContract.showProgressBar : z3, (i2 & 1024) != 0 ? presentGenericContentContract.theme : str9, (i2 & 2048) != 0 ? presentGenericContentContract.disableBackAction : z4, (i2 & 4096) != 0 ? presentGenericContentContract.alert : presentGenericContentAlert);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShowProgressBar() {
        return this.showProgressBar;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getDisableBackAction() {
        return this.disableBackAction;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final PresentGenericContentAlert getAlert() {
        return this.alert;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconResourceUrl() {
        return this.iconResourceUrl;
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
    public final String getCaption() {
        return this.caption;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMediaResourceUri() {
        return this.mediaResourceUri;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowPrimarySwipeButton() {
        return this.showPrimarySwipeButton;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public final PresentGenericContentContract copy(String title, String iconResourceUrl, String header, String body, String caption, String mediaResourceUri, String primaryButtonTitle, boolean showPrimarySwipeButton, String secondaryButtonTitle, boolean showProgressBar, String theme, boolean disableBackAction, PresentGenericContentAlert alert) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new PresentGenericContentContract(title, iconResourceUrl, header, body, caption, mediaResourceUri, primaryButtonTitle, showPrimarySwipeButton, secondaryButtonTitle, showProgressBar, theme, disableBackAction, alert);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentGenericContentContract)) {
            return false;
        }
        PresentGenericContentContract presentGenericContentContract = (PresentGenericContentContract) other;
        return Intrinsics.areEqual(this.title, presentGenericContentContract.title) && Intrinsics.areEqual(this.iconResourceUrl, presentGenericContentContract.iconResourceUrl) && Intrinsics.areEqual(this.header, presentGenericContentContract.header) && Intrinsics.areEqual(this.body, presentGenericContentContract.body) && Intrinsics.areEqual(this.caption, presentGenericContentContract.caption) && Intrinsics.areEqual(this.mediaResourceUri, presentGenericContentContract.mediaResourceUri) && Intrinsics.areEqual(this.primaryButtonTitle, presentGenericContentContract.primaryButtonTitle) && this.showPrimarySwipeButton == presentGenericContentContract.showPrimarySwipeButton && Intrinsics.areEqual(this.secondaryButtonTitle, presentGenericContentContract.secondaryButtonTitle) && this.showProgressBar == presentGenericContentContract.showProgressBar && Intrinsics.areEqual(this.theme, presentGenericContentContract.theme) && this.disableBackAction == presentGenericContentContract.disableBackAction && Intrinsics.areEqual(this.alert, presentGenericContentContract.alert);
    }

    public final PresentGenericContentAlert getAlert() {
        return this.alert;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final boolean getDisableBackAction() {
        return this.disableBackAction;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getIconResourceUrl() {
        return this.iconResourceUrl;
    }

    public final String getMediaResourceUri() {
        return this.mediaResourceUri;
    }

    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public final boolean getShowPrimarySwipeButton() {
        return this.showPrimarySwipeButton;
    }

    public final boolean getShowProgressBar() {
        return this.showProgressBar;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.iconResourceUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.header;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.body;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.caption;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mediaResourceUri;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.primaryButtonTitle;
        int iM = J$$ExternalSyntheticOutline0.m((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.showPrimarySwipeButton);
        String str7 = this.secondaryButtonTitle;
        int iM2 = J$$ExternalSyntheticOutline0.m((iM + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.showProgressBar);
        String str8 = this.theme;
        int iM3 = J$$ExternalSyntheticOutline0.m((iM2 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.disableBackAction);
        PresentGenericContentAlert presentGenericContentAlert = this.alert;
        return iM3 + (presentGenericContentAlert != null ? presentGenericContentAlert.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.iconResourceUrl;
        String str3 = this.header;
        String str4 = this.body;
        String str5 = this.caption;
        String str6 = this.mediaResourceUri;
        String str7 = this.primaryButtonTitle;
        boolean z2 = this.showPrimarySwipeButton;
        String str8 = this.secondaryButtonTitle;
        boolean z3 = this.showProgressBar;
        String str9 = this.theme;
        boolean z4 = this.disableBackAction;
        PresentGenericContentAlert presentGenericContentAlert = this.alert;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PresentGenericContentContract(title=", str, ", iconResourceUrl=", str2, ", header=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", body=", str4, ", caption=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", mediaResourceUri=", str6, ", primaryButtonTitle=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str7, ", showPrimarySwipeButton=", ", secondaryButtonTitle=", sbM, z2);
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str8, ", showProgressBar=", ", theme=", sbM, z3);
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str9, ", disableBackAction=", ", alert=", sbM, z4);
        sbM.append(presentGenericContentAlert);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
