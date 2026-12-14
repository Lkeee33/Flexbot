package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import com.amazon.apollo.flex.scheduling.graphql.models.type.ButtonLayoutDirection;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.datastore.appsync.ModelWithMetadataAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardDetailsFooterFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0002&'B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006("}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment;", "", "", "alertText", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/ButtonLayoutDirection;", "buttonLayoutDirection", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$PrimaryButton;", "primaryButton", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$SecondaryButton;", "secondaryButton", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/type/ButtonLayoutDirection;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$PrimaryButton;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$SecondaryButton;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/type/ButtonLayoutDirection;", "component3", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$PrimaryButton;", "component4", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$SecondaryButton;", "copy", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/type/ButtonLayoutDirection;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$PrimaryButton;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$SecondaryButton;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAlertText", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/ButtonLayoutDirection;", "getButtonLayoutDirection", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$PrimaryButton;", "getPrimaryButton", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$SecondaryButton;", "getSecondaryButton", "PrimaryButton", "SecondaryButton", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CardDetailsFooterFragment {
    private final String alertText;
    private final ButtonLayoutDirection buttonLayoutDirection;
    private final PrimaryButton primaryButton;
    private final SecondaryButton secondaryButton;

    /* JADX INFO: compiled from: CardDetailsFooterFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$PrimaryButton;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "cardDetailsButtonFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsButtonFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsButtonFragment;)V", "get__typename", "()Ljava/lang/String;", "getCardDetailsButtonFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsButtonFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButton {
        private final String __typename;
        private final CardDetailsButtonFragment cardDetailsButtonFragment;

        public PrimaryButton(String __typename, CardDetailsButtonFragment cardDetailsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsButtonFragment, "cardDetailsButtonFragment");
            this.__typename = __typename;
            this.cardDetailsButtonFragment = cardDetailsButtonFragment;
        }

        public static /* synthetic */ PrimaryButton copy$default(PrimaryButton primaryButton, String str, CardDetailsButtonFragment cardDetailsButtonFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = primaryButton.__typename;
            }
            if ((i2 & 2) != 0) {
                cardDetailsButtonFragment = primaryButton.cardDetailsButtonFragment;
            }
            return primaryButton.copy(str, cardDetailsButtonFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardDetailsButtonFragment getCardDetailsButtonFragment() {
            return this.cardDetailsButtonFragment;
        }

        public final PrimaryButton copy(String __typename, CardDetailsButtonFragment cardDetailsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsButtonFragment, "cardDetailsButtonFragment");
            return new PrimaryButton(__typename, cardDetailsButtonFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryButton)) {
                return false;
            }
            PrimaryButton primaryButton = (PrimaryButton) other;
            return Intrinsics.areEqual(this.__typename, primaryButton.__typename) && Intrinsics.areEqual(this.cardDetailsButtonFragment, primaryButton.cardDetailsButtonFragment);
        }

        public final CardDetailsButtonFragment getCardDetailsButtonFragment() {
            return this.cardDetailsButtonFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.cardDetailsButtonFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "PrimaryButton(__typename=" + this.__typename + ", cardDetailsButtonFragment=" + this.cardDetailsButtonFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CardDetailsFooterFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment$SecondaryButton;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "cardDetailsButtonFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsButtonFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsButtonFragment;)V", "get__typename", "()Ljava/lang/String;", "getCardDetailsButtonFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsButtonFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecondaryButton {
        private final String __typename;
        private final CardDetailsButtonFragment cardDetailsButtonFragment;

        public SecondaryButton(String __typename, CardDetailsButtonFragment cardDetailsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsButtonFragment, "cardDetailsButtonFragment");
            this.__typename = __typename;
            this.cardDetailsButtonFragment = cardDetailsButtonFragment;
        }

        public static /* synthetic */ SecondaryButton copy$default(SecondaryButton secondaryButton, String str, CardDetailsButtonFragment cardDetailsButtonFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = secondaryButton.__typename;
            }
            if ((i2 & 2) != 0) {
                cardDetailsButtonFragment = secondaryButton.cardDetailsButtonFragment;
            }
            return secondaryButton.copy(str, cardDetailsButtonFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardDetailsButtonFragment getCardDetailsButtonFragment() {
            return this.cardDetailsButtonFragment;
        }

        public final SecondaryButton copy(String __typename, CardDetailsButtonFragment cardDetailsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsButtonFragment, "cardDetailsButtonFragment");
            return new SecondaryButton(__typename, cardDetailsButtonFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondaryButton)) {
                return false;
            }
            SecondaryButton secondaryButton = (SecondaryButton) other;
            return Intrinsics.areEqual(this.__typename, secondaryButton.__typename) && Intrinsics.areEqual(this.cardDetailsButtonFragment, secondaryButton.cardDetailsButtonFragment);
        }

        public final CardDetailsButtonFragment getCardDetailsButtonFragment() {
            return this.cardDetailsButtonFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.cardDetailsButtonFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "SecondaryButton(__typename=" + this.__typename + ", cardDetailsButtonFragment=" + this.cardDetailsButtonFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public CardDetailsFooterFragment(String str, ButtonLayoutDirection buttonLayoutDirection, PrimaryButton primaryButton, SecondaryButton secondaryButton) {
        Intrinsics.checkNotNullParameter(buttonLayoutDirection, "buttonLayoutDirection");
        this.alertText = str;
        this.buttonLayoutDirection = buttonLayoutDirection;
        this.primaryButton = primaryButton;
        this.secondaryButton = secondaryButton;
    }

    public static /* synthetic */ CardDetailsFooterFragment copy$default(CardDetailsFooterFragment cardDetailsFooterFragment, String str, ButtonLayoutDirection buttonLayoutDirection, PrimaryButton primaryButton, SecondaryButton secondaryButton, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardDetailsFooterFragment.alertText;
        }
        if ((i2 & 2) != 0) {
            buttonLayoutDirection = cardDetailsFooterFragment.buttonLayoutDirection;
        }
        if ((i2 & 4) != 0) {
            primaryButton = cardDetailsFooterFragment.primaryButton;
        }
        if ((i2 & 8) != 0) {
            secondaryButton = cardDetailsFooterFragment.secondaryButton;
        }
        return cardDetailsFooterFragment.copy(str, buttonLayoutDirection, primaryButton, secondaryButton);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlertText() {
        return this.alertText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ButtonLayoutDirection getButtonLayoutDirection() {
        return this.buttonLayoutDirection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PrimaryButton getPrimaryButton() {
        return this.primaryButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SecondaryButton getSecondaryButton() {
        return this.secondaryButton;
    }

    public final CardDetailsFooterFragment copy(String alertText, ButtonLayoutDirection buttonLayoutDirection, PrimaryButton primaryButton, SecondaryButton secondaryButton) {
        Intrinsics.checkNotNullParameter(buttonLayoutDirection, "buttonLayoutDirection");
        return new CardDetailsFooterFragment(alertText, buttonLayoutDirection, primaryButton, secondaryButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardDetailsFooterFragment)) {
            return false;
        }
        CardDetailsFooterFragment cardDetailsFooterFragment = (CardDetailsFooterFragment) other;
        return Intrinsics.areEqual(this.alertText, cardDetailsFooterFragment.alertText) && this.buttonLayoutDirection == cardDetailsFooterFragment.buttonLayoutDirection && Intrinsics.areEqual(this.primaryButton, cardDetailsFooterFragment.primaryButton) && Intrinsics.areEqual(this.secondaryButton, cardDetailsFooterFragment.secondaryButton);
    }

    public final String getAlertText() {
        return this.alertText;
    }

    public final ButtonLayoutDirection getButtonLayoutDirection() {
        return this.buttonLayoutDirection;
    }

    public final PrimaryButton getPrimaryButton() {
        return this.primaryButton;
    }

    public final SecondaryButton getSecondaryButton() {
        return this.secondaryButton;
    }

    public int hashCode() {
        String str = this.alertText;
        int iHashCode = (this.buttonLayoutDirection.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        PrimaryButton primaryButton = this.primaryButton;
        int iHashCode2 = (iHashCode + (primaryButton == null ? 0 : primaryButton.hashCode())) * 31;
        SecondaryButton secondaryButton = this.secondaryButton;
        return iHashCode2 + (secondaryButton != null ? secondaryButton.hashCode() : 0);
    }

    public String toString() {
        return "CardDetailsFooterFragment(alertText=" + this.alertText + ", buttonLayoutDirection=" + this.buttonLayoutDirection + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
