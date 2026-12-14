package com.amazon.rabbit.android.presentation.pickup.swa.containerinformation;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerInformationInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/swa/containerinformation/ContainerInformationViewState;", "", "toolbarTitleText", "", "screenTitleText", "informationIntroText", "informationFirstParagraphText", "informationSecondParagraphText", "primaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToolbarTitleText", "()Ljava/lang/String;", "getScreenTitleText", "getInformationIntroText", "getInformationFirstParagraphText", "getInformationSecondParagraphText", "getPrimaryButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContainerInformationViewState {
    public static final int $stable = 0;
    private final String informationFirstParagraphText;
    private final String informationIntroText;
    private final String informationSecondParagraphText;
    private final String primaryButtonText;
    private final String screenTitleText;
    private final String toolbarTitleText;

    public ContainerInformationViewState(String toolbarTitleText, String screenTitleText, String informationIntroText, String informationFirstParagraphText, String informationSecondParagraphText, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(toolbarTitleText, "toolbarTitleText");
        Intrinsics.checkNotNullParameter(screenTitleText, "screenTitleText");
        Intrinsics.checkNotNullParameter(informationIntroText, "informationIntroText");
        Intrinsics.checkNotNullParameter(informationFirstParagraphText, "informationFirstParagraphText");
        Intrinsics.checkNotNullParameter(informationSecondParagraphText, "informationSecondParagraphText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        this.toolbarTitleText = toolbarTitleText;
        this.screenTitleText = screenTitleText;
        this.informationIntroText = informationIntroText;
        this.informationFirstParagraphText = informationFirstParagraphText;
        this.informationSecondParagraphText = informationSecondParagraphText;
        this.primaryButtonText = primaryButtonText;
    }

    public static /* synthetic */ ContainerInformationViewState copy$default(ContainerInformationViewState containerInformationViewState, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = containerInformationViewState.toolbarTitleText;
        }
        if ((i2 & 2) != 0) {
            str2 = containerInformationViewState.screenTitleText;
        }
        if ((i2 & 4) != 0) {
            str3 = containerInformationViewState.informationIntroText;
        }
        if ((i2 & 8) != 0) {
            str4 = containerInformationViewState.informationFirstParagraphText;
        }
        if ((i2 & 16) != 0) {
            str5 = containerInformationViewState.informationSecondParagraphText;
        }
        if ((i2 & 32) != 0) {
            str6 = containerInformationViewState.primaryButtonText;
        }
        String str7 = str5;
        String str8 = str6;
        return containerInformationViewState.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToolbarTitleText() {
        return this.toolbarTitleText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenTitleText() {
        return this.screenTitleText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInformationIntroText() {
        return this.informationIntroText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInformationFirstParagraphText() {
        return this.informationFirstParagraphText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInformationSecondParagraphText() {
        return this.informationSecondParagraphText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final ContainerInformationViewState copy(String toolbarTitleText, String screenTitleText, String informationIntroText, String informationFirstParagraphText, String informationSecondParagraphText, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(toolbarTitleText, "toolbarTitleText");
        Intrinsics.checkNotNullParameter(screenTitleText, "screenTitleText");
        Intrinsics.checkNotNullParameter(informationIntroText, "informationIntroText");
        Intrinsics.checkNotNullParameter(informationFirstParagraphText, "informationFirstParagraphText");
        Intrinsics.checkNotNullParameter(informationSecondParagraphText, "informationSecondParagraphText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        return new ContainerInformationViewState(toolbarTitleText, screenTitleText, informationIntroText, informationFirstParagraphText, informationSecondParagraphText, primaryButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerInformationViewState)) {
            return false;
        }
        ContainerInformationViewState containerInformationViewState = (ContainerInformationViewState) other;
        return Intrinsics.areEqual(this.toolbarTitleText, containerInformationViewState.toolbarTitleText) && Intrinsics.areEqual(this.screenTitleText, containerInformationViewState.screenTitleText) && Intrinsics.areEqual(this.informationIntroText, containerInformationViewState.informationIntroText) && Intrinsics.areEqual(this.informationFirstParagraphText, containerInformationViewState.informationFirstParagraphText) && Intrinsics.areEqual(this.informationSecondParagraphText, containerInformationViewState.informationSecondParagraphText) && Intrinsics.areEqual(this.primaryButtonText, containerInformationViewState.primaryButtonText);
    }

    public final String getInformationFirstParagraphText() {
        return this.informationFirstParagraphText;
    }

    public final String getInformationIntroText() {
        return this.informationIntroText;
    }

    public final String getInformationSecondParagraphText() {
        return this.informationSecondParagraphText;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getScreenTitleText() {
        return this.screenTitleText;
    }

    public final String getToolbarTitleText() {
        return this.toolbarTitleText;
    }

    public int hashCode() {
        return this.primaryButtonText.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.toolbarTitleText.hashCode() * 31, 31, this.screenTitleText), 31, this.informationIntroText), 31, this.informationFirstParagraphText), 31, this.informationSecondParagraphText);
    }

    public String toString() {
        String str = this.toolbarTitleText;
        String str2 = this.screenTitleText;
        String str3 = this.informationIntroText;
        String str4 = this.informationFirstParagraphText;
        String str5 = this.informationSecondParagraphText;
        String str6 = this.primaryButtonText;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ContainerInformationViewState(toolbarTitleText=", str, ", screenTitleText=", str2, ", informationIntroText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", informationFirstParagraphText=", str4, ", informationSecondParagraphText=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", primaryButtonText=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
