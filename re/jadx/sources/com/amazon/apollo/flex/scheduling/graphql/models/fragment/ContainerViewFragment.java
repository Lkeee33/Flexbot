package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.datastore.appsync.ModelWithMetadataAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerViewFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJb\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u001bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b5\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u0010\u001f¨\u00068"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerViewFragment;", "", "", ModelWithMetadataAdapter.TYPE_NAME, "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/InformationalLabelsViewFragment;", "informationalLabelsViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndAlertViewFragment;", "labelAndAlertViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndBadgeViewFragment;", "labelAndBadgeViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelBadgeAndImageViewFragment;", "labelBadgeAndImageViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentDeliveryCutOffViewFragment;", "timePaymentDeliveryCutOffViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentViewFragment;", "timePaymentViewFragment", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/InformationalLabelsViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndAlertViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndBadgeViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelBadgeAndImageViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentDeliveryCutOffViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentViewFragment;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/InformationalLabelsViewFragment;", "component3", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndAlertViewFragment;", "component4", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndBadgeViewFragment;", "component5", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelBadgeAndImageViewFragment;", "component6", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentDeliveryCutOffViewFragment;", "component7", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentViewFragment;", "copy", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/InformationalLabelsViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndAlertViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndBadgeViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelBadgeAndImageViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentDeliveryCutOffViewFragment;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentViewFragment;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerViewFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "get__typename", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/InformationalLabelsViewFragment;", "getInformationalLabelsViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndAlertViewFragment;", "getLabelAndAlertViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelAndBadgeViewFragment;", "getLabelAndBadgeViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/LabelBadgeAndImageViewFragment;", "getLabelBadgeAndImageViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentDeliveryCutOffViewFragment;", "getTimePaymentDeliveryCutOffViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentViewFragment;", "getTimePaymentViewFragment", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContainerViewFragment {
    private final String __typename;
    private final InformationalLabelsViewFragment informationalLabelsViewFragment;
    private final LabelAndAlertViewFragment labelAndAlertViewFragment;
    private final LabelAndBadgeViewFragment labelAndBadgeViewFragment;
    private final LabelBadgeAndImageViewFragment labelBadgeAndImageViewFragment;
    private final TimePaymentDeliveryCutOffViewFragment timePaymentDeliveryCutOffViewFragment;
    private final TimePaymentViewFragment timePaymentViewFragment;

    public ContainerViewFragment(String __typename, InformationalLabelsViewFragment informationalLabelsViewFragment, LabelAndAlertViewFragment labelAndAlertViewFragment, LabelAndBadgeViewFragment labelAndBadgeViewFragment, LabelBadgeAndImageViewFragment labelBadgeAndImageViewFragment, TimePaymentDeliveryCutOffViewFragment timePaymentDeliveryCutOffViewFragment, TimePaymentViewFragment timePaymentViewFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.informationalLabelsViewFragment = informationalLabelsViewFragment;
        this.labelAndAlertViewFragment = labelAndAlertViewFragment;
        this.labelAndBadgeViewFragment = labelAndBadgeViewFragment;
        this.labelBadgeAndImageViewFragment = labelBadgeAndImageViewFragment;
        this.timePaymentDeliveryCutOffViewFragment = timePaymentDeliveryCutOffViewFragment;
        this.timePaymentViewFragment = timePaymentViewFragment;
    }

    public static /* synthetic */ ContainerViewFragment copy$default(ContainerViewFragment containerViewFragment, String str, InformationalLabelsViewFragment informationalLabelsViewFragment, LabelAndAlertViewFragment labelAndAlertViewFragment, LabelAndBadgeViewFragment labelAndBadgeViewFragment, LabelBadgeAndImageViewFragment labelBadgeAndImageViewFragment, TimePaymentDeliveryCutOffViewFragment timePaymentDeliveryCutOffViewFragment, TimePaymentViewFragment timePaymentViewFragment, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = containerViewFragment.__typename;
        }
        if ((i2 & 2) != 0) {
            informationalLabelsViewFragment = containerViewFragment.informationalLabelsViewFragment;
        }
        if ((i2 & 4) != 0) {
            labelAndAlertViewFragment = containerViewFragment.labelAndAlertViewFragment;
        }
        if ((i2 & 8) != 0) {
            labelAndBadgeViewFragment = containerViewFragment.labelAndBadgeViewFragment;
        }
        if ((i2 & 16) != 0) {
            labelBadgeAndImageViewFragment = containerViewFragment.labelBadgeAndImageViewFragment;
        }
        if ((i2 & 32) != 0) {
            timePaymentDeliveryCutOffViewFragment = containerViewFragment.timePaymentDeliveryCutOffViewFragment;
        }
        if ((i2 & 64) != 0) {
            timePaymentViewFragment = containerViewFragment.timePaymentViewFragment;
        }
        TimePaymentDeliveryCutOffViewFragment timePaymentDeliveryCutOffViewFragment2 = timePaymentDeliveryCutOffViewFragment;
        TimePaymentViewFragment timePaymentViewFragment2 = timePaymentViewFragment;
        LabelBadgeAndImageViewFragment labelBadgeAndImageViewFragment2 = labelBadgeAndImageViewFragment;
        LabelAndAlertViewFragment labelAndAlertViewFragment2 = labelAndAlertViewFragment;
        return containerViewFragment.copy(str, informationalLabelsViewFragment, labelAndAlertViewFragment2, labelAndBadgeViewFragment, labelBadgeAndImageViewFragment2, timePaymentDeliveryCutOffViewFragment2, timePaymentViewFragment2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InformationalLabelsViewFragment getInformationalLabelsViewFragment() {
        return this.informationalLabelsViewFragment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LabelAndAlertViewFragment getLabelAndAlertViewFragment() {
        return this.labelAndAlertViewFragment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LabelAndBadgeViewFragment getLabelAndBadgeViewFragment() {
        return this.labelAndBadgeViewFragment;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LabelBadgeAndImageViewFragment getLabelBadgeAndImageViewFragment() {
        return this.labelBadgeAndImageViewFragment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TimePaymentDeliveryCutOffViewFragment getTimePaymentDeliveryCutOffViewFragment() {
        return this.timePaymentDeliveryCutOffViewFragment;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TimePaymentViewFragment getTimePaymentViewFragment() {
        return this.timePaymentViewFragment;
    }

    public final ContainerViewFragment copy(String __typename, InformationalLabelsViewFragment informationalLabelsViewFragment, LabelAndAlertViewFragment labelAndAlertViewFragment, LabelAndBadgeViewFragment labelAndBadgeViewFragment, LabelBadgeAndImageViewFragment labelBadgeAndImageViewFragment, TimePaymentDeliveryCutOffViewFragment timePaymentDeliveryCutOffViewFragment, TimePaymentViewFragment timePaymentViewFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new ContainerViewFragment(__typename, informationalLabelsViewFragment, labelAndAlertViewFragment, labelAndBadgeViewFragment, labelBadgeAndImageViewFragment, timePaymentDeliveryCutOffViewFragment, timePaymentViewFragment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerViewFragment)) {
            return false;
        }
        ContainerViewFragment containerViewFragment = (ContainerViewFragment) other;
        return Intrinsics.areEqual(this.__typename, containerViewFragment.__typename) && Intrinsics.areEqual(this.informationalLabelsViewFragment, containerViewFragment.informationalLabelsViewFragment) && Intrinsics.areEqual(this.labelAndAlertViewFragment, containerViewFragment.labelAndAlertViewFragment) && Intrinsics.areEqual(this.labelAndBadgeViewFragment, containerViewFragment.labelAndBadgeViewFragment) && Intrinsics.areEqual(this.labelBadgeAndImageViewFragment, containerViewFragment.labelBadgeAndImageViewFragment) && Intrinsics.areEqual(this.timePaymentDeliveryCutOffViewFragment, containerViewFragment.timePaymentDeliveryCutOffViewFragment) && Intrinsics.areEqual(this.timePaymentViewFragment, containerViewFragment.timePaymentViewFragment);
    }

    public final InformationalLabelsViewFragment getInformationalLabelsViewFragment() {
        return this.informationalLabelsViewFragment;
    }

    public final LabelAndAlertViewFragment getLabelAndAlertViewFragment() {
        return this.labelAndAlertViewFragment;
    }

    public final LabelAndBadgeViewFragment getLabelAndBadgeViewFragment() {
        return this.labelAndBadgeViewFragment;
    }

    public final LabelBadgeAndImageViewFragment getLabelBadgeAndImageViewFragment() {
        return this.labelBadgeAndImageViewFragment;
    }

    public final TimePaymentDeliveryCutOffViewFragment getTimePaymentDeliveryCutOffViewFragment() {
        return this.timePaymentDeliveryCutOffViewFragment;
    }

    public final TimePaymentViewFragment getTimePaymentViewFragment() {
        return this.timePaymentViewFragment;
    }

    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        InformationalLabelsViewFragment informationalLabelsViewFragment = this.informationalLabelsViewFragment;
        int iHashCode2 = (iHashCode + (informationalLabelsViewFragment == null ? 0 : informationalLabelsViewFragment.hashCode())) * 31;
        LabelAndAlertViewFragment labelAndAlertViewFragment = this.labelAndAlertViewFragment;
        int iHashCode3 = (iHashCode2 + (labelAndAlertViewFragment == null ? 0 : labelAndAlertViewFragment.hashCode())) * 31;
        LabelAndBadgeViewFragment labelAndBadgeViewFragment = this.labelAndBadgeViewFragment;
        int iHashCode4 = (iHashCode3 + (labelAndBadgeViewFragment == null ? 0 : labelAndBadgeViewFragment.hashCode())) * 31;
        LabelBadgeAndImageViewFragment labelBadgeAndImageViewFragment = this.labelBadgeAndImageViewFragment;
        int iHashCode5 = (iHashCode4 + (labelBadgeAndImageViewFragment == null ? 0 : labelBadgeAndImageViewFragment.hashCode())) * 31;
        TimePaymentDeliveryCutOffViewFragment timePaymentDeliveryCutOffViewFragment = this.timePaymentDeliveryCutOffViewFragment;
        int iHashCode6 = (iHashCode5 + (timePaymentDeliveryCutOffViewFragment == null ? 0 : timePaymentDeliveryCutOffViewFragment.hashCode())) * 31;
        TimePaymentViewFragment timePaymentViewFragment = this.timePaymentViewFragment;
        return iHashCode6 + (timePaymentViewFragment != null ? timePaymentViewFragment.hashCode() : 0);
    }

    public String toString() {
        return "ContainerViewFragment(__typename=" + this.__typename + ", informationalLabelsViewFragment=" + this.informationalLabelsViewFragment + ", labelAndAlertViewFragment=" + this.labelAndAlertViewFragment + ", labelAndBadgeViewFragment=" + this.labelAndBadgeViewFragment + ", labelBadgeAndImageViewFragment=" + this.labelBadgeAndImageViewFragment + ", timePaymentDeliveryCutOffViewFragment=" + this.timePaymentDeliveryCutOffViewFragment + ", timePaymentViewFragment=" + this.timePaymentViewFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
