package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LabelBadgeAndImageViewFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ2\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelBadgeAndImageViewFragment;", "", "", "primaryText", "badgeText", "optionalImageID", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelBadgeAndImageViewFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimaryText", "getBadgeText", "getOptionalImageID", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LabelBadgeAndImageViewFragment {
    private final String badgeText;
    private final String optionalImageID;
    private final String primaryText;

    public LabelBadgeAndImageViewFragment(String primaryText, String str, String str2) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        this.primaryText = primaryText;
        this.badgeText = str;
        this.optionalImageID = str2;
    }

    public static /* synthetic */ LabelBadgeAndImageViewFragment copy$default(LabelBadgeAndImageViewFragment labelBadgeAndImageViewFragment, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = labelBadgeAndImageViewFragment.primaryText;
        }
        if ((i2 & 2) != 0) {
            str2 = labelBadgeAndImageViewFragment.badgeText;
        }
        if ((i2 & 4) != 0) {
            str3 = labelBadgeAndImageViewFragment.optionalImageID;
        }
        return labelBadgeAndImageViewFragment.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBadgeText() {
        return this.badgeText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOptionalImageID() {
        return this.optionalImageID;
    }

    public final LabelBadgeAndImageViewFragment copy(String primaryText, String badgeText, String optionalImageID) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        return new LabelBadgeAndImageViewFragment(primaryText, badgeText, optionalImageID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelBadgeAndImageViewFragment)) {
            return false;
        }
        LabelBadgeAndImageViewFragment labelBadgeAndImageViewFragment = (LabelBadgeAndImageViewFragment) other;
        return Intrinsics.areEqual(this.primaryText, labelBadgeAndImageViewFragment.primaryText) && Intrinsics.areEqual(this.badgeText, labelBadgeAndImageViewFragment.badgeText) && Intrinsics.areEqual(this.optionalImageID, labelBadgeAndImageViewFragment.optionalImageID);
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    public final String getOptionalImageID() {
        return this.optionalImageID;
    }

    public final String getPrimaryText() {
        return this.primaryText;
    }

    public int hashCode() {
        int iHashCode = this.primaryText.hashCode() * 31;
        String str = this.badgeText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.optionalImageID;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.primaryText;
        String str2 = this.badgeText;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("LabelBadgeAndImageViewFragment(primaryText=", str, ", badgeText=", str2, ", optionalImageID="), this.optionalImageID, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
