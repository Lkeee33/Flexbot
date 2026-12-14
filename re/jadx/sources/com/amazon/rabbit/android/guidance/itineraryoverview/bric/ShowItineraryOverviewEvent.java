package com.amazon.rabbit.android.guidance.itineraryoverview.bric;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent;", "", "<init>", "()V", "StartDeliveryButtonClicked", "ImageLoad", "ItineraryOverviewGuidanceShown", "LocationInfoButtonClicked", "TransparencyGuidanceShown", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$ImageLoad;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$ItineraryOverviewGuidanceShown;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$LocationInfoButtonClicked;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$StartDeliveryButtonClicked;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$TransparencyGuidanceShown;", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ShowItineraryOverviewEvent {

    /* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$ImageLoad;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent;", "resourceIdOrUrl", "", "isSuccess", "", "<init>", "(Ljava/lang/String;Z)V", "getResourceIdOrUrl", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ImageLoad extends ShowItineraryOverviewEvent {
        private final boolean isSuccess;
        private final String resourceIdOrUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageLoad(String resourceIdOrUrl, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(resourceIdOrUrl, "resourceIdOrUrl");
            this.resourceIdOrUrl = resourceIdOrUrl;
            this.isSuccess = z2;
        }

        public static /* synthetic */ ImageLoad copy$default(ImageLoad imageLoad, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = imageLoad.resourceIdOrUrl;
            }
            if ((i2 & 2) != 0) {
                z2 = imageLoad.isSuccess;
            }
            return imageLoad.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResourceIdOrUrl() {
            return this.resourceIdOrUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsSuccess() {
            return this.isSuccess;
        }

        public final ImageLoad copy(String resourceIdOrUrl, boolean isSuccess) {
            Intrinsics.checkNotNullParameter(resourceIdOrUrl, "resourceIdOrUrl");
            return new ImageLoad(resourceIdOrUrl, isSuccess);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageLoad)) {
                return false;
            }
            ImageLoad imageLoad = (ImageLoad) other;
            return Intrinsics.areEqual(this.resourceIdOrUrl, imageLoad.resourceIdOrUrl) && this.isSuccess == imageLoad.isSuccess;
        }

        public final String getResourceIdOrUrl() {
            return this.resourceIdOrUrl;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSuccess) + (this.resourceIdOrUrl.hashCode() * 31);
        }

        public final boolean isSuccess() {
            return this.isSuccess;
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("ImageLoad(resourceIdOrUrl=", this.resourceIdOrUrl, ", isSuccess=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isSuccess);
        }
    }

    /* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$ItineraryOverviewGuidanceShown;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent;", "<init>", "()V", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ItineraryOverviewGuidanceShown extends ShowItineraryOverviewEvent {
        public static final ItineraryOverviewGuidanceShown INSTANCE = new ItineraryOverviewGuidanceShown();

        private ItineraryOverviewGuidanceShown() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$LocationInfoButtonClicked;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent;", "<init>", "()V", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LocationInfoButtonClicked extends ShowItineraryOverviewEvent {
        public static final LocationInfoButtonClicked INSTANCE = new LocationInfoButtonClicked();

        private LocationInfoButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$StartDeliveryButtonClicked;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent;", "durationMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;)V", "getDurationMetric", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartDeliveryButtonClicked extends ShowItineraryOverviewEvent {
        private final RabbitMetric durationMetric;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartDeliveryButtonClicked(RabbitMetric durationMetric) {
            super(null);
            Intrinsics.checkNotNullParameter(durationMetric, "durationMetric");
            this.durationMetric = durationMetric;
        }

        public static /* synthetic */ StartDeliveryButtonClicked copy$default(StartDeliveryButtonClicked startDeliveryButtonClicked, RabbitMetric rabbitMetric, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                rabbitMetric = startDeliveryButtonClicked.durationMetric;
            }
            return startDeliveryButtonClicked.copy(rabbitMetric);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RabbitMetric getDurationMetric() {
            return this.durationMetric;
        }

        public final StartDeliveryButtonClicked copy(RabbitMetric durationMetric) {
            Intrinsics.checkNotNullParameter(durationMetric, "durationMetric");
            return new StartDeliveryButtonClicked(durationMetric);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartDeliveryButtonClicked) && Intrinsics.areEqual(this.durationMetric, ((StartDeliveryButtonClicked) other).durationMetric);
        }

        public final RabbitMetric getDurationMetric() {
            return this.durationMetric;
        }

        public int hashCode() {
            return this.durationMetric.hashCode();
        }

        public String toString() {
            return "StartDeliveryButtonClicked(durationMetric=" + this.durationMetric + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent$TransparencyGuidanceShown;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewEvent;", "<init>", "()V", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TransparencyGuidanceShown extends ShowItineraryOverviewEvent {
        public static final TransparencyGuidanceShown INSTANCE = new TransparencyGuidanceShown();

        private TransparencyGuidanceShown() {
            super(null);
        }
    }

    private ShowItineraryOverviewEvent() {
    }

    public /* synthetic */ ShowItineraryOverviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
