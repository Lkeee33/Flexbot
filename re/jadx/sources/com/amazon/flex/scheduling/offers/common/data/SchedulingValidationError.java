package com.amazon.flex.scheduling.offers.common.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.options.servicearea.metrics.ServiceAreaSelectionMetrics;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingValidationError.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "InvalidOffer", "InvalidAssignment", "MissingPrice", "InvalidRouteDetails", "InvalidReplacementOffer", "InvalidWorkOffer", "InvalidAvailableNowOfferDetails", ServiceAreaSelectionMetrics.ServiceAreaKeyMetrics.invalidServiceArea, "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidAssignment;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidAvailableNowOfferDetails;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidOffer;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidReplacementOffer;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidRouteDetails;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidServiceArea;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidWorkOffer;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$MissingPrice;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SchedulingValidationError {
    public static final int $stable = 0;
    private final String label;

    /* JADX INFO: compiled from: SchedulingValidationError.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidAssignment;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidAssignment extends SchedulingValidationError {
        public static final int $stable = 0;
        public static final InvalidAssignment INSTANCE = new InvalidAssignment();

        private InvalidAssignment() {
            super("InvalidAssignment", null);
        }
    }

    /* JADX INFO: compiled from: SchedulingValidationError.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidAvailableNowOfferDetails;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidAvailableNowOfferDetails extends SchedulingValidationError {
        public static final int $stable = 0;
        public static final InvalidAvailableNowOfferDetails INSTANCE = new InvalidAvailableNowOfferDetails();

        private InvalidAvailableNowOfferDetails() {
            super("InvalidAvailableNowOfferDetails", null);
        }
    }

    /* JADX INFO: compiled from: SchedulingValidationError.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidOffer;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidOffer extends SchedulingValidationError {
        public static final int $stable = 0;
        public static final InvalidOffer INSTANCE = new InvalidOffer();

        private InvalidOffer() {
            super("InvalidOffer", null);
        }
    }

    /* JADX INFO: compiled from: SchedulingValidationError.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidReplacementOffer;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidReplacementOffer extends SchedulingValidationError {
        public static final int $stable = 0;
        public static final InvalidReplacementOffer INSTANCE = new InvalidReplacementOffer();

        private InvalidReplacementOffer() {
            super("InvalidReplacementOffer", null);
        }
    }

    /* JADX INFO: compiled from: SchedulingValidationError.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidRouteDetails;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidRouteDetails extends SchedulingValidationError {
        public static final int $stable = 0;
        public static final InvalidRouteDetails INSTANCE = new InvalidRouteDetails();

        private InvalidRouteDetails() {
            super("InvalidRouteDetails", null);
        }
    }

    /* JADX INFO: compiled from: SchedulingValidationError.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidServiceArea;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", ShipperContainerMessagePayload.SERVICE_AREA_ID, "", "<init>", "(Ljava/lang/String;)V", "getServiceAreaId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InvalidServiceArea extends SchedulingValidationError {
        public static final int $stable = 0;
        private final String serviceAreaId;

        public InvalidServiceArea(String str) {
            super(ServiceAreaSelectionMetrics.ServiceAreaKeyMetrics.invalidServiceArea, null);
            this.serviceAreaId = str;
        }

        public static /* synthetic */ InvalidServiceArea copy$default(InvalidServiceArea invalidServiceArea, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = invalidServiceArea.serviceAreaId;
            }
            return invalidServiceArea.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getServiceAreaId() {
            return this.serviceAreaId;
        }

        public final InvalidServiceArea copy(String serviceAreaId) {
            return new InvalidServiceArea(serviceAreaId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InvalidServiceArea) && Intrinsics.areEqual(this.serviceAreaId, ((InvalidServiceArea) other).serviceAreaId);
        }

        public final String getServiceAreaId() {
            return this.serviceAreaId;
        }

        public int hashCode() {
            String str = this.serviceAreaId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("InvalidServiceArea(serviceAreaId=", this.serviceAreaId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SchedulingValidationError.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$InvalidWorkOffer;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InvalidWorkOffer extends SchedulingValidationError {
        public static final int $stable = 0;
        public static final InvalidWorkOffer INSTANCE = new InvalidWorkOffer();

        private InvalidWorkOffer() {
            super("InvalidWorkOffer", null);
        }
    }

    /* JADX INFO: compiled from: SchedulingValidationError.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError$MissingPrice;", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MissingPrice extends SchedulingValidationError {
        public static final int $stable = 0;
        public static final MissingPrice INSTANCE = new MissingPrice();

        private MissingPrice() {
            super("MissingPrice", null);
        }
    }

    private SchedulingValidationError(String str) {
        this.label = str;
    }

    public /* synthetic */ SchedulingValidationError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getLabel() {
        return this.label;
    }
}
