package com.amazon.flex.scheduling.offers.requestoffers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.flex.scheduling.offers.offerlist.external.OfferDetailsAction;
import com.amazon.flex.scheduling.offers.requestoffers.data.OfferGroupModel;
import com.amazon.flex.scheduling.offers.reserveoffers.AvailableNowInfo;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestOffersInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0012\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0012\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'¨\u0006("}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "", "<init>", "()V", "FetchOfferGroups", "PullToRefreshOfferGroups", "OnOfferGroupsReceived", "StartCurrentRequests", "StartOfferDetails", "StartExclusiveOffersScreen", "StartInstantOfferView", "OnRealTimeAvailabilityUpdate", "OnOfferDetailsResult", "OnFilterDetailsResult", "OnFAQSelected", "ShowHideHiddenOffers", "ShowAndHideRequestedOffers", "StartFilterDetails", "ClearServiceAreaFilters", "ClearTimeFilters", "ClearDurationRangeFilters", "SaveChanceIndicatorBannerExperience", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ClearDurationRangeFilters;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ClearServiceAreaFilters;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ClearTimeFilters;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$FetchOfferGroups;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnFAQSelected;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnFilterDetailsResult;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnOfferDetailsResult;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnOfferGroupsReceived;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnRealTimeAvailabilityUpdate;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$PullToRefreshOfferGroups;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$SaveChanceIndicatorBannerExperience;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ShowAndHideRequestedOffers;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ShowHideHiddenOffers;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartCurrentRequests;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartExclusiveOffersScreen;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartFilterDetails;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartInstantOfferView;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartOfferDetails;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OfferGroupsEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ClearDurationRangeFilters;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearDurationRangeFilters extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final ClearDurationRangeFilters INSTANCE = new ClearDurationRangeFilters();

        private ClearDurationRangeFilters() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ClearServiceAreaFilters;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearServiceAreaFilters extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final ClearServiceAreaFilters INSTANCE = new ClearServiceAreaFilters();

        private ClearServiceAreaFilters() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ClearTimeFilters;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearTimeFilters extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final ClearTimeFilters INSTANCE = new ClearTimeFilters();

        private ClearTimeFilters() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$FetchOfferGroups;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FetchOfferGroups extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final FetchOfferGroups INSTANCE = new FetchOfferGroups();

        private FetchOfferGroups() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnFAQSelected;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnFAQSelected extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final OnFAQSelected INSTANCE = new OnFAQSelected();

        private OnFAQSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnFilterDetailsResult;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "refreshNeeded", "", "<init>", "(Z)V", "getRefreshNeeded", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnFilterDetailsResult extends OfferGroupsEvent {
        public static final int $stable = 0;
        private final boolean refreshNeeded;

        public OnFilterDetailsResult(boolean z2) {
            super(null);
            this.refreshNeeded = z2;
        }

        public static /* synthetic */ OnFilterDetailsResult copy$default(OnFilterDetailsResult onFilterDetailsResult, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = onFilterDetailsResult.refreshNeeded;
            }
            return onFilterDetailsResult.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRefreshNeeded() {
            return this.refreshNeeded;
        }

        public final OnFilterDetailsResult copy(boolean refreshNeeded) {
            return new OnFilterDetailsResult(refreshNeeded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFilterDetailsResult) && this.refreshNeeded == ((OnFilterDetailsResult) other).refreshNeeded;
        }

        public final boolean getRefreshNeeded() {
            return this.refreshNeeded;
        }

        public int hashCode() {
            return Boolean.hashCode(this.refreshNeeded);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("OnFilterDetailsResult(refreshNeeded=", CrashDetailKeys.CLOSED_PARENTHESIS, this.refreshNeeded);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnOfferDetailsResult;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "refreshNeeded", "", "action", "Lcom/amazon/flex/scheduling/offers/offerlist/external/OfferDetailsAction;", "offerFailure", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "<init>", "(ZLcom/amazon/flex/scheduling/offers/offerlist/external/OfferDetailsAction;Lcom/amazon/flex/scheduling/shared/models/DataFailure;)V", "getRefreshNeeded", "()Z", "getAction", "()Lcom/amazon/flex/scheduling/offers/offerlist/external/OfferDetailsAction;", "getOfferFailure", "()Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnOfferDetailsResult extends OfferGroupsEvent {
        public static final int $stable = 0;
        private final OfferDetailsAction action;
        private final DataFailure offerFailure;
        private final boolean refreshNeeded;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnOfferDetailsResult(boolean z2, OfferDetailsAction action, DataFailure dataFailure) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.refreshNeeded = z2;
            this.action = action;
            this.offerFailure = dataFailure;
        }

        public /* synthetic */ OnOfferDetailsResult(boolean z2, OfferDetailsAction offerDetailsAction, DataFailure dataFailure, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, offerDetailsAction, (i2 & 4) != 0 ? null : dataFailure);
        }

        public static /* synthetic */ OnOfferDetailsResult copy$default(OnOfferDetailsResult onOfferDetailsResult, boolean z2, OfferDetailsAction offerDetailsAction, DataFailure dataFailure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = onOfferDetailsResult.refreshNeeded;
            }
            if ((i2 & 2) != 0) {
                offerDetailsAction = onOfferDetailsResult.action;
            }
            if ((i2 & 4) != 0) {
                dataFailure = onOfferDetailsResult.offerFailure;
            }
            return onOfferDetailsResult.copy(z2, offerDetailsAction, dataFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRefreshNeeded() {
            return this.refreshNeeded;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OfferDetailsAction getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final DataFailure getOfferFailure() {
            return this.offerFailure;
        }

        public final OnOfferDetailsResult copy(boolean refreshNeeded, OfferDetailsAction action, DataFailure offerFailure) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new OnOfferDetailsResult(refreshNeeded, action, offerFailure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnOfferDetailsResult)) {
                return false;
            }
            OnOfferDetailsResult onOfferDetailsResult = (OnOfferDetailsResult) other;
            return this.refreshNeeded == onOfferDetailsResult.refreshNeeded && this.action == onOfferDetailsResult.action && Intrinsics.areEqual(this.offerFailure, onOfferDetailsResult.offerFailure);
        }

        public final OfferDetailsAction getAction() {
            return this.action;
        }

        public final DataFailure getOfferFailure() {
            return this.offerFailure;
        }

        public final boolean getRefreshNeeded() {
            return this.refreshNeeded;
        }

        public int hashCode() {
            int iHashCode = (this.action.hashCode() + (Boolean.hashCode(this.refreshNeeded) * 31)) * 31;
            DataFailure dataFailure = this.offerFailure;
            return iHashCode + (dataFailure == null ? 0 : dataFailure.hashCode());
        }

        public String toString() {
            return "OnOfferDetailsResult(refreshNeeded=" + this.refreshNeeded + ", action=" + this.action + ", offerFailure=" + this.offerFailure + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J\u001b\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0003HÆ\u0003J\\\u0010\u001b\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006%"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnOfferGroupsReceived;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "result", "Lcom/amazon/flex/scheduling/shared/models/Either;", "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "", "Lcom/amazon/flex/scheduling/offers/requestoffers/data/OfferGroupModel;", "nextScheduledGroup", "", "availableNowInfo", "Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;", "exclusiveOffersResult", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "<init>", "(Lcom/amazon/flex/scheduling/shared/models/Either;Ljava/lang/Long;Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;Lcom/amazon/flex/scheduling/shared/models/Either;)V", "getResult", "()Lcom/amazon/flex/scheduling/shared/models/Either;", "getNextScheduledGroup", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAvailableNowInfo", "()Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;", "getExclusiveOffersResult", "component1", "component2", "component3", "component4", "copy", "(Lcom/amazon/flex/scheduling/shared/models/Either;Ljava/lang/Long;Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;Lcom/amazon/flex/scheduling/shared/models/Either;)Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnOfferGroupsReceived;", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnOfferGroupsReceived extends OfferGroupsEvent {
        public static final int $stable = 0;
        private final AvailableNowInfo availableNowInfo;
        private final Either<DataFailure, List<Offer>> exclusiveOffersResult;
        private final Long nextScheduledGroup;
        private final Either<DataFailure, List<OfferGroupModel>> result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OnOfferGroupsReceived(Either<? extends DataFailure, ? extends List<OfferGroupModel>> result, Long l2, AvailableNowInfo availableNowInfo, Either<? extends DataFailure, ? extends List<Offer>> exclusiveOffersResult) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(availableNowInfo, "availableNowInfo");
            Intrinsics.checkNotNullParameter(exclusiveOffersResult, "exclusiveOffersResult");
            this.result = result;
            this.nextScheduledGroup = l2;
            this.availableNowInfo = availableNowInfo;
            this.exclusiveOffersResult = exclusiveOffersResult;
        }

        public /* synthetic */ OnOfferGroupsReceived(Either either, Long l2, AvailableNowInfo availableNowInfo, Either either2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(either, (i2 & 2) != 0 ? null : l2, (i2 & 4) != 0 ? new AvailableNowInfo(null, null, 3, null) : availableNowInfo, (i2 & 8) != 0 ? new Either.Right(CollectionsKt__CollectionsKt.emptyList()) : either2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OnOfferGroupsReceived copy$default(OnOfferGroupsReceived onOfferGroupsReceived, Either either, Long l2, AvailableNowInfo availableNowInfo, Either either2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                either = onOfferGroupsReceived.result;
            }
            if ((i2 & 2) != 0) {
                l2 = onOfferGroupsReceived.nextScheduledGroup;
            }
            if ((i2 & 4) != 0) {
                availableNowInfo = onOfferGroupsReceived.availableNowInfo;
            }
            if ((i2 & 8) != 0) {
                either2 = onOfferGroupsReceived.exclusiveOffersResult;
            }
            return onOfferGroupsReceived.copy(either, l2, availableNowInfo, either2);
        }

        public final Either<DataFailure, List<OfferGroupModel>> component1() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getNextScheduledGroup() {
            return this.nextScheduledGroup;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final AvailableNowInfo getAvailableNowInfo() {
            return this.availableNowInfo;
        }

        public final Either<DataFailure, List<Offer>> component4() {
            return this.exclusiveOffersResult;
        }

        public final OnOfferGroupsReceived copy(Either<? extends DataFailure, ? extends List<OfferGroupModel>> result, Long nextScheduledGroup, AvailableNowInfo availableNowInfo, Either<? extends DataFailure, ? extends List<Offer>> exclusiveOffersResult) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(availableNowInfo, "availableNowInfo");
            Intrinsics.checkNotNullParameter(exclusiveOffersResult, "exclusiveOffersResult");
            return new OnOfferGroupsReceived(result, nextScheduledGroup, availableNowInfo, exclusiveOffersResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnOfferGroupsReceived)) {
                return false;
            }
            OnOfferGroupsReceived onOfferGroupsReceived = (OnOfferGroupsReceived) other;
            return Intrinsics.areEqual(this.result, onOfferGroupsReceived.result) && Intrinsics.areEqual(this.nextScheduledGroup, onOfferGroupsReceived.nextScheduledGroup) && Intrinsics.areEqual(this.availableNowInfo, onOfferGroupsReceived.availableNowInfo) && Intrinsics.areEqual(this.exclusiveOffersResult, onOfferGroupsReceived.exclusiveOffersResult);
        }

        public final AvailableNowInfo getAvailableNowInfo() {
            return this.availableNowInfo;
        }

        public final Either<DataFailure, List<Offer>> getExclusiveOffersResult() {
            return this.exclusiveOffersResult;
        }

        public final Long getNextScheduledGroup() {
            return this.nextScheduledGroup;
        }

        public final Either<DataFailure, List<OfferGroupModel>> getResult() {
            return this.result;
        }

        public int hashCode() {
            int iHashCode = this.result.hashCode() * 31;
            Long l2 = this.nextScheduledGroup;
            return this.exclusiveOffersResult.hashCode() + ((this.availableNowInfo.hashCode() + ((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31)) * 31);
        }

        public String toString() {
            return "OnOfferGroupsReceived(result=" + this.result + ", nextScheduledGroup=" + this.nextScheduledGroup + ", availableNowInfo=" + this.availableNowInfo + ", exclusiveOffersResult=" + this.exclusiveOffersResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$OnRealTimeAvailabilityUpdate;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "newInfo", "Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;", "<init>", "(Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;)V", "getNewInfo", "()Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnRealTimeAvailabilityUpdate extends OfferGroupsEvent {
        public static final int $stable = 0;
        private final AvailableNowInfo newInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnRealTimeAvailabilityUpdate(AvailableNowInfo newInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(newInfo, "newInfo");
            this.newInfo = newInfo;
        }

        public static /* synthetic */ OnRealTimeAvailabilityUpdate copy$default(OnRealTimeAvailabilityUpdate onRealTimeAvailabilityUpdate, AvailableNowInfo availableNowInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                availableNowInfo = onRealTimeAvailabilityUpdate.newInfo;
            }
            return onRealTimeAvailabilityUpdate.copy(availableNowInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AvailableNowInfo getNewInfo() {
            return this.newInfo;
        }

        public final OnRealTimeAvailabilityUpdate copy(AvailableNowInfo newInfo) {
            Intrinsics.checkNotNullParameter(newInfo, "newInfo");
            return new OnRealTimeAvailabilityUpdate(newInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnRealTimeAvailabilityUpdate) && Intrinsics.areEqual(this.newInfo, ((OnRealTimeAvailabilityUpdate) other).newInfo);
        }

        public final AvailableNowInfo getNewInfo() {
            return this.newInfo;
        }

        public int hashCode() {
            return this.newInfo.hashCode();
        }

        public String toString() {
            return "OnRealTimeAvailabilityUpdate(newInfo=" + this.newInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$PullToRefreshOfferGroups;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PullToRefreshOfferGroups extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final PullToRefreshOfferGroups INSTANCE = new PullToRefreshOfferGroups();

        private PullToRefreshOfferGroups() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$SaveChanceIndicatorBannerExperience;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SaveChanceIndicatorBannerExperience extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final SaveChanceIndicatorBannerExperience INSTANCE = new SaveChanceIndicatorBannerExperience();

        private SaveChanceIndicatorBannerExperience() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ShowAndHideRequestedOffers;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "showOrHideRequestedOffersList", "", "<init>", "(Z)V", "getShowOrHideRequestedOffersList", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowAndHideRequestedOffers extends OfferGroupsEvent {
        public static final int $stable = 0;
        private final boolean showOrHideRequestedOffersList;

        public ShowAndHideRequestedOffers(boolean z2) {
            super(null);
            this.showOrHideRequestedOffersList = z2;
        }

        public static /* synthetic */ ShowAndHideRequestedOffers copy$default(ShowAndHideRequestedOffers showAndHideRequestedOffers, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = showAndHideRequestedOffers.showOrHideRequestedOffersList;
            }
            return showAndHideRequestedOffers.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowOrHideRequestedOffersList() {
            return this.showOrHideRequestedOffersList;
        }

        public final ShowAndHideRequestedOffers copy(boolean showOrHideRequestedOffersList) {
            return new ShowAndHideRequestedOffers(showOrHideRequestedOffersList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowAndHideRequestedOffers) && this.showOrHideRequestedOffersList == ((ShowAndHideRequestedOffers) other).showOrHideRequestedOffersList;
        }

        public final boolean getShowOrHideRequestedOffersList() {
            return this.showOrHideRequestedOffersList;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showOrHideRequestedOffersList);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ShowAndHideRequestedOffers(showOrHideRequestedOffersList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.showOrHideRequestedOffersList);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$ShowHideHiddenOffers;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "showHideOffersList", "", "<init>", "(Z)V", "getShowHideOffersList", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowHideHiddenOffers extends OfferGroupsEvent {
        public static final int $stable = 0;
        private final boolean showHideOffersList;

        public ShowHideHiddenOffers(boolean z2) {
            super(null);
            this.showHideOffersList = z2;
        }

        public static /* synthetic */ ShowHideHiddenOffers copy$default(ShowHideHiddenOffers showHideHiddenOffers, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = showHideHiddenOffers.showHideOffersList;
            }
            return showHideHiddenOffers.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowHideOffersList() {
            return this.showHideOffersList;
        }

        public final ShowHideHiddenOffers copy(boolean showHideOffersList) {
            return new ShowHideHiddenOffers(showHideOffersList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowHideHiddenOffers) && this.showHideOffersList == ((ShowHideHiddenOffers) other).showHideOffersList;
        }

        public final boolean getShowHideOffersList() {
            return this.showHideOffersList;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showHideOffersList);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ShowHideHiddenOffers(showHideOffersList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.showHideOffersList);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartCurrentRequests;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartCurrentRequests extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final StartCurrentRequests INSTANCE = new StartCurrentRequests();

        private StartCurrentRequests() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartExclusiveOffersScreen;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "offers", "", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "<init>", "(Ljava/util/List;)V", "getOffers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartExclusiveOffersScreen extends OfferGroupsEvent {
        public static final int $stable = 8;
        private final List<Offer> offers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartExclusiveOffersScreen(List<Offer> offers) {
            super(null);
            Intrinsics.checkNotNullParameter(offers, "offers");
            this.offers = offers;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StartExclusiveOffersScreen copy$default(StartExclusiveOffersScreen startExclusiveOffersScreen, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = startExclusiveOffersScreen.offers;
            }
            return startExclusiveOffersScreen.copy(list);
        }

        public final List<Offer> component1() {
            return this.offers;
        }

        public final StartExclusiveOffersScreen copy(List<Offer> offers) {
            Intrinsics.checkNotNullParameter(offers, "offers");
            return new StartExclusiveOffersScreen(offers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartExclusiveOffersScreen) && Intrinsics.areEqual(this.offers, ((StartExclusiveOffersScreen) other).offers);
        }

        public final List<Offer> getOffers() {
            return this.offers;
        }

        public int hashCode() {
            return this.offers.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("StartExclusiveOffersScreen(offers=", CrashDetailKeys.CLOSED_PARENTHESIS, this.offers);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartFilterDetails;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "focusDeliveryRequests", "", "<init>", "(Z)V", "getFocusDeliveryRequests", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartFilterDetails extends OfferGroupsEvent {
        public static final int $stable = 0;
        private final boolean focusDeliveryRequests;

        public StartFilterDetails(boolean z2) {
            super(null);
            this.focusDeliveryRequests = z2;
        }

        public static /* synthetic */ StartFilterDetails copy$default(StartFilterDetails startFilterDetails, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = startFilterDetails.focusDeliveryRequests;
            }
            return startFilterDetails.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getFocusDeliveryRequests() {
            return this.focusDeliveryRequests;
        }

        public final StartFilterDetails copy(boolean focusDeliveryRequests) {
            return new StartFilterDetails(focusDeliveryRequests);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartFilterDetails) && this.focusDeliveryRequests == ((StartFilterDetails) other).focusDeliveryRequests;
        }

        public final boolean getFocusDeliveryRequests() {
            return this.focusDeliveryRequests;
        }

        public int hashCode() {
            return Boolean.hashCode(this.focusDeliveryRequests);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("StartFilterDetails(focusDeliveryRequests=", CrashDetailKeys.CLOSED_PARENTHESIS, this.focusDeliveryRequests);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartInstantOfferView;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartInstantOfferView extends OfferGroupsEvent {
        public static final int $stable = 0;
        public static final StartInstantOfferView INSTANCE = new StartInstantOfferView();

        private StartInstantOfferView() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestOffersInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent$StartOfferDetails;", "Lcom/amazon/flex/scheduling/offers/requestoffers/OfferGroupsEvent;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;)V", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartOfferDetails extends OfferGroupsEvent {
        public static final int $stable = 8;
        private final Offer offer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartOfferDetails(Offer offer) {
            super(null);
            Intrinsics.checkNotNullParameter(offer, "offer");
            this.offer = offer;
        }

        public static /* synthetic */ StartOfferDetails copy$default(StartOfferDetails startOfferDetails, Offer offer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                offer = startOfferDetails.offer;
            }
            return startOfferDetails.copy(offer);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Offer getOffer() {
            return this.offer;
        }

        public final StartOfferDetails copy(Offer offer) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            return new StartOfferDetails(offer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartOfferDetails) && Intrinsics.areEqual(this.offer, ((StartOfferDetails) other).offer);
        }

        public final Offer getOffer() {
            return this.offer;
        }

        public int hashCode() {
            return this.offer.hashCode();
        }

        public String toString() {
            return "StartOfferDetails(offer=" + this.offer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private OfferGroupsEvent() {
    }

    public /* synthetic */ OfferGroupsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
