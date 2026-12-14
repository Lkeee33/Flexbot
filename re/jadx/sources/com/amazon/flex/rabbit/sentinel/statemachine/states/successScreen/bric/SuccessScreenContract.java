package com.amazon.flex.rabbit.sentinel.statemachine.states.successScreen.bric;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SuccessScreenContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/successScreen/bric/SuccessScreenContract;", "", "screenTitle", "", "headerText", "contextText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "setScreenTitle", "(Ljava/lang/String;)V", "getHeaderText", "setHeaderText", "getContextText", "setContextText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SuccessScreenContract {
    public static final int $stable = 8;
    private String contextText;
    private String headerText;
    private String screenTitle;

    public SuccessScreenContract(String screenTitle, String headerText, String contextText) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(contextText, "contextText");
        this.screenTitle = screenTitle;
        this.headerText = headerText;
        this.contextText = contextText;
    }

    public static /* synthetic */ SuccessScreenContract copy$default(SuccessScreenContract successScreenContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = successScreenContract.screenTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = successScreenContract.headerText;
        }
        if ((i2 & 4) != 0) {
            str3 = successScreenContract.contextText;
        }
        return successScreenContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContextText() {
        return this.contextText;
    }

    public final SuccessScreenContract copy(String screenTitle, String headerText, String contextText) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(contextText, "contextText");
        return new SuccessScreenContract(screenTitle, headerText, contextText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuccessScreenContract)) {
            return false;
        }
        SuccessScreenContract successScreenContract = (SuccessScreenContract) other;
        return Intrinsics.areEqual(this.screenTitle, successScreenContract.screenTitle) && Intrinsics.areEqual(this.headerText, successScreenContract.headerText) && Intrinsics.areEqual(this.contextText, successScreenContract.contextText);
    }

    public final String getContextText() {
        return this.contextText;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final String getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return this.contextText.hashCode() + c$$ExternalSyntheticOutline0.m(this.screenTitle.hashCode() * 31, 31, this.headerText);
    }

    public final void setContextText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contextText = str;
    }

    public final void setHeaderText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerText = str;
    }

    public final void setScreenTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public String toString() {
        String str = this.screenTitle;
        String str2 = this.headerText;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SuccessScreenContract(screenTitle=", str, ", headerText=", str2, ", contextText="), this.contextText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
