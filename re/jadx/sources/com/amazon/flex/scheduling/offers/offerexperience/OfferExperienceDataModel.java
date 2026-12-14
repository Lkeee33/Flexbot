package com.amazon.flex.scheduling.offers.offerexperience;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.OfferTabs;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferExperienceInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceDataModel;", "", "id", "", "tab", "Lcom/amazon/flex/scheduling/data/offer/OfferTabs;", "<init>", "(ILcom/amazon/flex/scheduling/data/offer/OfferTabs;)V", "getId", "()I", "getTab", "()Lcom/amazon/flex/scheduling/data/offer/OfferTabs;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfferExperienceDataModel {
    public static final int $stable = 0;
    private final int id;
    private final OfferTabs tab;

    public OfferExperienceDataModel(int i2, OfferTabs tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.id = i2;
        this.tab = tab;
    }

    public static /* synthetic */ OfferExperienceDataModel copy$default(OfferExperienceDataModel offerExperienceDataModel, int i2, OfferTabs offerTabs, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = offerExperienceDataModel.id;
        }
        if ((i3 & 2) != 0) {
            offerTabs = offerExperienceDataModel.tab;
        }
        return offerExperienceDataModel.copy(i2, offerTabs);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OfferTabs getTab() {
        return this.tab;
    }

    public final OfferExperienceDataModel copy(int id, OfferTabs tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        return new OfferExperienceDataModel(id, tab);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferExperienceDataModel)) {
            return false;
        }
        OfferExperienceDataModel offerExperienceDataModel = (OfferExperienceDataModel) other;
        return this.id == offerExperienceDataModel.id && this.tab == offerExperienceDataModel.tab;
    }

    public final int getId() {
        return this.id;
    }

    public final OfferTabs getTab() {
        return this.tab;
    }

    public int hashCode() {
        return this.tab.hashCode() + (Integer.hashCode(this.id) * 31);
    }

    public String toString() {
        return "OfferExperienceDataModel(id=" + this.id + ", tab=" + this.tab + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
