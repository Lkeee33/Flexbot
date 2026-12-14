package com.amazon.flex.scheduling.data.instantoffers;

import androidx.browser.customtabs.CustomTabsCallback;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geo.client.navigation.OfflineRegionConstants;
import com.amazon.rabbit.android.dvic.presentation.dvicscanvin.scanvin.taskhandler.DVICScanVINTaskHandlerContractKt;
import com.amazon.rabbit.android.itinerary.models.translator.TRModelTranslator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0007\u0019\u001a\u001b\u001c\u001d\u001e\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys;", "", "<init>", "()V", "SDK", "", "TYPE_INSTANT_OFFERS", "TYPE_GET_AVAILABILITY", "TYPE_SET_AVAILABILITY", "TYPE_MAP_OVERLAYS", "INSTANT_OFFERS_MAP_INGRESS", "INSTANT_OFFERS_MAP_PLOT_MARKERS", "INSTANT_OFFERS_MAP_ERROR_DIALOG", "INSTANT_OFFERS_MAP_INFO_DIALOG", "INSTANT_OFFERS_STATION_DETAILS", "INSTANT_OFFERS_STATION_CLOSURE", "INSTANT_OFFERS_MAP_REACH_RING", "INSTANT_OFFERS_MAP_FOLLOW_MODE", "INSTANT_OFFERS_MAP_RECENTER_BUTTON", "INSTANT_OFFERS_MAP_LOCATION_HEALTH", "INSTANT_OFFERS_MAP_LOCATION_HEALTH_FIX", "INSTANT_OFFERS_MAP_LOCATION_HEALTH_SHEET", "MAP_OVERLAY_INVALID_ACCESS_POINT", "ACCESS_POINT_CACHE_NOT_PRESENT", "AVAILABLE_NOW_ALERT", "ToggleSource", "MarkerType", "LocationHealthSheetSource", "MapInteraction", "IOStatus", "ErrorSource", "AlertDismissSource", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstantOfferMetricKeys {
    public static final int $stable = 0;
    public static final String ACCESS_POINT_CACHE_NOT_PRESENT = "Access point lookup failed";
    public static final String AVAILABLE_NOW_ALERT = "AvailableNowAlert";
    public static final InstantOfferMetricKeys INSTANCE = new InstantOfferMetricKeys();
    public static final String INSTANT_OFFERS_MAP_ERROR_DIALOG = "MapErrorDialog";
    public static final String INSTANT_OFFERS_MAP_FOLLOW_MODE = "instantOfferMapFollowMode";
    public static final String INSTANT_OFFERS_MAP_INFO_DIALOG = "MapInfoDialog";
    public static final String INSTANT_OFFERS_MAP_INGRESS = "MapIngress";
    public static final String INSTANT_OFFERS_MAP_LOCATION_HEALTH = "instantOfferMapLocationHealth";
    public static final String INSTANT_OFFERS_MAP_LOCATION_HEALTH_FIX = "instantOfferMapLocationHealthFix";
    public static final String INSTANT_OFFERS_MAP_LOCATION_HEALTH_SHEET = "instantOfferMapLocationHealthSheet";
    public static final String INSTANT_OFFERS_MAP_PLOT_MARKERS = "MapPlotMarkers";
    public static final String INSTANT_OFFERS_MAP_REACH_RING = "instantOfferMapReachRing";
    public static final String INSTANT_OFFERS_MAP_RECENTER_BUTTON = "instantOfferMapRecenterButton";
    public static final String INSTANT_OFFERS_STATION_CLOSURE = "stationClosure";
    public static final String INSTANT_OFFERS_STATION_DETAILS = "MapStationDetails";
    public static final String MAP_OVERLAY_INVALID_ACCESS_POINT = "Invalid Access Point Data";
    public static final String SDK = "FSOffers";
    public static final String TYPE_GET_AVAILABILITY = "GetAvailability";
    public static final String TYPE_INSTANT_OFFERS = "InstantOffers";
    public static final String TYPE_MAP_OVERLAYS = "GetMapOverlays";
    public static final String TYPE_SET_AVAILABILITY = "SetAvailability";

    /* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$AlertDismissSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CLOSE_BUTTON", "GO_TO_OFFERS_BUTTON", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AlertDismissSource {
        CLOSE_BUTTON("IOMoveInfoNaviCloseButton"),
        GO_TO_OFFERS_BUTTON("IOMoveInfoNaviOfferButton");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        AlertDismissSource(String str) {
            this.value = str;
        }

        public static EnumEntries<AlertDismissSource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$ErrorSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ACCESS_POINT_DETAILS", "AVAILABILITY", "GET_MAPS_OVERLAYS", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ErrorSource {
        ACCESS_POINT_DETAILS("AccessPointDetails"),
        AVAILABILITY("Availability"),
        GET_MAPS_OVERLAYS(InstantOfferMetricKeys.TYPE_MAP_OVERLAYS);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        ErrorSource(String str) {
            this.value = str;
        }

        public static EnumEntries<ErrorSource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$IOStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ONLINE", DVICScanVINTaskHandlerContractKt.DVIC_SCAN_VIN_OFFLINE, "UNKNOWN", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum IOStatus {
        ONLINE(CustomTabsCallback.ONLINE_EXTRAS_KEY),
        OFFLINE(OfflineRegionConstants.OFFLINEDIR),
        UNKNOWN("unknown");

        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$IOStatus$Companion;", "", "<init>", "()V", "getIOStatus", "Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$IOStatus;", "lastKnownStatus", "", "(Ljava/lang/Boolean;)Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$IOStatus;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final IOStatus getIOStatus(Boolean lastKnownStatus) {
                if (Intrinsics.areEqual(lastKnownStatus, Boolean.TRUE)) {
                    return IOStatus.ONLINE;
                }
                if (Intrinsics.areEqual(lastKnownStatus, Boolean.FALSE)) {
                    return IOStatus.OFFLINE;
                }
                if (lastKnownStatus == null) {
                    return IOStatus.UNKNOWN;
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        IOStatus(String str) {
            this.value = str;
        }

        public static EnumEntries<IOStatus> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$LocationHealthSheetSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CHIP", "TOAST", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LocationHealthSheetSource {
        CHIP("instantOfferMapLocationHealthChip"),
        TOAST("instantOfferMapLocationHealthToast");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        LocationHealthSheetSource(String str) {
            this.value = str;
        }

        public static EnumEntries<LocationHealthSheetSource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$MapInteraction;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PAN", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum MapInteraction {
        PAN("pan");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        MapInteraction(String str) {
            this.value = str;
        }

        public static EnumEntries<MapInteraction> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$MarkerType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", TRModelTranslator.AMAZON_NOW, TRModelTranslator.FRESH, "POPULARITY", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum MarkerType {
        AMAZON_NOW("AmazonNow"),
        FRESH("Fresh"),
        POPULARITY("Popularity");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        MarkerType(String str) {
            this.value = str;
        }

        public static EnumEntries<MarkerType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: InstantOfferMetricKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$ToggleSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AVAILABILITY_REPOSITORY", "LEGACY", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ToggleSource {
        AVAILABILITY_REPOSITORY("RealTimeAvailabilityRepository"),
        LEGACY("Legacy");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        ToggleSource(String str) {
            this.value = str;
        }

        public static EnumEntries<ToggleSource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    private InstantOfferMetricKeys() {
    }
}
