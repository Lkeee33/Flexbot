package com.amazon.flex.scheduling.offers.offerdetails;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfferDetailsMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsOfferAttributes;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "EXPECTING_ROUTE_INFORMATION", "EXPECTING_ACCESSIBILITY_INFORMATION", "EXPECTING_ADDITIONAL_OFFER_DETAILS", "MISSING_WEIGHT_INFORMATION", "MISSING_DIMENSION_INFORMATION", "MISSING_DISTANCE_INFORMATION", "MISSING_DELIVERY_AREA_INFORMATION", "MISSING_ACCESSIBILITY_INFO", "MISSING_OUTBOUND_DISTANCE_INFORMATION", "MISSING_OUTBOUND_DURATION_INFORMATION", "MISSING_STOPS_INFORMATION", "MISSING_ROUTE_ESTIMATES", "MISSING_PACKAGE_INFORMATION", "WITH_COMPLIANCE_DISCLAIMER_INFORMATION", "INVALID_CHECK_IN_TIME", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfferDetailsOfferAttributes {
    EXPECTING_ROUTE_INFORMATION("ExpectingRouteAttributes"),
    EXPECTING_ACCESSIBILITY_INFORMATION("ExpectingAccessibilityAttributes"),
    EXPECTING_ADDITIONAL_OFFER_DETAILS("ExpectingAdditionalOfferDetails"),
    MISSING_WEIGHT_INFORMATION("NoWeightInformation"),
    MISSING_DIMENSION_INFORMATION("NoDimensionInformation"),
    MISSING_DISTANCE_INFORMATION("NoDistanceInformation"),
    MISSING_DELIVERY_AREA_INFORMATION("NoDeliveryAreaInformation"),
    MISSING_ACCESSIBILITY_INFO("NoAccessibilityInformation"),
    MISSING_OUTBOUND_DISTANCE_INFORMATION("NoOutboundDistanceInformation"),
    MISSING_OUTBOUND_DURATION_INFORMATION("NoOutboundDurationInformation"),
    MISSING_STOPS_INFORMATION("NoStopsInformation"),
    MISSING_ROUTE_ESTIMATES("NoRouteEstimates"),
    MISSING_PACKAGE_INFORMATION("NoPackageInformation"),
    WITH_COMPLIANCE_DISCLAIMER_INFORMATION("ExpectingComplianceDisclaimerInformation"),
    INVALID_CHECK_IN_TIME("InvalidCheckInTime");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    OfferDetailsOfferAttributes(String str) {
        this.value = str;
    }

    public static EnumEntries<OfferDetailsOfferAttributes> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
