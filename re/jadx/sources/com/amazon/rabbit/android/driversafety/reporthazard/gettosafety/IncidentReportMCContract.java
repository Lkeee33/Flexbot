package com.amazon.rabbit.android.driversafety.reporthazard.gettosafety;

import a.D$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentReportMCContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/reporthazard/gettosafety/IncidentReportMCContract;", "", "iconImage", "", "headerText", "subText", "primaryButtonText", OTPStateMachineConstants.TOOLBAR_TITLE, "options", "", "shouldUseButtonsFooter", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getIconImage", "()Ljava/lang/String;", "getHeaderText", "getSubText", "getPrimaryButtonText", "getToolbarTitle", "getOptions", "()Ljava/util/List;", "getShouldUseButtonsFooter", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IncidentReportMCContract {
    private final String headerText;
    private final String iconImage;
    private final List<String> options;
    private final String primaryButtonText;
    private final boolean shouldUseButtonsFooter;
    private final String subText;
    private final String toolbarTitle;

    public IncidentReportMCContract(String iconImage, String headerText, String subText, String primaryButtonText, String toolbarTitle, List<String> list, boolean z2) {
        Intrinsics.checkNotNullParameter(iconImage, "iconImage");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(subText, "subText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        this.iconImage = iconImage;
        this.headerText = headerText;
        this.subText = subText;
        this.primaryButtonText = primaryButtonText;
        this.toolbarTitle = toolbarTitle;
        this.options = list;
        this.shouldUseButtonsFooter = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IncidentReportMCContract copy$default(IncidentReportMCContract incidentReportMCContract, String str, String str2, String str3, String str4, String str5, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = incidentReportMCContract.iconImage;
        }
        if ((i2 & 2) != 0) {
            str2 = incidentReportMCContract.headerText;
        }
        if ((i2 & 4) != 0) {
            str3 = incidentReportMCContract.subText;
        }
        if ((i2 & 8) != 0) {
            str4 = incidentReportMCContract.primaryButtonText;
        }
        if ((i2 & 16) != 0) {
            str5 = incidentReportMCContract.toolbarTitle;
        }
        if ((i2 & 32) != 0) {
            list = incidentReportMCContract.options;
        }
        if ((i2 & 64) != 0) {
            z2 = incidentReportMCContract.shouldUseButtonsFooter;
        }
        List list2 = list;
        boolean z3 = z2;
        String str6 = str5;
        String str7 = str3;
        return incidentReportMCContract.copy(str, str2, str7, str4, str6, list2, z3);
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
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final List<String> component6() {
        return this.options;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShouldUseButtonsFooter() {
        return this.shouldUseButtonsFooter;
    }

    public final IncidentReportMCContract copy(String iconImage, String headerText, String subText, String primaryButtonText, String toolbarTitle, List<String> options, boolean shouldUseButtonsFooter) {
        Intrinsics.checkNotNullParameter(iconImage, "iconImage");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(subText, "subText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        return new IncidentReportMCContract(iconImage, headerText, subText, primaryButtonText, toolbarTitle, options, shouldUseButtonsFooter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncidentReportMCContract)) {
            return false;
        }
        IncidentReportMCContract incidentReportMCContract = (IncidentReportMCContract) other;
        return Intrinsics.areEqual(this.iconImage, incidentReportMCContract.iconImage) && Intrinsics.areEqual(this.headerText, incidentReportMCContract.headerText) && Intrinsics.areEqual(this.subText, incidentReportMCContract.subText) && Intrinsics.areEqual(this.primaryButtonText, incidentReportMCContract.primaryButtonText) && Intrinsics.areEqual(this.toolbarTitle, incidentReportMCContract.toolbarTitle) && Intrinsics.areEqual(this.options, incidentReportMCContract.options) && this.shouldUseButtonsFooter == incidentReportMCContract.shouldUseButtonsFooter;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final String getIconImage() {
        return this.iconImage;
    }

    public final List<String> getOptions() {
        return this.options;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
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
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.iconImage.hashCode() * 31, 31, this.headerText), 31, this.subText), 31, this.primaryButtonText), 31, this.toolbarTitle);
        List<String> list = this.options;
        return Boolean.hashCode(this.shouldUseButtonsFooter) + ((iM + (list == null ? 0 : list.hashCode())) * 31);
    }

    public String toString() {
        String str = this.iconImage;
        String str2 = this.headerText;
        String str3 = this.subText;
        String str4 = this.primaryButtonText;
        String str5 = this.toolbarTitle;
        List<String> list = this.options;
        boolean z2 = this.shouldUseButtonsFooter;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("IncidentReportMCContract(iconImage=", str, ", headerText=", str2, ", subText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", primaryButtonText=", str4, ", toolbarTitle=");
        D$$ExternalSyntheticOutline1.m(str5, ", options=", ", shouldUseButtonsFooter=", sbM, list);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
