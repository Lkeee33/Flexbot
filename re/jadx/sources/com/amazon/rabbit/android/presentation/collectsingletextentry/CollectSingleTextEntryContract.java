package com.amazon.rabbit.android.presentation.collectsingletextentry;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CollectSingleTextEntryContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011BA\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Jw\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010,\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\fHÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00060"}, d2 = {"Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryContract;", "", "title", "", "headerTitle", ExtendedNewsfeedRow.BODY, "textEntryHint", "additionalText", "selectableText", "alertBanner", "Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryAlert;", "minCharEntry", "", "multiLine", "", "primaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryAlert;IZLjava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getHeaderTitle", "getBody", "getTextEntryHint", "getAdditionalText", "getSelectableText", "getAlertBanner", "()Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryAlert;", "getMinCharEntry", "()I", "getMultiLine", "()Z", "getPrimaryButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CollectSingleTextEntryContract {
    public static final int $stable = 0;
    private final String additionalText;
    private final CollectSingleTextEntryAlert alertBanner;
    private final String body;
    private final String headerTitle;
    private final int minCharEntry;
    private final boolean multiLine;
    private final String primaryButtonText;
    private final String selectableText;
    private final String textEntryHint;
    private final String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectSingleTextEntryContract(String title, String headerTitle, String body, String textEntryHint, int i2, boolean z2, String primaryButtonText) {
        this(title, headerTitle, body, textEntryHint, null, null, null, i2, z2, primaryButtonText);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(textEntryHint, "textEntryHint");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
    }

    public CollectSingleTextEntryContract(String title, String str, String str2, String textEntryHint, String str3, String str4, CollectSingleTextEntryAlert collectSingleTextEntryAlert, int i2, boolean z2, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(textEntryHint, "textEntryHint");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        this.title = title;
        this.headerTitle = str;
        this.body = str2;
        this.textEntryHint = textEntryHint;
        this.additionalText = str3;
        this.selectableText = str4;
        this.alertBanner = collectSingleTextEntryAlert;
        this.minCharEntry = i2;
        this.multiLine = z2;
        this.primaryButtonText = primaryButtonText;
    }

    public /* synthetic */ CollectSingleTextEntryContract(String str, String str2, String str3, String str4, String str5, String str6, CollectSingleTextEntryAlert collectSingleTextEntryAlert, int i2, boolean z2, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, str4, (i3 & 16) != 0 ? null : str5, (i3 & 32) != 0 ? null : str6, (i3 & 64) != 0 ? null : collectSingleTextEntryAlert, (i3 & 128) != 0 ? 1 : i2, (i3 & 256) != 0 ? false : z2, str7);
    }

    public static /* synthetic */ CollectSingleTextEntryContract copy$default(CollectSingleTextEntryContract collectSingleTextEntryContract, String str, String str2, String str3, String str4, String str5, String str6, CollectSingleTextEntryAlert collectSingleTextEntryAlert, int i2, boolean z2, String str7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = collectSingleTextEntryContract.title;
        }
        if ((i3 & 2) != 0) {
            str2 = collectSingleTextEntryContract.headerTitle;
        }
        if ((i3 & 4) != 0) {
            str3 = collectSingleTextEntryContract.body;
        }
        if ((i3 & 8) != 0) {
            str4 = collectSingleTextEntryContract.textEntryHint;
        }
        if ((i3 & 16) != 0) {
            str5 = collectSingleTextEntryContract.additionalText;
        }
        if ((i3 & 32) != 0) {
            str6 = collectSingleTextEntryContract.selectableText;
        }
        if ((i3 & 64) != 0) {
            collectSingleTextEntryAlert = collectSingleTextEntryContract.alertBanner;
        }
        if ((i3 & 128) != 0) {
            i2 = collectSingleTextEntryContract.minCharEntry;
        }
        if ((i3 & 256) != 0) {
            z2 = collectSingleTextEntryContract.multiLine;
        }
        if ((i3 & 512) != 0) {
            str7 = collectSingleTextEntryContract.primaryButtonText;
        }
        boolean z3 = z2;
        String str8 = str7;
        CollectSingleTextEntryAlert collectSingleTextEntryAlert2 = collectSingleTextEntryAlert;
        int i4 = i2;
        String str9 = str5;
        String str10 = str6;
        return collectSingleTextEntryContract.copy(str, str2, str3, str4, str9, str10, collectSingleTextEntryAlert2, i4, z3, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextEntryHint() {
        return this.textEntryHint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAdditionalText() {
        return this.additionalText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectableText() {
        return this.selectableText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CollectSingleTextEntryAlert getAlertBanner() {
        return this.alertBanner;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getMinCharEntry() {
        return this.minCharEntry;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getMultiLine() {
        return this.multiLine;
    }

    public final CollectSingleTextEntryContract copy(String title, String headerTitle, String body, String textEntryHint, String additionalText, String selectableText, CollectSingleTextEntryAlert alertBanner, int minCharEntry, boolean multiLine, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(textEntryHint, "textEntryHint");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        return new CollectSingleTextEntryContract(title, headerTitle, body, textEntryHint, additionalText, selectableText, alertBanner, minCharEntry, multiLine, primaryButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectSingleTextEntryContract)) {
            return false;
        }
        CollectSingleTextEntryContract collectSingleTextEntryContract = (CollectSingleTextEntryContract) other;
        return Intrinsics.areEqual(this.title, collectSingleTextEntryContract.title) && Intrinsics.areEqual(this.headerTitle, collectSingleTextEntryContract.headerTitle) && Intrinsics.areEqual(this.body, collectSingleTextEntryContract.body) && Intrinsics.areEqual(this.textEntryHint, collectSingleTextEntryContract.textEntryHint) && Intrinsics.areEqual(this.additionalText, collectSingleTextEntryContract.additionalText) && Intrinsics.areEqual(this.selectableText, collectSingleTextEntryContract.selectableText) && Intrinsics.areEqual(this.alertBanner, collectSingleTextEntryContract.alertBanner) && this.minCharEntry == collectSingleTextEntryContract.minCharEntry && this.multiLine == collectSingleTextEntryContract.multiLine && Intrinsics.areEqual(this.primaryButtonText, collectSingleTextEntryContract.primaryButtonText);
    }

    public final String getAdditionalText() {
        return this.additionalText;
    }

    public final CollectSingleTextEntryAlert getAlertBanner() {
        return this.alertBanner;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public final int getMinCharEntry() {
        return this.minCharEntry;
    }

    public final boolean getMultiLine() {
        return this.multiLine;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getSelectableText() {
        return this.selectableText;
    }

    public final String getTextEntryHint() {
        return this.textEntryHint;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.headerTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.body;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.textEntryHint);
        String str3 = this.additionalText;
        int iHashCode3 = (iM + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectableText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CollectSingleTextEntryAlert collectSingleTextEntryAlert = this.alertBanner;
        return this.primaryButtonText.hashCode() + J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.minCharEntry, (iHashCode4 + (collectSingleTextEntryAlert != null ? collectSingleTextEntryAlert.hashCode() : 0)) * 31, 31), 31, this.multiLine);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.headerTitle;
        String str3 = this.body;
        String str4 = this.textEntryHint;
        String str5 = this.additionalText;
        String str6 = this.selectableText;
        CollectSingleTextEntryAlert collectSingleTextEntryAlert = this.alertBanner;
        int i2 = this.minCharEntry;
        boolean z2 = this.multiLine;
        String str7 = this.primaryButtonText;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CollectSingleTextEntryContract(title=", str, ", headerTitle=", str2, ", body=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", textEntryHint=", str4, ", additionalText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", selectableText=", str6, ", alertBanner=");
        sbM.append(collectSingleTextEntryAlert);
        sbM.append(", minCharEntry=");
        sbM.append(i2);
        sbM.append(", multiLine=");
        return L$$ExternalSyntheticOutline0.m(", primaryButtonText=", str7, CrashDetailKeys.CLOSED_PARENTHESIS, sbM, z2);
    }
}
