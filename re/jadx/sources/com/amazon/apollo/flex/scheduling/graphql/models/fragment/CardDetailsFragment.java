package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.datastore.appsync.ModelWithMetadataAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardDetailsFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u000534567B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJT\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010\u0018R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001c¨\u00068"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment;", "", "", "navigationTitle", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$HeaderAlert;", "headerAlert", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$HeaderRow;", "headerRows", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Content;", "content", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Footer;", com.withpersona.sdk2.inquiry.network.dto.ui.components.Footer.type, "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Metadata;", "metadata", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$HeaderAlert;Ljava/util/List;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Content;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Footer;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Metadata;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$HeaderAlert;", "component3", "()Ljava/util/List;", "component4", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Content;", "component5", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Footer;", "component6", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Metadata;", "copy", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$HeaderAlert;Ljava/util/List;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Content;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Footer;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Metadata;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNavigationTitle", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$HeaderAlert;", "getHeaderAlert", "Ljava/util/List;", "getHeaderRows", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Content;", "getContent", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Footer;", "getFooter", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Metadata;", "getMetadata", "HeaderAlert", "HeaderRow", "Content", "Footer", "Metadata", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CardDetailsFragment {
    private final Content content;
    private final Footer footer;
    private final HeaderAlert headerAlert;
    private final List<HeaderRow> headerRows;
    private final Metadata metadata;
    private final String navigationTitle;

    /* JADX INFO: compiled from: CardDetailsFragment.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Content;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "cardDetailsContentFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsContentFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsContentFragment;)V", "get__typename", "()Ljava/lang/String;", "getCardDetailsContentFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsContentFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Content {
        private final String __typename;
        private final CardDetailsContentFragment cardDetailsContentFragment;

        public Content(String __typename, CardDetailsContentFragment cardDetailsContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsContentFragment, "cardDetailsContentFragment");
            this.__typename = __typename;
            this.cardDetailsContentFragment = cardDetailsContentFragment;
        }

        public static /* synthetic */ Content copy$default(Content content, String str, CardDetailsContentFragment cardDetailsContentFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = content.__typename;
            }
            if ((i2 & 2) != 0) {
                cardDetailsContentFragment = content.cardDetailsContentFragment;
            }
            return content.copy(str, cardDetailsContentFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardDetailsContentFragment getCardDetailsContentFragment() {
            return this.cardDetailsContentFragment;
        }

        public final Content copy(String __typename, CardDetailsContentFragment cardDetailsContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsContentFragment, "cardDetailsContentFragment");
            return new Content(__typename, cardDetailsContentFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.areEqual(this.__typename, content.__typename) && Intrinsics.areEqual(this.cardDetailsContentFragment, content.cardDetailsContentFragment);
        }

        public final CardDetailsContentFragment getCardDetailsContentFragment() {
            return this.cardDetailsContentFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.cardDetailsContentFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "Content(__typename=" + this.__typename + ", cardDetailsContentFragment=" + this.cardDetailsContentFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CardDetailsFragment.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Footer;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "cardDetailsFooterFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment;)V", "get__typename", "()Ljava/lang/String;", "getCardDetailsFooterFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFooterFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Footer {
        private final String __typename;
        private final CardDetailsFooterFragment cardDetailsFooterFragment;

        public Footer(String __typename, CardDetailsFooterFragment cardDetailsFooterFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsFooterFragment, "cardDetailsFooterFragment");
            this.__typename = __typename;
            this.cardDetailsFooterFragment = cardDetailsFooterFragment;
        }

        public static /* synthetic */ Footer copy$default(Footer footer, String str, CardDetailsFooterFragment cardDetailsFooterFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = footer.__typename;
            }
            if ((i2 & 2) != 0) {
                cardDetailsFooterFragment = footer.cardDetailsFooterFragment;
            }
            return footer.copy(str, cardDetailsFooterFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardDetailsFooterFragment getCardDetailsFooterFragment() {
            return this.cardDetailsFooterFragment;
        }

        public final Footer copy(String __typename, CardDetailsFooterFragment cardDetailsFooterFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsFooterFragment, "cardDetailsFooterFragment");
            return new Footer(__typename, cardDetailsFooterFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.areEqual(this.__typename, footer.__typename) && Intrinsics.areEqual(this.cardDetailsFooterFragment, footer.cardDetailsFooterFragment);
        }

        public final CardDetailsFooterFragment getCardDetailsFooterFragment() {
            return this.cardDetailsFooterFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.cardDetailsFooterFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "Footer(__typename=" + this.__typename + ", cardDetailsFooterFragment=" + this.cardDetailsFooterFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CardDetailsFragment.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$HeaderAlert;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "rdsAlertFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RdsAlertFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RdsAlertFragment;)V", "get__typename", "()Ljava/lang/String;", "getRdsAlertFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RdsAlertFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HeaderAlert {
        private final String __typename;
        private final RdsAlertFragment rdsAlertFragment;

        public HeaderAlert(String __typename, RdsAlertFragment rdsAlertFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(rdsAlertFragment, "rdsAlertFragment");
            this.__typename = __typename;
            this.rdsAlertFragment = rdsAlertFragment;
        }

        public static /* synthetic */ HeaderAlert copy$default(HeaderAlert headerAlert, String str, RdsAlertFragment rdsAlertFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = headerAlert.__typename;
            }
            if ((i2 & 2) != 0) {
                rdsAlertFragment = headerAlert.rdsAlertFragment;
            }
            return headerAlert.copy(str, rdsAlertFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RdsAlertFragment getRdsAlertFragment() {
            return this.rdsAlertFragment;
        }

        public final HeaderAlert copy(String __typename, RdsAlertFragment rdsAlertFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(rdsAlertFragment, "rdsAlertFragment");
            return new HeaderAlert(__typename, rdsAlertFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderAlert)) {
                return false;
            }
            HeaderAlert headerAlert = (HeaderAlert) other;
            return Intrinsics.areEqual(this.__typename, headerAlert.__typename) && Intrinsics.areEqual(this.rdsAlertFragment, headerAlert.rdsAlertFragment);
        }

        public final RdsAlertFragment getRdsAlertFragment() {
            return this.rdsAlertFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.rdsAlertFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "HeaderAlert(__typename=" + this.__typename + ", rdsAlertFragment=" + this.rdsAlertFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CardDetailsFragment.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$HeaderRow;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "cardDetailsRowFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsRowFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsRowFragment;)V", "get__typename", "()Ljava/lang/String;", "getCardDetailsRowFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsRowFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HeaderRow {
        private final String __typename;
        private final CardDetailsRowFragment cardDetailsRowFragment;

        public HeaderRow(String __typename, CardDetailsRowFragment cardDetailsRowFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsRowFragment, "cardDetailsRowFragment");
            this.__typename = __typename;
            this.cardDetailsRowFragment = cardDetailsRowFragment;
        }

        public static /* synthetic */ HeaderRow copy$default(HeaderRow headerRow, String str, CardDetailsRowFragment cardDetailsRowFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = headerRow.__typename;
            }
            if ((i2 & 2) != 0) {
                cardDetailsRowFragment = headerRow.cardDetailsRowFragment;
            }
            return headerRow.copy(str, cardDetailsRowFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardDetailsRowFragment getCardDetailsRowFragment() {
            return this.cardDetailsRowFragment;
        }

        public final HeaderRow copy(String __typename, CardDetailsRowFragment cardDetailsRowFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsRowFragment, "cardDetailsRowFragment");
            return new HeaderRow(__typename, cardDetailsRowFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderRow)) {
                return false;
            }
            HeaderRow headerRow = (HeaderRow) other;
            return Intrinsics.areEqual(this.__typename, headerRow.__typename) && Intrinsics.areEqual(this.cardDetailsRowFragment, headerRow.cardDetailsRowFragment);
        }

        public final CardDetailsRowFragment getCardDetailsRowFragment() {
            return this.cardDetailsRowFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.cardDetailsRowFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "HeaderRow(__typename=" + this.__typename + ", cardDetailsRowFragment=" + this.cardDetailsRowFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CardDetailsFragment.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsFragment$Metadata;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "cardDetailsMetadataFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsMetadataFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsMetadataFragment;)V", "get__typename", "()Ljava/lang/String;", "getCardDetailsMetadataFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsMetadataFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Metadata {
        private final String __typename;
        private final CardDetailsMetadataFragment cardDetailsMetadataFragment;

        public Metadata(String __typename, CardDetailsMetadataFragment cardDetailsMetadataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsMetadataFragment, "cardDetailsMetadataFragment");
            this.__typename = __typename;
            this.cardDetailsMetadataFragment = cardDetailsMetadataFragment;
        }

        public static /* synthetic */ Metadata copy$default(Metadata metadata, String str, CardDetailsMetadataFragment cardDetailsMetadataFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = metadata.__typename;
            }
            if ((i2 & 2) != 0) {
                cardDetailsMetadataFragment = metadata.cardDetailsMetadataFragment;
            }
            return metadata.copy(str, cardDetailsMetadataFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardDetailsMetadataFragment getCardDetailsMetadataFragment() {
            return this.cardDetailsMetadataFragment;
        }

        public final Metadata copy(String __typename, CardDetailsMetadataFragment cardDetailsMetadataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardDetailsMetadataFragment, "cardDetailsMetadataFragment");
            return new Metadata(__typename, cardDetailsMetadataFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) other;
            return Intrinsics.areEqual(this.__typename, metadata.__typename) && Intrinsics.areEqual(this.cardDetailsMetadataFragment, metadata.cardDetailsMetadataFragment);
        }

        public final CardDetailsMetadataFragment getCardDetailsMetadataFragment() {
            return this.cardDetailsMetadataFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.cardDetailsMetadataFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "Metadata(__typename=" + this.__typename + ", cardDetailsMetadataFragment=" + this.cardDetailsMetadataFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public CardDetailsFragment(String navigationTitle, HeaderAlert headerAlert, List<HeaderRow> headerRows, Content content, Footer footer, Metadata metadata) {
        Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
        Intrinsics.checkNotNullParameter(headerRows, "headerRows");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.navigationTitle = navigationTitle;
        this.headerAlert = headerAlert;
        this.headerRows = headerRows;
        this.content = content;
        this.footer = footer;
        this.metadata = metadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardDetailsFragment copy$default(CardDetailsFragment cardDetailsFragment, String str, HeaderAlert headerAlert, List list, Content content, Footer footer, Metadata metadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardDetailsFragment.navigationTitle;
        }
        if ((i2 & 2) != 0) {
            headerAlert = cardDetailsFragment.headerAlert;
        }
        if ((i2 & 4) != 0) {
            list = cardDetailsFragment.headerRows;
        }
        if ((i2 & 8) != 0) {
            content = cardDetailsFragment.content;
        }
        if ((i2 & 16) != 0) {
            footer = cardDetailsFragment.footer;
        }
        if ((i2 & 32) != 0) {
            metadata = cardDetailsFragment.metadata;
        }
        Footer footer2 = footer;
        Metadata metadata2 = metadata;
        return cardDetailsFragment.copy(str, headerAlert, list, content, footer2, metadata2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNavigationTitle() {
        return this.navigationTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HeaderAlert getHeaderAlert() {
        return this.headerAlert;
    }

    public final List<HeaderRow> component3() {
        return this.headerRows;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final CardDetailsFragment copy(String navigationTitle, HeaderAlert headerAlert, List<HeaderRow> headerRows, Content content, Footer footer, Metadata metadata) {
        Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
        Intrinsics.checkNotNullParameter(headerRows, "headerRows");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(footer, "footer");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new CardDetailsFragment(navigationTitle, headerAlert, headerRows, content, footer, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardDetailsFragment)) {
            return false;
        }
        CardDetailsFragment cardDetailsFragment = (CardDetailsFragment) other;
        return Intrinsics.areEqual(this.navigationTitle, cardDetailsFragment.navigationTitle) && Intrinsics.areEqual(this.headerAlert, cardDetailsFragment.headerAlert) && Intrinsics.areEqual(this.headerRows, cardDetailsFragment.headerRows) && Intrinsics.areEqual(this.content, cardDetailsFragment.content) && Intrinsics.areEqual(this.footer, cardDetailsFragment.footer) && Intrinsics.areEqual(this.metadata, cardDetailsFragment.metadata);
    }

    public final Content getContent() {
        return this.content;
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final HeaderAlert getHeaderAlert() {
        return this.headerAlert;
    }

    public final List<HeaderRow> getHeaderRows() {
        return this.headerRows;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final String getNavigationTitle() {
        return this.navigationTitle;
    }

    public int hashCode() {
        int iHashCode = this.navigationTitle.hashCode() * 31;
        HeaderAlert headerAlert = this.headerAlert;
        return this.metadata.hashCode() + ((this.footer.hashCode() + ((this.content.hashCode() + B$$ExternalSyntheticOutline0.m((iHashCode + (headerAlert == null ? 0 : headerAlert.hashCode())) * 31, 31, this.headerRows)) * 31)) * 31);
    }

    public String toString() {
        return "CardDetailsFragment(navigationTitle=" + this.navigationTitle + ", headerAlert=" + this.headerAlert + ", headerRows=" + this.headerRows + ", content=" + this.content + ", footer=" + this.footer + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
