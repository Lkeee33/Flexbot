package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NonDismissibleAlertRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/NonDismissibleAlertRowFragment;", "", "", "alertImageID", "alertText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/NonDismissibleAlertRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAlertImageID", "getAlertText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NonDismissibleAlertRowFragment {
    private final String alertImageID;
    private final String alertText;

    public NonDismissibleAlertRowFragment(String str, String alertText) {
        Intrinsics.checkNotNullParameter(alertText, "alertText");
        this.alertImageID = str;
        this.alertText = alertText;
    }

    public static /* synthetic */ NonDismissibleAlertRowFragment copy$default(NonDismissibleAlertRowFragment nonDismissibleAlertRowFragment, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nonDismissibleAlertRowFragment.alertImageID;
        }
        if ((i2 & 2) != 0) {
            str2 = nonDismissibleAlertRowFragment.alertText;
        }
        return nonDismissibleAlertRowFragment.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlertImageID() {
        return this.alertImageID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlertText() {
        return this.alertText;
    }

    public final NonDismissibleAlertRowFragment copy(String alertImageID, String alertText) {
        Intrinsics.checkNotNullParameter(alertText, "alertText");
        return new NonDismissibleAlertRowFragment(alertImageID, alertText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NonDismissibleAlertRowFragment)) {
            return false;
        }
        NonDismissibleAlertRowFragment nonDismissibleAlertRowFragment = (NonDismissibleAlertRowFragment) other;
        return Intrinsics.areEqual(this.alertImageID, nonDismissibleAlertRowFragment.alertImageID) && Intrinsics.areEqual(this.alertText, nonDismissibleAlertRowFragment.alertText);
    }

    public final String getAlertImageID() {
        return this.alertImageID;
    }

    public final String getAlertText() {
        return this.alertText;
    }

    public int hashCode() {
        String str = this.alertImageID;
        return this.alertText.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("NonDismissibleAlertRowFragment(alertImageID=", this.alertImageID, ", alertText=", this.alertText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
