package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LabelAndLinkRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndLinkRowFragment;", "", "", "primaryLabelText", "linkLabelText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndLinkRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimaryLabelText", "getLinkLabelText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LabelAndLinkRowFragment {
    private final String linkLabelText;
    private final String primaryLabelText;

    public LabelAndLinkRowFragment(String primaryLabelText, String linkLabelText) {
        Intrinsics.checkNotNullParameter(primaryLabelText, "primaryLabelText");
        Intrinsics.checkNotNullParameter(linkLabelText, "linkLabelText");
        this.primaryLabelText = primaryLabelText;
        this.linkLabelText = linkLabelText;
    }

    public static /* synthetic */ LabelAndLinkRowFragment copy$default(LabelAndLinkRowFragment labelAndLinkRowFragment, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = labelAndLinkRowFragment.primaryLabelText;
        }
        if ((i2 & 2) != 0) {
            str2 = labelAndLinkRowFragment.linkLabelText;
        }
        return labelAndLinkRowFragment.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryLabelText() {
        return this.primaryLabelText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkLabelText() {
        return this.linkLabelText;
    }

    public final LabelAndLinkRowFragment copy(String primaryLabelText, String linkLabelText) {
        Intrinsics.checkNotNullParameter(primaryLabelText, "primaryLabelText");
        Intrinsics.checkNotNullParameter(linkLabelText, "linkLabelText");
        return new LabelAndLinkRowFragment(primaryLabelText, linkLabelText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelAndLinkRowFragment)) {
            return false;
        }
        LabelAndLinkRowFragment labelAndLinkRowFragment = (LabelAndLinkRowFragment) other;
        return Intrinsics.areEqual(this.primaryLabelText, labelAndLinkRowFragment.primaryLabelText) && Intrinsics.areEqual(this.linkLabelText, labelAndLinkRowFragment.linkLabelText);
    }

    public final String getLinkLabelText() {
        return this.linkLabelText;
    }

    public final String getPrimaryLabelText() {
        return this.primaryLabelText;
    }

    public int hashCode() {
        return this.linkLabelText.hashCode() + (this.primaryLabelText.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("LabelAndLinkRowFragment(primaryLabelText=", this.primaryLabelText, ", linkLabelText=", this.linkLabelText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
