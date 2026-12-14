package com.amazon.rabbit.android.forwardnode.presentation.scanroute;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanRouteQRCodeContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeResources;", "", "title", "", "manualEntryInstructions", "footerLabel", "footerButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitForwardNode_Kotlin_release", "()Ljava/lang/String;", "getManualEntryInstructions$RabbitForwardNode_Kotlin_release", "getFooterLabel$RabbitForwardNode_Kotlin_release", "getFooterButtonText$RabbitForwardNode_Kotlin_release", "component1", "component1$RabbitForwardNode_Kotlin_release", "component2", "component2$RabbitForwardNode_Kotlin_release", "component3", "component3$RabbitForwardNode_Kotlin_release", "component4", "component4$RabbitForwardNode_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanRouteQRCodeResources {
    private final String footerButtonText;
    private final String footerLabel;
    private final String manualEntryInstructions;
    private final String title;

    public ScanRouteQRCodeResources(String title, String manualEntryInstructions, String footerLabel, String footerButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(manualEntryInstructions, "manualEntryInstructions");
        Intrinsics.checkNotNullParameter(footerLabel, "footerLabel");
        Intrinsics.checkNotNullParameter(footerButtonText, "footerButtonText");
        this.title = title;
        this.manualEntryInstructions = manualEntryInstructions;
        this.footerLabel = footerLabel;
        this.footerButtonText = footerButtonText;
    }

    public static /* synthetic */ ScanRouteQRCodeResources copy$default(ScanRouteQRCodeResources scanRouteQRCodeResources, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanRouteQRCodeResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = scanRouteQRCodeResources.manualEntryInstructions;
        }
        if ((i2 & 4) != 0) {
            str3 = scanRouteQRCodeResources.footerLabel;
        }
        if ((i2 & 8) != 0) {
            str4 = scanRouteQRCodeResources.footerButtonText;
        }
        return scanRouteQRCodeResources.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getManualEntryInstructions() {
        return this.manualEntryInstructions;
    }

    /* JADX INFO: renamed from: component3$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getFooterLabel() {
        return this.footerLabel;
    }

    /* JADX INFO: renamed from: component4$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getFooterButtonText() {
        return this.footerButtonText;
    }

    public final ScanRouteQRCodeResources copy(String title, String manualEntryInstructions, String footerLabel, String footerButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(manualEntryInstructions, "manualEntryInstructions");
        Intrinsics.checkNotNullParameter(footerLabel, "footerLabel");
        Intrinsics.checkNotNullParameter(footerButtonText, "footerButtonText");
        return new ScanRouteQRCodeResources(title, manualEntryInstructions, footerLabel, footerButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanRouteQRCodeResources)) {
            return false;
        }
        ScanRouteQRCodeResources scanRouteQRCodeResources = (ScanRouteQRCodeResources) other;
        return Intrinsics.areEqual(this.title, scanRouteQRCodeResources.title) && Intrinsics.areEqual(this.manualEntryInstructions, scanRouteQRCodeResources.manualEntryInstructions) && Intrinsics.areEqual(this.footerLabel, scanRouteQRCodeResources.footerLabel) && Intrinsics.areEqual(this.footerButtonText, scanRouteQRCodeResources.footerButtonText);
    }

    public final String getFooterButtonText$RabbitForwardNode_Kotlin_release() {
        return this.footerButtonText;
    }

    public final String getFooterLabel$RabbitForwardNode_Kotlin_release() {
        return this.footerLabel;
    }

    public final String getManualEntryInstructions$RabbitForwardNode_Kotlin_release() {
        return this.manualEntryInstructions;
    }

    public final String getTitle$RabbitForwardNode_Kotlin_release() {
        return this.title;
    }

    public int hashCode() {
        return this.footerButtonText.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.manualEntryInstructions), 31, this.footerLabel);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.manualEntryInstructions;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ScanRouteQRCodeResources(title=", str, ", manualEntryInstructions=", str2, ", footerLabel="), this.footerLabel, ", footerButtonText=", this.footerButtonText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
