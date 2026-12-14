package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.datastore.appsync.ModelWithMetadataAdapter;
import com.eze.api.EzeAPIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002!\"B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010¨\u0006#"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment;", "", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment$View;", "views", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment$CardDetails;", EzeAPIConstants.KEY_CARD_DETAILS, "", "cardID", "<init>", "(Ljava/util/List;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment$CardDetails;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment$CardDetails;", "component3", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment$CardDetails;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getViews", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment$CardDetails;", "getCardDetails", "Ljava/lang/String;", "getCardID", "View", "CardDetails", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CardFragment {
    private final CardDetails cardDetails;
    private final String cardID;
    private final List<View> views;

    /* JADX INFO: compiled from: CardFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment$CardDetails;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "cardDetailsFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment;)V", "get__typename", "()Ljava/lang/String;", "getCardDetailsFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CardDetails {
        private final String __typename;
        private final CardDetailsFragment cardDetailsFragment;

        public CardDetails(String __typename, CardDetailsFragment cardDetailsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsFragment, "cardDetailsFragment");
            this.__typename = __typename;
            this.cardDetailsFragment = cardDetailsFragment;
        }

        public static /* synthetic */ CardDetails copy$default(CardDetails cardDetails, String str, CardDetailsFragment cardDetailsFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = cardDetails.__typename;
            }
            if ((i2 & 2) != 0) {
                cardDetailsFragment = cardDetails.cardDetailsFragment;
            }
            return cardDetails.copy(str, cardDetailsFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardDetailsFragment getCardDetailsFragment() {
            return this.cardDetailsFragment;
        }

        public final CardDetails copy(String __typename, CardDetailsFragment cardDetailsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsFragment, "cardDetailsFragment");
            return new CardDetails(__typename, cardDetailsFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardDetails)) {
                return false;
            }
            CardDetails cardDetails = (CardDetails) other;
            return Intrinsics.areEqual(this.__typename, cardDetails.__typename) && Intrinsics.areEqual(this.cardDetailsFragment, cardDetails.cardDetailsFragment);
        }

        public final CardDetailsFragment getCardDetailsFragment() {
            return this.cardDetailsFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.cardDetailsFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "CardDetails(__typename=" + this.__typename + ", cardDetailsFragment=" + this.cardDetailsFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CardFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardFragment$View;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "containerViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerViewFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerViewFragment;)V", "get__typename", "()Ljava/lang/String;", "getContainerViewFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerViewFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class View {
        private final String __typename;
        private final ContainerViewFragment containerViewFragment;

        public View(String __typename, ContainerViewFragment containerViewFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(containerViewFragment, "containerViewFragment");
            this.__typename = __typename;
            this.containerViewFragment = containerViewFragment;
        }

        public static /* synthetic */ View copy$default(View view, String str, ContainerViewFragment containerViewFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = view.__typename;
            }
            if ((i2 & 2) != 0) {
                containerViewFragment = view.containerViewFragment;
            }
            return view.copy(str, containerViewFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ContainerViewFragment getContainerViewFragment() {
            return this.containerViewFragment;
        }

        public final View copy(String __typename, ContainerViewFragment containerViewFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(containerViewFragment, "containerViewFragment");
            return new View(__typename, containerViewFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof View)) {
                return false;
            }
            View view = (View) other;
            return Intrinsics.areEqual(this.__typename, view.__typename) && Intrinsics.areEqual(this.containerViewFragment, view.containerViewFragment);
        }

        public final ContainerViewFragment getContainerViewFragment() {
            return this.containerViewFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.containerViewFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "View(__typename=" + this.__typename + ", containerViewFragment=" + this.containerViewFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public CardFragment(List<View> views, CardDetails cardDetails, String cardID) {
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        this.views = views;
        this.cardDetails = cardDetails;
        this.cardID = cardID;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardFragment copy$default(CardFragment cardFragment, List list, CardDetails cardDetails, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = cardFragment.views;
        }
        if ((i2 & 2) != 0) {
            cardDetails = cardFragment.cardDetails;
        }
        if ((i2 & 4) != 0) {
            str = cardFragment.cardID;
        }
        return cardFragment.copy(list, cardDetails, str);
    }

    public final List<View> component1() {
        return this.views;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CardDetails getCardDetails() {
        return this.cardDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardID() {
        return this.cardID;
    }

    public final CardFragment copy(List<View> views, CardDetails cardDetails, String cardID) {
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        return new CardFragment(views, cardDetails, cardID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardFragment)) {
            return false;
        }
        CardFragment cardFragment = (CardFragment) other;
        return Intrinsics.areEqual(this.views, cardFragment.views) && Intrinsics.areEqual(this.cardDetails, cardFragment.cardDetails) && Intrinsics.areEqual(this.cardID, cardFragment.cardID);
    }

    public final CardDetails getCardDetails() {
        return this.cardDetails;
    }

    public final String getCardID() {
        return this.cardID;
    }

    public final List<View> getViews() {
        return this.views;
    }

    public int hashCode() {
        int iHashCode = this.views.hashCode() * 31;
        CardDetails cardDetails = this.cardDetails;
        return this.cardID.hashCode() + ((iHashCode + (cardDetails == null ? 0 : cardDetails.hashCode())) * 31);
    }

    public String toString() {
        List<View> list = this.views;
        CardDetails cardDetails = this.cardDetails;
        String str = this.cardID;
        StringBuilder sb = new StringBuilder("CardFragment(views=");
        sb.append(list);
        sb.append(", cardDetails=");
        sb.append(cardDetails);
        sb.append(", cardID=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
