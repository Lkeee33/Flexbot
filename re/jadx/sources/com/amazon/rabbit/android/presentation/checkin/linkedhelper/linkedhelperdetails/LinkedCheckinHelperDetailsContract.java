package com.amazon.rabbit.android.presentation.checkin.linkedhelper.linkedhelperdetails;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkedCheckinHelperDetailsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/linkedhelper/linkedhelperdetails/LinkedCheckinHelperDetailsContract;", "", "title", "", "primaryButtonTitle", "errorNotificationAlertText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPrimaryButtonTitle", "getErrorNotificationAlertText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LinkedCheckinHelperDetailsContract {
    public static final int $stable = 0;
    private final String errorNotificationAlertText;
    private final String primaryButtonTitle;
    private final String title;

    public LinkedCheckinHelperDetailsContract(String title, String primaryButtonTitle, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        this.title = title;
        this.primaryButtonTitle = primaryButtonTitle;
        this.errorNotificationAlertText = str;
    }

    public /* synthetic */ LinkedCheckinHelperDetailsContract(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ LinkedCheckinHelperDetailsContract copy$default(LinkedCheckinHelperDetailsContract linkedCheckinHelperDetailsContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = linkedCheckinHelperDetailsContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = linkedCheckinHelperDetailsContract.primaryButtonTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = linkedCheckinHelperDetailsContract.errorNotificationAlertText;
        }
        return linkedCheckinHelperDetailsContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorNotificationAlertText() {
        return this.errorNotificationAlertText;
    }

    public final LinkedCheckinHelperDetailsContract copy(String title, String primaryButtonTitle, String errorNotificationAlertText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        return new LinkedCheckinHelperDetailsContract(title, primaryButtonTitle, errorNotificationAlertText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkedCheckinHelperDetailsContract)) {
            return false;
        }
        LinkedCheckinHelperDetailsContract linkedCheckinHelperDetailsContract = (LinkedCheckinHelperDetailsContract) other;
        return Intrinsics.areEqual(this.title, linkedCheckinHelperDetailsContract.title) && Intrinsics.areEqual(this.primaryButtonTitle, linkedCheckinHelperDetailsContract.primaryButtonTitle) && Intrinsics.areEqual(this.errorNotificationAlertText, linkedCheckinHelperDetailsContract.errorNotificationAlertText);
    }

    public final String getErrorNotificationAlertText() {
        return this.errorNotificationAlertText;
    }

    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.primaryButtonTitle);
        String str = this.errorNotificationAlertText;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.title;
        String str2 = this.primaryButtonTitle;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("LinkedCheckinHelperDetailsContract(title=", str, ", primaryButtonTitle=", str2, ", errorNotificationAlertText="), this.errorNotificationAlertText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
