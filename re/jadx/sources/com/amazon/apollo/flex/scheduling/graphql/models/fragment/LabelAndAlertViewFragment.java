package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LabelAndAlertViewFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ2\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndAlertViewFragment;", "", "", "labelText", "alertImageID", "alertText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndAlertViewFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabelText", "getAlertImageID", "getAlertText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LabelAndAlertViewFragment {
    private final String alertImageID;
    private final String alertText;
    private final String labelText;

    public LabelAndAlertViewFragment(String labelText, String str, String str2) {
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        this.labelText = labelText;
        this.alertImageID = str;
        this.alertText = str2;
    }

    public static /* synthetic */ LabelAndAlertViewFragment copy$default(LabelAndAlertViewFragment labelAndAlertViewFragment, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = labelAndAlertViewFragment.labelText;
        }
        if ((i2 & 2) != 0) {
            str2 = labelAndAlertViewFragment.alertImageID;
        }
        if ((i2 & 4) != 0) {
            str3 = labelAndAlertViewFragment.alertText;
        }
        return labelAndAlertViewFragment.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabelText() {
        return this.labelText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlertImageID() {
        return this.alertImageID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertText() {
        return this.alertText;
    }

    public final LabelAndAlertViewFragment copy(String labelText, String alertImageID, String alertText) {
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        return new LabelAndAlertViewFragment(labelText, alertImageID, alertText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelAndAlertViewFragment)) {
            return false;
        }
        LabelAndAlertViewFragment labelAndAlertViewFragment = (LabelAndAlertViewFragment) other;
        return Intrinsics.areEqual(this.labelText, labelAndAlertViewFragment.labelText) && Intrinsics.areEqual(this.alertImageID, labelAndAlertViewFragment.alertImageID) && Intrinsics.areEqual(this.alertText, labelAndAlertViewFragment.alertText);
    }

    public final String getAlertImageID() {
        return this.alertImageID;
    }

    public final String getAlertText() {
        return this.alertText;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public int hashCode() {
        int iHashCode = this.labelText.hashCode() * 31;
        String str = this.alertImageID;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.alertText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.labelText;
        String str2 = this.alertImageID;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("LabelAndAlertViewFragment(labelText=", str, ", alertImageID=", str2, ", alertText="), this.alertText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
