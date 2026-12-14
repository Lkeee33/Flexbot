package com.withpersona.sdk2.inquiry.steps.ui.components.helpbottomsheet;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.HelpBottomSheetComponentStyle;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelpBottomSheetViewModel.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HelpBottomSheetViewModel {
    public final String buttonText;
    public final HelpBottomSheetComponentStyle componentStyle;
    public final String secondaryButtonActionComponentName;
    public final String secondaryButtonText;
    public final List<HelpPagerItem> tips;
    public final String title;

    public HelpBottomSheetViewModel(String str, String str2, String str3, String str4, List<HelpPagerItem> tips, HelpBottomSheetComponentStyle helpBottomSheetComponentStyle) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.title = str;
        this.buttonText = str2;
        this.secondaryButtonText = str3;
        this.secondaryButtonActionComponentName = str4;
        this.tips = tips;
        this.componentStyle = helpBottomSheetComponentStyle;
    }

    public static HelpBottomSheetViewModel copy$default(HelpBottomSheetViewModel helpBottomSheetViewModel, String str, String str2, String str3, String str4, List tips, HelpBottomSheetComponentStyle helpBottomSheetComponentStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = helpBottomSheetViewModel.title;
        }
        if ((i2 & 2) != 0) {
            str2 = helpBottomSheetViewModel.buttonText;
        }
        if ((i2 & 4) != 0) {
            str3 = helpBottomSheetViewModel.secondaryButtonText;
        }
        if ((i2 & 8) != 0) {
            str4 = helpBottomSheetViewModel.secondaryButtonActionComponentName;
        }
        if ((i2 & 16) != 0) {
            tips = helpBottomSheetViewModel.tips;
        }
        if ((i2 & 32) != 0) {
            helpBottomSheetComponentStyle = helpBottomSheetViewModel.componentStyle;
        }
        HelpBottomSheetComponentStyle helpBottomSheetComponentStyle2 = helpBottomSheetComponentStyle;
        helpBottomSheetViewModel.getClass();
        Intrinsics.checkNotNullParameter(tips, "tips");
        List list = tips;
        String str5 = str3;
        return new HelpBottomSheetViewModel(str, str2, str5, str4, list, helpBottomSheetComponentStyle2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HelpBottomSheetViewModel)) {
            return false;
        }
        HelpBottomSheetViewModel helpBottomSheetViewModel = (HelpBottomSheetViewModel) obj;
        return Intrinsics.areEqual(this.title, helpBottomSheetViewModel.title) && Intrinsics.areEqual(this.buttonText, helpBottomSheetViewModel.buttonText) && Intrinsics.areEqual(this.secondaryButtonText, helpBottomSheetViewModel.secondaryButtonText) && Intrinsics.areEqual(this.secondaryButtonActionComponentName, helpBottomSheetViewModel.secondaryButtonActionComponentName) && Intrinsics.areEqual(this.tips, helpBottomSheetViewModel.tips) && Intrinsics.areEqual(this.componentStyle, helpBottomSheetViewModel.componentStyle);
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buttonText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secondaryButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondaryButtonActionComponentName;
        int iM = B$$ExternalSyntheticOutline0.m((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.tips);
        HelpBottomSheetComponentStyle helpBottomSheetComponentStyle = this.componentStyle;
        return iM + (helpBottomSheetComponentStyle != null ? helpBottomSheetComponentStyle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("HelpBottomSheetViewModel(title=", this.title, ", buttonText=", this.buttonText, ", secondaryButtonText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.secondaryButtonText, ", secondaryButtonActionComponentName=", this.secondaryButtonActionComponentName, ", tips=");
        sbM.append(this.tips);
        sbM.append(", componentStyle=");
        sbM.append(this.componentStyle);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
