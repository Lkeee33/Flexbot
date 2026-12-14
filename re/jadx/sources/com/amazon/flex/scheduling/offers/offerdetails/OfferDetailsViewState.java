package com.amazon.flex.scheduling.offers.offerdetails;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.model.SchedulingExtension;
import com.amazon.flex.scheduling.data.offer.model.WorkOffer;
import com.amazon.flex.scheduling.map.models.SchedulingMapContract;
import com.amazon.flex.scheduling.map.models.SchedulingMapCoverage;
import com.amazon.flex.scheduling.offers.common.model.ServiceTypeBundle;
import com.amazon.flex.scheduling.validation.models.ChallengeType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferDetailsInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "", "<init>", "()V", "DisplayOfferDetails", "DisplayWorkOfferDetails", "DisplayRejectConfirmationDialog", "DismissRejectConfirmationDialog", "DisplayTakeOverProgressDialog", "DisplayChallengeDialog", "DismissValidationDialog", "DisplayServiceTypeMoreInfoDialog", "DismissServiceTypeMoreInfoDialog", "DisplayMapErrorAlert", "RenderMapPolygon", "InitialViewState", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DismissRejectConfirmationDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DismissServiceTypeMoreInfoDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DismissValidationDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayChallengeDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayMapErrorAlert;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayOfferDetails;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayRejectConfirmationDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayServiceTypeMoreInfoDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayTakeOverProgressDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayWorkOfferDetails;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$InitialViewState;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$RenderMapPolygon;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OfferDetailsViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DismissRejectConfirmationDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissRejectConfirmationDialog extends OfferDetailsViewState {
        public static final int $stable = 0;
        public static final DismissRejectConfirmationDialog INSTANCE = new DismissRejectConfirmationDialog();

        private DismissRejectConfirmationDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DismissServiceTypeMoreInfoDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissServiceTypeMoreInfoDialog extends OfferDetailsViewState {
        public static final int $stable = 0;
        public static final DismissServiceTypeMoreInfoDialog INSTANCE = new DismissServiceTypeMoreInfoDialog();

        private DismissServiceTypeMoreInfoDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DismissValidationDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissValidationDialog extends OfferDetailsViewState {
        public static final int $stable = 0;
        public static final DismissValidationDialog INSTANCE = new DismissValidationDialog();

        private DismissValidationDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayChallengeDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "challengeType", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType;", "<init>", "(Lcom/amazon/flex/scheduling/validation/models/ChallengeType;)V", "getChallengeType", "()Lcom/amazon/flex/scheduling/validation/models/ChallengeType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayChallengeDialog extends OfferDetailsViewState {
        public static final int $stable = 8;
        private final ChallengeType challengeType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayChallengeDialog(ChallengeType challengeType) {
            super(null);
            Intrinsics.checkNotNullParameter(challengeType, "challengeType");
            this.challengeType = challengeType;
        }

        public static /* synthetic */ DisplayChallengeDialog copy$default(DisplayChallengeDialog displayChallengeDialog, ChallengeType challengeType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                challengeType = displayChallengeDialog.challengeType;
            }
            return displayChallengeDialog.copy(challengeType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChallengeType getChallengeType() {
            return this.challengeType;
        }

        public final DisplayChallengeDialog copy(ChallengeType challengeType) {
            Intrinsics.checkNotNullParameter(challengeType, "challengeType");
            return new DisplayChallengeDialog(challengeType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayChallengeDialog) && Intrinsics.areEqual(this.challengeType, ((DisplayChallengeDialog) other).challengeType);
        }

        public final ChallengeType getChallengeType() {
            return this.challengeType;
        }

        public int hashCode() {
            return this.challengeType.hashCode();
        }

        public String toString() {
            return "DisplayChallengeDialog(challengeType=" + this.challengeType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayMapErrorAlert;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayMapErrorAlert extends OfferDetailsViewState {
        public static final int $stable = 0;
        public static final DisplayMapErrorAlert INSTANCE = new DisplayMapErrorAlert();

        private DisplayMapErrorAlert() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayOfferDetails;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "offerDetailsViewModel", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewModel;", "serviceTypeBundle", "Lcom/amazon/flex/scheduling/offers/common/model/ServiceTypeBundle;", "mapContract", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapContract;", "<init>", "(Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewModel;Lcom/amazon/flex/scheduling/offers/common/model/ServiceTypeBundle;Lcom/amazon/flex/scheduling/map/models/SchedulingMapContract;)V", "getOfferDetailsViewModel", "()Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewModel;", "getServiceTypeBundle", "()Lcom/amazon/flex/scheduling/offers/common/model/ServiceTypeBundle;", "getMapContract", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapContract;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayOfferDetails extends OfferDetailsViewState {
        public static final int $stable = 8;
        private final SchedulingMapContract mapContract;
        private final OfferDetailsViewModel offerDetailsViewModel;
        private final ServiceTypeBundle serviceTypeBundle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayOfferDetails(OfferDetailsViewModel offerDetailsViewModel, ServiceTypeBundle serviceTypeBundle, SchedulingMapContract schedulingMapContract) {
            super(null);
            Intrinsics.checkNotNullParameter(offerDetailsViewModel, "offerDetailsViewModel");
            Intrinsics.checkNotNullParameter(serviceTypeBundle, "serviceTypeBundle");
            this.offerDetailsViewModel = offerDetailsViewModel;
            this.serviceTypeBundle = serviceTypeBundle;
            this.mapContract = schedulingMapContract;
        }

        public static /* synthetic */ DisplayOfferDetails copy$default(DisplayOfferDetails displayOfferDetails, OfferDetailsViewModel offerDetailsViewModel, ServiceTypeBundle serviceTypeBundle, SchedulingMapContract schedulingMapContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                offerDetailsViewModel = displayOfferDetails.offerDetailsViewModel;
            }
            if ((i2 & 2) != 0) {
                serviceTypeBundle = displayOfferDetails.serviceTypeBundle;
            }
            if ((i2 & 4) != 0) {
                schedulingMapContract = displayOfferDetails.mapContract;
            }
            return displayOfferDetails.copy(offerDetailsViewModel, serviceTypeBundle, schedulingMapContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OfferDetailsViewModel getOfferDetailsViewModel() {
            return this.offerDetailsViewModel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ServiceTypeBundle getServiceTypeBundle() {
            return this.serviceTypeBundle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final SchedulingMapContract getMapContract() {
            return this.mapContract;
        }

        public final DisplayOfferDetails copy(OfferDetailsViewModel offerDetailsViewModel, ServiceTypeBundle serviceTypeBundle, SchedulingMapContract mapContract) {
            Intrinsics.checkNotNullParameter(offerDetailsViewModel, "offerDetailsViewModel");
            Intrinsics.checkNotNullParameter(serviceTypeBundle, "serviceTypeBundle");
            return new DisplayOfferDetails(offerDetailsViewModel, serviceTypeBundle, mapContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayOfferDetails)) {
                return false;
            }
            DisplayOfferDetails displayOfferDetails = (DisplayOfferDetails) other;
            return Intrinsics.areEqual(this.offerDetailsViewModel, displayOfferDetails.offerDetailsViewModel) && Intrinsics.areEqual(this.serviceTypeBundle, displayOfferDetails.serviceTypeBundle) && Intrinsics.areEqual(this.mapContract, displayOfferDetails.mapContract);
        }

        public final SchedulingMapContract getMapContract() {
            return this.mapContract;
        }

        public final OfferDetailsViewModel getOfferDetailsViewModel() {
            return this.offerDetailsViewModel;
        }

        public final ServiceTypeBundle getServiceTypeBundle() {
            return this.serviceTypeBundle;
        }

        public int hashCode() {
            int iHashCode = (this.serviceTypeBundle.hashCode() + (this.offerDetailsViewModel.hashCode() * 31)) * 31;
            SchedulingMapContract schedulingMapContract = this.mapContract;
            return iHashCode + (schedulingMapContract == null ? 0 : schedulingMapContract.hashCode());
        }

        public String toString() {
            return "DisplayOfferDetails(offerDetailsViewModel=" + this.offerDetailsViewModel + ", serviceTypeBundle=" + this.serviceTypeBundle + ", mapContract=" + this.mapContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayRejectConfirmationDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayRejectConfirmationDialog extends OfferDetailsViewState {
        public static final int $stable = 0;
        public static final DisplayRejectConfirmationDialog INSTANCE = new DisplayRejectConfirmationDialog();

        private DisplayRejectConfirmationDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayServiceTypeMoreInfoDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "titleTextRes", "", "infoTextRes", "faqUrl", "", "<init>", "(IILjava/lang/String;)V", "getTitleTextRes", "()I", "getInfoTextRes", "getFaqUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayServiceTypeMoreInfoDialog extends OfferDetailsViewState {
        public static final int $stable = 0;
        private final String faqUrl;
        private final int infoTextRes;
        private final int titleTextRes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayServiceTypeMoreInfoDialog(int i2, int i3, String faqUrl) {
            super(null);
            Intrinsics.checkNotNullParameter(faqUrl, "faqUrl");
            this.titleTextRes = i2;
            this.infoTextRes = i3;
            this.faqUrl = faqUrl;
        }

        public static /* synthetic */ DisplayServiceTypeMoreInfoDialog copy$default(DisplayServiceTypeMoreInfoDialog displayServiceTypeMoreInfoDialog, int i2, int i3, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = displayServiceTypeMoreInfoDialog.titleTextRes;
            }
            if ((i4 & 2) != 0) {
                i3 = displayServiceTypeMoreInfoDialog.infoTextRes;
            }
            if ((i4 & 4) != 0) {
                str = displayServiceTypeMoreInfoDialog.faqUrl;
            }
            return displayServiceTypeMoreInfoDialog.copy(i2, i3, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTitleTextRes() {
            return this.titleTextRes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getInfoTextRes() {
            return this.infoTextRes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFaqUrl() {
            return this.faqUrl;
        }

        public final DisplayServiceTypeMoreInfoDialog copy(int titleTextRes, int infoTextRes, String faqUrl) {
            Intrinsics.checkNotNullParameter(faqUrl, "faqUrl");
            return new DisplayServiceTypeMoreInfoDialog(titleTextRes, infoTextRes, faqUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayServiceTypeMoreInfoDialog)) {
                return false;
            }
            DisplayServiceTypeMoreInfoDialog displayServiceTypeMoreInfoDialog = (DisplayServiceTypeMoreInfoDialog) other;
            return this.titleTextRes == displayServiceTypeMoreInfoDialog.titleTextRes && this.infoTextRes == displayServiceTypeMoreInfoDialog.infoTextRes && Intrinsics.areEqual(this.faqUrl, displayServiceTypeMoreInfoDialog.faqUrl);
        }

        public final String getFaqUrl() {
            return this.faqUrl;
        }

        public final int getInfoTextRes() {
            return this.infoTextRes;
        }

        public final int getTitleTextRes() {
            return this.titleTextRes;
        }

        public int hashCode() {
            return this.faqUrl.hashCode() + F$$ExternalSyntheticOutline0.m(this.infoTextRes, Integer.hashCode(this.titleTextRes) * 31, 31);
        }

        public String toString() {
            int i2 = this.titleTextRes;
            int i3 = this.infoTextRes;
            return G$$ExternalSyntheticOutline0.m(Camera2CapturePipeline$$ExternalSyntheticOutline0.m("DisplayServiceTypeMoreInfoDialog(titleTextRes=", i2, ", infoTextRes=", i3, ", faqUrl="), this.faqUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayTakeOverProgressDialog;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayTakeOverProgressDialog extends OfferDetailsViewState {
        public static final int $stable = 0;
        public static final DisplayTakeOverProgressDialog INSTANCE = new DisplayTakeOverProgressDialog();

        private DisplayTakeOverProgressDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$DisplayWorkOfferDetails;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "extensions", "", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingExtension;", "workOffer", "Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", "<init>", "(Ljava/util/List;Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;)V", "getExtensions", "()Ljava/util/List;", "getWorkOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayWorkOfferDetails extends OfferDetailsViewState {
        public static final int $stable = 8;
        private final List<SchedulingExtension> extensions;
        private final WorkOffer workOffer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DisplayWorkOfferDetails(List<? extends SchedulingExtension> extensions, WorkOffer workOffer) {
            super(null);
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            Intrinsics.checkNotNullParameter(workOffer, "workOffer");
            this.extensions = extensions;
            this.workOffer = workOffer;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayWorkOfferDetails copy$default(DisplayWorkOfferDetails displayWorkOfferDetails, List list, WorkOffer workOffer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = displayWorkOfferDetails.extensions;
            }
            if ((i2 & 2) != 0) {
                workOffer = displayWorkOfferDetails.workOffer;
            }
            return displayWorkOfferDetails.copy(list, workOffer);
        }

        public final List<SchedulingExtension> component1() {
            return this.extensions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final WorkOffer getWorkOffer() {
            return this.workOffer;
        }

        public final DisplayWorkOfferDetails copy(List<? extends SchedulingExtension> extensions, WorkOffer workOffer) {
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            Intrinsics.checkNotNullParameter(workOffer, "workOffer");
            return new DisplayWorkOfferDetails(extensions, workOffer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayWorkOfferDetails)) {
                return false;
            }
            DisplayWorkOfferDetails displayWorkOfferDetails = (DisplayWorkOfferDetails) other;
            return Intrinsics.areEqual(this.extensions, displayWorkOfferDetails.extensions) && Intrinsics.areEqual(this.workOffer, displayWorkOfferDetails.workOffer);
        }

        public final List<SchedulingExtension> getExtensions() {
            return this.extensions;
        }

        public final WorkOffer getWorkOffer() {
            return this.workOffer;
        }

        public int hashCode() {
            return this.workOffer.hashCode() + (this.extensions.hashCode() * 31);
        }

        public String toString() {
            return "DisplayWorkOfferDetails(extensions=" + this.extensions + ", workOffer=" + this.workOffer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$InitialViewState;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitialViewState extends OfferDetailsViewState {
        public static final int $stable = 0;
        public static final InitialViewState INSTANCE = new InitialViewState();

        private InitialViewState() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InitialViewState);
        }

        public int hashCode() {
            return -1182267133;
        }

        public String toString() {
            return "InitialViewState";
        }
    }

    /* JADX INFO: compiled from: OfferDetailsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState$RenderMapPolygon;", "Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsViewState;", "mapCoverage", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;)V", "getMapCoverage", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RenderMapPolygon extends OfferDetailsViewState {
        public static final int $stable = 8;
        private final SchedulingMapCoverage mapCoverage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RenderMapPolygon(SchedulingMapCoverage mapCoverage) {
            super(null);
            Intrinsics.checkNotNullParameter(mapCoverage, "mapCoverage");
            this.mapCoverage = mapCoverage;
        }

        public static /* synthetic */ RenderMapPolygon copy$default(RenderMapPolygon renderMapPolygon, SchedulingMapCoverage schedulingMapCoverage, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                schedulingMapCoverage = renderMapPolygon.mapCoverage;
            }
            return renderMapPolygon.copy(schedulingMapCoverage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SchedulingMapCoverage getMapCoverage() {
            return this.mapCoverage;
        }

        public final RenderMapPolygon copy(SchedulingMapCoverage mapCoverage) {
            Intrinsics.checkNotNullParameter(mapCoverage, "mapCoverage");
            return new RenderMapPolygon(mapCoverage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RenderMapPolygon) && Intrinsics.areEqual(this.mapCoverage, ((RenderMapPolygon) other).mapCoverage);
        }

        public final SchedulingMapCoverage getMapCoverage() {
            return this.mapCoverage;
        }

        public int hashCode() {
            return this.mapCoverage.hashCode();
        }

        public String toString() {
            return "RenderMapPolygon(mapCoverage=" + this.mapCoverage + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private OfferDetailsViewState() {
    }

    public /* synthetic */ OfferDetailsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
