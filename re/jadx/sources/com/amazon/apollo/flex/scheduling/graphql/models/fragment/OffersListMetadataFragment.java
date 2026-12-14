package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffersListMetadataFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/OffersListMetadataFragment;", "", "", "refreshInterval", "<init>", "(Ljava/lang/Double;)V", "component1", "()Ljava/lang/Double;", "copy", "(Ljava/lang/Double;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/OffersListMetadataFragment;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getRefreshInterval", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OffersListMetadataFragment {
    private final Double refreshInterval;

    public OffersListMetadataFragment(Double d2) {
        this.refreshInterval = d2;
    }

    public static /* synthetic */ OffersListMetadataFragment copy$default(OffersListMetadataFragment offersListMetadataFragment, Double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = offersListMetadataFragment.refreshInterval;
        }
        return offersListMetadataFragment.copy(d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getRefreshInterval() {
        return this.refreshInterval;
    }

    public final OffersListMetadataFragment copy(Double refreshInterval) {
        return new OffersListMetadataFragment(refreshInterval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OffersListMetadataFragment) && Intrinsics.areEqual((Object) this.refreshInterval, (Object) ((OffersListMetadataFragment) other).refreshInterval);
    }

    public final Double getRefreshInterval() {
        return this.refreshInterval;
    }

    public int hashCode() {
        Double d2 = this.refreshInterval;
        if (d2 == null) {
            return 0;
        }
        return d2.hashCode();
    }

    public String toString() {
        return "OffersListMetadataFragment(refreshInterval=" + this.refreshInterval + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
