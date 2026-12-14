package com.amazon.rabbit.android.driversafety.reporthazard.iconheadercontent;

import a.D$$ExternalSyntheticOutline1;
import androidx.annotation.LayoutRes;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import com.amazon.rabbit.android.presentation.selectsingleoption.TextSelectSingleOption;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconHeaderContentContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003J~\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/reporthazard/iconheadercontent/IconHeaderContentContract;", "", "iconImage", "", "headerText", "subText", "customContentViewId", "", "primaryButtonText", "secondaryButtonText", OTPStateMachineConstants.TOOLBAR_TITLE, "options", "", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/TextSelectSingleOption;", "shouldUseButtonsFooter", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getIconImage", "()Ljava/lang/String;", "getHeaderText", "getSubText", "getCustomContentViewId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrimaryButtonText", "getSecondaryButtonText", "getToolbarTitle", "getOptions", "()Ljava/util/List;", "getShouldUseButtonsFooter", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lcom/amazon/rabbit/android/driversafety/reporthazard/iconheadercontent/IconHeaderContentContract;", "equals", "other", "hashCode", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IconHeaderContentContract {
    private final Integer customContentViewId;
    private final String headerText;
    private final String iconImage;
    private final List<TextSelectSingleOption> options;
    private final String primaryButtonText;
    private final String secondaryButtonText;
    private final boolean shouldUseButtonsFooter;
    private final String subText;
    private final String toolbarTitle;

    public IconHeaderContentContract(String str, String str2, String str3, @LayoutRes Integer num, String str4, String str5, String str6, List<TextSelectSingleOption> list, boolean z2) {
        this.iconImage = str;
        this.headerText = str2;
        this.subText = str3;
        this.customContentViewId = num;
        this.primaryButtonText = str4;
        this.secondaryButtonText = str5;
        this.toolbarTitle = str6;
        this.options = list;
        this.shouldUseButtonsFooter = z2;
    }

    public /* synthetic */ IconHeaderContentContract(String str, String str2, String str3, Integer num, String str4, String str5, String str6, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, str2, str3, (i2 & 8) != 0 ? null : num, str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : list, (i2 & 256) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IconHeaderContentContract copy$default(IconHeaderContentContract iconHeaderContentContract, String str, String str2, String str3, Integer num, String str4, String str5, String str6, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = iconHeaderContentContract.iconImage;
        }
        if ((i2 & 2) != 0) {
            str2 = iconHeaderContentContract.headerText;
        }
        if ((i2 & 4) != 0) {
            str3 = iconHeaderContentContract.subText;
        }
        if ((i2 & 8) != 0) {
            num = iconHeaderContentContract.customContentViewId;
        }
        if ((i2 & 16) != 0) {
            str4 = iconHeaderContentContract.primaryButtonText;
        }
        if ((i2 & 32) != 0) {
            str5 = iconHeaderContentContract.secondaryButtonText;
        }
        if ((i2 & 64) != 0) {
            str6 = iconHeaderContentContract.toolbarTitle;
        }
        if ((i2 & 128) != 0) {
            list = iconHeaderContentContract.options;
        }
        if ((i2 & 256) != 0) {
            z2 = iconHeaderContentContract.shouldUseButtonsFooter;
        }
        List list2 = list;
        boolean z3 = z2;
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str3;
        return iconHeaderContentContract.copy(str, str2, str10, num, str9, str7, str8, list2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIconImage() {
        return this.iconImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getCustomContentViewId() {
        return this.customContentViewId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final List<TextSelectSingleOption> component8() {
        return this.options;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getShouldUseButtonsFooter() {
        return this.shouldUseButtonsFooter;
    }

    public final IconHeaderContentContract copy(String iconImage, String headerText, String subText, @LayoutRes Integer customContentViewId, String primaryButtonText, String secondaryButtonText, String toolbarTitle, List<TextSelectSingleOption> options, boolean shouldUseButtonsFooter) {
        return new IconHeaderContentContract(iconImage, headerText, subText, customContentViewId, primaryButtonText, secondaryButtonText, toolbarTitle, options, shouldUseButtonsFooter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconHeaderContentContract)) {
            return false;
        }
        IconHeaderContentContract iconHeaderContentContract = (IconHeaderContentContract) other;
        return Intrinsics.areEqual(this.iconImage, iconHeaderContentContract.iconImage) && Intrinsics.areEqual(this.headerText, iconHeaderContentContract.headerText) && Intrinsics.areEqual(this.subText, iconHeaderContentContract.subText) && Intrinsics.areEqual(this.customContentViewId, iconHeaderContentContract.customContentViewId) && Intrinsics.areEqual(this.primaryButtonText, iconHeaderContentContract.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, iconHeaderContentContract.secondaryButtonText) && Intrinsics.areEqual(this.toolbarTitle, iconHeaderContentContract.toolbarTitle) && Intrinsics.areEqual(this.options, iconHeaderContentContract.options) && this.shouldUseButtonsFooter == iconHeaderContentContract.shouldUseButtonsFooter;
    }

    public final Integer getCustomContentViewId() {
        return this.customContentViewId;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final String getIconImage() {
        return this.iconImage;
    }

    public final List<TextSelectSingleOption> getOptions() {
        return this.options;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final boolean getShouldUseButtonsFooter() {
        return this.shouldUseButtonsFooter;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public int hashCode() {
        String str = this.iconImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.customContentViewId;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.primaryButtonText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryButtonText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.toolbarTitle;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<TextSelectSingleOption> list = this.options;
        return Boolean.hashCode(this.shouldUseButtonsFooter) + ((iHashCode7 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.iconImage;
        String str2 = this.headerText;
        String str3 = this.subText;
        Integer num = this.customContentViewId;
        String str4 = this.primaryButtonText;
        String str5 = this.secondaryButtonText;
        String str6 = this.toolbarTitle;
        List<TextSelectSingleOption> list = this.options;
        boolean z2 = this.shouldUseButtonsFooter;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("IconHeaderContentContract(iconImage=", str, ", headerText=", str2, ", subText=");
        FtsTableInfo$$ExternalSyntheticOutline0.m(num, str3, ", customContentViewId=", ", primaryButtonText=", sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", secondaryButtonText=", str5, ", toolbarTitle=");
        D$$ExternalSyntheticOutline1.m(str6, ", options=", ", shouldUseButtonsFooter=", sbM, list);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
