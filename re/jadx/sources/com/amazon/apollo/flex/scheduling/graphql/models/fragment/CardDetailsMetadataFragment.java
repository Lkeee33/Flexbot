package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardDetailsMetadataFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsMetadataFragment;", "", "", "offerID", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsMetadataFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOfferID", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CardDetailsMetadataFragment {
    private final String offerID;

    public CardDetailsMetadataFragment(String str) {
        this.offerID = str;
    }

    public static /* synthetic */ CardDetailsMetadataFragment copy$default(CardDetailsMetadataFragment cardDetailsMetadataFragment, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardDetailsMetadataFragment.offerID;
        }
        return cardDetailsMetadataFragment.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferID() {
        return this.offerID;
    }

    public final CardDetailsMetadataFragment copy(String offerID) {
        return new CardDetailsMetadataFragment(offerID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CardDetailsMetadataFragment) && Intrinsics.areEqual(this.offerID, ((CardDetailsMetadataFragment) other).offerID);
    }

    public final String getOfferID() {
        return this.offerID;
    }

    public int hashCode() {
        String str = this.offerID;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CardDetailsMetadataFragment(offerID=", this.offerID, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
