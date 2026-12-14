package com.amazon.flex.scheduling.data.offer;

import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.offers.offerdetails.presentation.configuration.OfferDetailsViewConfiguration;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ReserveNowModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\n\u0010\u0013\u001a\u00020\u0007H\u0096\u0080\u0004J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\nHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/ReserveNowModel;", "", "offerList", "", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "offerDetailsViewConfigurations", "", "", "Lcom/amazon/flex/scheduling/offers/offerdetails/presentation/configuration/OfferDetailsViewConfiguration;", "refreshInterval", "", "<init>", "(Ljava/util/List;Ljava/util/Map;I)V", "getOfferList", "()Ljava/util/List;", "getOfferDetailsViewConfigurations", "()Ljava/util/Map;", "getRefreshInterval", "()I", "toString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReserveNowModel {
    public static final int $stable = 8;
    private final Map<String, OfferDetailsViewConfiguration> offerDetailsViewConfigurations;
    private final List<Offer> offerList;
    private final int refreshInterval;

    /* JADX WARN: Multi-variable type inference failed */
    public ReserveNowModel(List<Offer> offerList, Map<String, ? extends OfferDetailsViewConfiguration> offerDetailsViewConfigurations, int i2) {
        Intrinsics.checkNotNullParameter(offerList, "offerList");
        Intrinsics.checkNotNullParameter(offerDetailsViewConfigurations, "offerDetailsViewConfigurations");
        this.offerList = offerList;
        this.offerDetailsViewConfigurations = offerDetailsViewConfigurations;
        this.refreshInterval = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReserveNowModel copy$default(ReserveNowModel reserveNowModel, List list, Map map, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = reserveNowModel.offerList;
        }
        if ((i3 & 2) != 0) {
            map = reserveNowModel.offerDetailsViewConfigurations;
        }
        if ((i3 & 4) != 0) {
            i2 = reserveNowModel.refreshInterval;
        }
        return reserveNowModel.copy(list, map, i2);
    }

    public final List<Offer> component1() {
        return this.offerList;
    }

    public final Map<String, OfferDetailsViewConfiguration> component2() {
        return this.offerDetailsViewConfigurations;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRefreshInterval() {
        return this.refreshInterval;
    }

    public final ReserveNowModel copy(List<Offer> offerList, Map<String, ? extends OfferDetailsViewConfiguration> offerDetailsViewConfigurations, int refreshInterval) {
        Intrinsics.checkNotNullParameter(offerList, "offerList");
        Intrinsics.checkNotNullParameter(offerDetailsViewConfigurations, "offerDetailsViewConfigurations");
        return new ReserveNowModel(offerList, offerDetailsViewConfigurations, refreshInterval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReserveNowModel)) {
            return false;
        }
        ReserveNowModel reserveNowModel = (ReserveNowModel) other;
        return Intrinsics.areEqual(this.offerList, reserveNowModel.offerList) && Intrinsics.areEqual(this.offerDetailsViewConfigurations, reserveNowModel.offerDetailsViewConfigurations) && this.refreshInterval == reserveNowModel.refreshInterval;
    }

    public final Map<String, OfferDetailsViewConfiguration> getOfferDetailsViewConfigurations() {
        return this.offerDetailsViewConfigurations;
    }

    public final List<Offer> getOfferList() {
        return this.offerList;
    }

    public final int getRefreshInterval() {
        return this.refreshInterval;
    }

    public int hashCode() {
        return Integer.hashCode(this.refreshInterval) + DoubleList$$ExternalSyntheticOutline0.m(this.offerDetailsViewConfigurations, this.offerList.hashCode() * 31, 31);
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("OfferGroup(offerCount:", this.offerList.size(), ", refreshInterval:", this.refreshInterval, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
