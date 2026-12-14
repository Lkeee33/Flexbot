package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevisedLabelRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RevisedLabelRowFragment;", "", "", "originalText", "revisedText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RevisedLabelRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOriginalText", "getRevisedText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RevisedLabelRowFragment {
    private final String originalText;
    private final String revisedText;

    public RevisedLabelRowFragment(String originalText, String revisedText) {
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(revisedText, "revisedText");
        this.originalText = originalText;
        this.revisedText = revisedText;
    }

    public static /* synthetic */ RevisedLabelRowFragment copy$default(RevisedLabelRowFragment revisedLabelRowFragment, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = revisedLabelRowFragment.originalText;
        }
        if ((i2 & 2) != 0) {
            str2 = revisedLabelRowFragment.revisedText;
        }
        return revisedLabelRowFragment.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginalText() {
        return this.originalText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRevisedText() {
        return this.revisedText;
    }

    public final RevisedLabelRowFragment copy(String originalText, String revisedText) {
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(revisedText, "revisedText");
        return new RevisedLabelRowFragment(originalText, revisedText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RevisedLabelRowFragment)) {
            return false;
        }
        RevisedLabelRowFragment revisedLabelRowFragment = (RevisedLabelRowFragment) other;
        return Intrinsics.areEqual(this.originalText, revisedLabelRowFragment.originalText) && Intrinsics.areEqual(this.revisedText, revisedLabelRowFragment.revisedText);
    }

    public final String getOriginalText() {
        return this.originalText;
    }

    public final String getRevisedText() {
        return this.revisedText;
    }

    public int hashCode() {
        return this.revisedText.hashCode() + (this.originalText.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("RevisedLabelRowFragment(originalText=", this.originalText, ", revisedText=", this.revisedText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
