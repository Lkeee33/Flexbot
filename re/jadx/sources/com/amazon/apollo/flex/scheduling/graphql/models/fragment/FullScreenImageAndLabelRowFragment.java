package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullScreenImageAndLabelRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/FullScreenImageAndLabelRowFragment;", "", "", "imageID", "primaryText", "secondaryText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/FullScreenImageAndLabelRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageID", "getPrimaryText", "getSecondaryText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FullScreenImageAndLabelRowFragment {
    private final String imageID;
    private final String primaryText;
    private final String secondaryText;

    public FullScreenImageAndLabelRowFragment(String imageID, String primaryText, String str) {
        Intrinsics.checkNotNullParameter(imageID, "imageID");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        this.imageID = imageID;
        this.primaryText = primaryText;
        this.secondaryText = str;
    }

    public static /* synthetic */ FullScreenImageAndLabelRowFragment copy$default(FullScreenImageAndLabelRowFragment fullScreenImageAndLabelRowFragment, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fullScreenImageAndLabelRowFragment.imageID;
        }
        if ((i2 & 2) != 0) {
            str2 = fullScreenImageAndLabelRowFragment.primaryText;
        }
        if ((i2 & 4) != 0) {
            str3 = fullScreenImageAndLabelRowFragment.secondaryText;
        }
        return fullScreenImageAndLabelRowFragment.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageID() {
        return this.imageID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    public final FullScreenImageAndLabelRowFragment copy(String imageID, String primaryText, String secondaryText) {
        Intrinsics.checkNotNullParameter(imageID, "imageID");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        return new FullScreenImageAndLabelRowFragment(imageID, primaryText, secondaryText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullScreenImageAndLabelRowFragment)) {
            return false;
        }
        FullScreenImageAndLabelRowFragment fullScreenImageAndLabelRowFragment = (FullScreenImageAndLabelRowFragment) other;
        return Intrinsics.areEqual(this.imageID, fullScreenImageAndLabelRowFragment.imageID) && Intrinsics.areEqual(this.primaryText, fullScreenImageAndLabelRowFragment.primaryText) && Intrinsics.areEqual(this.secondaryText, fullScreenImageAndLabelRowFragment.secondaryText);
    }

    public final String getImageID() {
        return this.imageID;
    }

    public final String getPrimaryText() {
        return this.primaryText;
    }

    public final String getSecondaryText() {
        return this.secondaryText;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.imageID.hashCode() * 31, 31, this.primaryText);
        String str = this.secondaryText;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.imageID;
        String str2 = this.primaryText;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("FullScreenImageAndLabelRowFragment(imageID=", str, ", primaryText=", str2, ", secondaryText="), this.secondaryText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
