package com.amazon.flex.scheduling.vegas.data.operation;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncrementalOfferQueryOperation.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0018\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/IncrementalOfferQueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/IncrementalOfferQueryOperation$IncrementalOfferDetails;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "options", "Lcom/amazon/flex/scheduling/vegas/data/operation/IncrementalOfferQueryOperation$OfferDetailOptions;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;Lcom/amazon/flex/scheduling/vegas/data/operation/IncrementalOfferQueryOperation$OfferDetailOptions;)V", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "getOptions", "()Lcom/amazon/flex/scheduling/vegas/data/operation/IncrementalOfferQueryOperation$OfferDetailOptions;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IncrementalOfferDetails", "OfferDetailOptions", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IncrementalOfferQueryOperation implements QueryOperation<IncrementalOfferDetails> {
    public static final int $stable = 8;
    private final Offer offer;
    private final OfferDetailOptions options;

    /* JADX INFO: compiled from: IncrementalOfferQueryOperation.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/IncrementalOfferQueryOperation$IncrementalOfferDetails;", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation$QueryResult;", "rows", "", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "<init>", "(Ljava/util/List;)V", "getRows", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class IncrementalOfferDetails implements QueryOperation.QueryResult {
        public static final int $stable = 8;
        private final List<VegasRow> rows;

        /* JADX WARN: Multi-variable type inference failed */
        public IncrementalOfferDetails(List<? extends VegasRow> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            this.rows = rows;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IncrementalOfferDetails copy$default(IncrementalOfferDetails incrementalOfferDetails, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = incrementalOfferDetails.rows;
            }
            return incrementalOfferDetails.copy(list);
        }

        public final List<VegasRow> component1() {
            return this.rows;
        }

        public final IncrementalOfferDetails copy(List<? extends VegasRow> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            return new IncrementalOfferDetails(rows);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IncrementalOfferDetails) && Intrinsics.areEqual(this.rows, ((IncrementalOfferDetails) other).rows);
        }

        public final List<VegasRow> getRows() {
            return this.rows;
        }

        public int hashCode() {
            return this.rows.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("IncrementalOfferDetails(rows=", CrashDetailKeys.CLOSED_PARENTHESIS, this.rows);
        }
    }

    /* JADX INFO: compiled from: IncrementalOfferQueryOperation.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/IncrementalOfferQueryOperation$OfferDetailOptions;", "", "showBlockLengthDisclaimer", "", "showMultiTurnPaymentDisclaimerDescription", "showLargeVehicleInfo", "hidePrice", "<init>", "(ZZZZ)V", "getShowBlockLengthDisclaimer", "()Z", "getShowMultiTurnPaymentDisclaimerDescription", "getShowLargeVehicleInfo", "getHidePrice", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferDetailOptions {
        public static final int $stable = 0;
        private final boolean hidePrice;
        private final boolean showBlockLengthDisclaimer;
        private final boolean showLargeVehicleInfo;
        private final boolean showMultiTurnPaymentDisclaimerDescription;

        public OfferDetailOptions() {
            this(false, false, false, false, 15, null);
        }

        public OfferDetailOptions(boolean z2, boolean z3, boolean z4, boolean z5) {
            this.showBlockLengthDisclaimer = z2;
            this.showMultiTurnPaymentDisclaimerDescription = z3;
            this.showLargeVehicleInfo = z4;
            this.hidePrice = z5;
        }

        public /* synthetic */ OfferDetailOptions(boolean z2, boolean z3, boolean z4, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z3, (i2 & 4) != 0 ? false : z4, (i2 & 8) != 0 ? false : z5);
        }

        public static /* synthetic */ OfferDetailOptions copy$default(OfferDetailOptions offerDetailOptions, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = offerDetailOptions.showBlockLengthDisclaimer;
            }
            if ((i2 & 2) != 0) {
                z3 = offerDetailOptions.showMultiTurnPaymentDisclaimerDescription;
            }
            if ((i2 & 4) != 0) {
                z4 = offerDetailOptions.showLargeVehicleInfo;
            }
            if ((i2 & 8) != 0) {
                z5 = offerDetailOptions.hidePrice;
            }
            return offerDetailOptions.copy(z2, z3, z4, z5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowBlockLengthDisclaimer() {
            return this.showBlockLengthDisclaimer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowMultiTurnPaymentDisclaimerDescription() {
            return this.showMultiTurnPaymentDisclaimerDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getShowLargeVehicleInfo() {
            return this.showLargeVehicleInfo;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getHidePrice() {
            return this.hidePrice;
        }

        public final OfferDetailOptions copy(boolean showBlockLengthDisclaimer, boolean showMultiTurnPaymentDisclaimerDescription, boolean showLargeVehicleInfo, boolean hidePrice) {
            return new OfferDetailOptions(showBlockLengthDisclaimer, showMultiTurnPaymentDisclaimerDescription, showLargeVehicleInfo, hidePrice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferDetailOptions)) {
                return false;
            }
            OfferDetailOptions offerDetailOptions = (OfferDetailOptions) other;
            return this.showBlockLengthDisclaimer == offerDetailOptions.showBlockLengthDisclaimer && this.showMultiTurnPaymentDisclaimerDescription == offerDetailOptions.showMultiTurnPaymentDisclaimerDescription && this.showLargeVehicleInfo == offerDetailOptions.showLargeVehicleInfo && this.hidePrice == offerDetailOptions.hidePrice;
        }

        public final boolean getHidePrice() {
            return this.hidePrice;
        }

        public final boolean getShowBlockLengthDisclaimer() {
            return this.showBlockLengthDisclaimer;
        }

        public final boolean getShowLargeVehicleInfo() {
            return this.showLargeVehicleInfo;
        }

        public final boolean getShowMultiTurnPaymentDisclaimerDescription() {
            return this.showMultiTurnPaymentDisclaimerDescription;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hidePrice) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.showBlockLengthDisclaimer) * 31, 31, this.showMultiTurnPaymentDisclaimerDescription), 31, this.showLargeVehicleInfo);
        }

        public String toString() {
            boolean z2 = this.showBlockLengthDisclaimer;
            boolean z3 = this.showMultiTurnPaymentDisclaimerDescription;
            return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(SavedStateReader$$ExternalSyntheticOutline0.m("OfferDetailOptions(showBlockLengthDisclaimer=", ", showMultiTurnPaymentDisclaimerDescription=", ", showLargeVehicleInfo=", z2, z3), this.showLargeVehicleInfo, ", hidePrice=", this.hidePrice, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public IncrementalOfferQueryOperation(Offer offer, OfferDetailOptions options) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(options, "options");
        this.offer = offer;
        this.options = options;
    }

    public /* synthetic */ IncrementalOfferQueryOperation(Offer offer, OfferDetailOptions offerDetailOptions, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            offerDetailOptions = new OfferDetailOptions(false, false, false, false, 15, null);
        }
        this(offer, offerDetailOptions);
    }

    public static /* synthetic */ IncrementalOfferQueryOperation copy$default(IncrementalOfferQueryOperation incrementalOfferQueryOperation, Offer offer, OfferDetailOptions offerDetailOptions, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offer = incrementalOfferQueryOperation.offer;
        }
        if ((i2 & 2) != 0) {
            offerDetailOptions = incrementalOfferQueryOperation.options;
        }
        return incrementalOfferQueryOperation.copy(offer, offerDetailOptions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OfferDetailOptions getOptions() {
        return this.options;
    }

    public final IncrementalOfferQueryOperation copy(Offer offer, OfferDetailOptions options) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(options, "options");
        return new IncrementalOfferQueryOperation(offer, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncrementalOfferQueryOperation)) {
            return false;
        }
        IncrementalOfferQueryOperation incrementalOfferQueryOperation = (IncrementalOfferQueryOperation) other;
        return Intrinsics.areEqual(this.offer, incrementalOfferQueryOperation.offer) && Intrinsics.areEqual(this.options, incrementalOfferQueryOperation.options);
    }

    public final Offer getOffer() {
        return this.offer;
    }

    public final OfferDetailOptions getOptions() {
        return this.options;
    }

    public int hashCode() {
        return this.options.hashCode() + (this.offer.hashCode() * 31);
    }

    public String toString() {
        return "IncrementalOfferQueryOperation(offer=" + this.offer + ", options=" + this.options + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
