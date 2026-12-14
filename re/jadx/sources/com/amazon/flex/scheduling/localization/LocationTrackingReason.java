package com.amazon.flex.scheduling.localization;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationTrackingReason.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/localization/LocationTrackingReason;", "", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "OfferRequestInFlight", "ScheduleRequired", "Lcom/amazon/flex/scheduling/localization/LocationTrackingReason$OfferRequestInFlight;", "Lcom/amazon/flex/scheduling/localization/LocationTrackingReason$ScheduleRequired;", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LocationTrackingReason {

    /* JADX INFO: compiled from: LocationTrackingReason.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/flex/scheduling/localization/LocationTrackingReason$OfferRequestInFlight;", "Lcom/amazon/flex/scheduling/localization/LocationTrackingReason;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "key", "getKey", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferRequestInFlight extends LocationTrackingReason {
        public static final String PREFIX = "OFFER_REQUEST_IN_FLIGHT";
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferRequestInFlight(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ OfferRequestInFlight copy$default(OfferRequestInFlight offerRequestInFlight, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = offerRequestInFlight.id;
            }
            return offerRequestInFlight.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final OfferRequestInFlight copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new OfferRequestInFlight(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferRequestInFlight) && Intrinsics.areEqual(this.id, ((OfferRequestInFlight) other).id);
        }

        public final String getId() {
            return this.id;
        }

        @Override // com.amazon.flex.scheduling.localization.LocationTrackingReason
        public String getKey() {
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("OFFER_REQUEST_IN_FLIGHT_", this.id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OfferRequestInFlight(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LocationTrackingReason.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/flex/scheduling/localization/LocationTrackingReason$ScheduleRequired;", "Lcom/amazon/flex/scheduling/localization/LocationTrackingReason;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "key", "getKey", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScheduleRequired extends LocationTrackingReason {
        public static final String PREFIX = "SCHEDULE_REQUIRED";
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScheduleRequired(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ ScheduleRequired copy$default(ScheduleRequired scheduleRequired, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = scheduleRequired.id;
            }
            return scheduleRequired.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final ScheduleRequired copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new ScheduleRequired(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScheduleRequired) && Intrinsics.areEqual(this.id, ((ScheduleRequired) other).id);
        }

        public final String getId() {
            return this.id;
        }

        @Override // com.amazon.flex.scheduling.localization.LocationTrackingReason
        public String getKey() {
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("SCHEDULE_REQUIRED_", this.id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ScheduleRequired(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LocationTrackingReason() {
    }

    public /* synthetic */ LocationTrackingReason(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getKey();
}
