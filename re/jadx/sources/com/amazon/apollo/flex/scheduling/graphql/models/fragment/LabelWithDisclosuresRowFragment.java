package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.Q$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LabelWithDisclosuresRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelWithDisclosuresRowFragment;", "", "", "primaryLabelText", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelWithDisclosuresRowFragment$Disclosure;", "disclosures", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelWithDisclosuresRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimaryLabelText", "Ljava/util/List;", "getDisclosures", "Disclosure", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LabelWithDisclosuresRowFragment {
    private final List<Disclosure> disclosures;
    private final String primaryLabelText;

    /* JADX INFO: compiled from: LabelWithDisclosuresRowFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelWithDisclosuresRowFragment$Disclosure;", "", "headerText", "", "descriptionText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getDescriptionText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Disclosure {
        private final String descriptionText;
        private final String headerText;

        public Disclosure(String str, String descriptionText) {
            Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
            this.headerText = str;
            this.descriptionText = descriptionText;
        }

        public static /* synthetic */ Disclosure copy$default(Disclosure disclosure, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = disclosure.headerText;
            }
            if ((i2 & 2) != 0) {
                str2 = disclosure.descriptionText;
            }
            return disclosure.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescriptionText() {
            return this.descriptionText;
        }

        public final Disclosure copy(String headerText, String descriptionText) {
            Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
            return new Disclosure(headerText, descriptionText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disclosure)) {
                return false;
            }
            Disclosure disclosure = (Disclosure) other;
            return Intrinsics.areEqual(this.headerText, disclosure.headerText) && Intrinsics.areEqual(this.descriptionText, disclosure.descriptionText);
        }

        public final String getDescriptionText() {
            return this.descriptionText;
        }

        public final String getHeaderText() {
            return this.headerText;
        }

        public int hashCode() {
            String str = this.headerText;
            return this.descriptionText.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Disclosure(headerText=", this.headerText, ", descriptionText=", this.descriptionText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public LabelWithDisclosuresRowFragment(String primaryLabelText, List<Disclosure> disclosures) {
        Intrinsics.checkNotNullParameter(primaryLabelText, "primaryLabelText");
        Intrinsics.checkNotNullParameter(disclosures, "disclosures");
        this.primaryLabelText = primaryLabelText;
        this.disclosures = disclosures;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LabelWithDisclosuresRowFragment copy$default(LabelWithDisclosuresRowFragment labelWithDisclosuresRowFragment, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = labelWithDisclosuresRowFragment.primaryLabelText;
        }
        if ((i2 & 2) != 0) {
            list = labelWithDisclosuresRowFragment.disclosures;
        }
        return labelWithDisclosuresRowFragment.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryLabelText() {
        return this.primaryLabelText;
    }

    public final List<Disclosure> component2() {
        return this.disclosures;
    }

    public final LabelWithDisclosuresRowFragment copy(String primaryLabelText, List<Disclosure> disclosures) {
        Intrinsics.checkNotNullParameter(primaryLabelText, "primaryLabelText");
        Intrinsics.checkNotNullParameter(disclosures, "disclosures");
        return new LabelWithDisclosuresRowFragment(primaryLabelText, disclosures);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelWithDisclosuresRowFragment)) {
            return false;
        }
        LabelWithDisclosuresRowFragment labelWithDisclosuresRowFragment = (LabelWithDisclosuresRowFragment) other;
        return Intrinsics.areEqual(this.primaryLabelText, labelWithDisclosuresRowFragment.primaryLabelText) && Intrinsics.areEqual(this.disclosures, labelWithDisclosuresRowFragment.disclosures);
    }

    public final List<Disclosure> getDisclosures() {
        return this.disclosures;
    }

    public final String getPrimaryLabelText() {
        return this.primaryLabelText;
    }

    public int hashCode() {
        return this.disclosures.hashCode() + (this.primaryLabelText.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("LabelWithDisclosuresRowFragment(primaryLabelText=", this.primaryLabelText, ", disclosures=", CrashDetailKeys.CLOSED_PARENTHESIS, this.disclosures);
    }
}
