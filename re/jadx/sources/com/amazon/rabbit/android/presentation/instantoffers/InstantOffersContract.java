package com.amazon.rabbit.android.presentation.instantoffers;

import android.content.Context;
import android.text.SpannableString;
import com.amazon.omwbuseyservice.Geocode;
import com.amazon.omwbuseyservice.offers.GetExternalOfferOutput;
import com.amazon.omwbuseyservice.offers.RejectReason;
import com.amazon.omwbuseyservice.types.PricingUXVersion;
import com.amazon.rabbit.android.data.location.Distance;
import com.amazon.rabbit.android.data.region.model.AccessibilityFeature;
import com.amazon.rabbit.android.presentation.offers.OfferUXLabel;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface InstantOffersContract {

    public interface Presenter {
        void acceptInstantOffer(String str, int i2);

        void callSupport(Context context);

        void getInstantOffer(String str);

        void initializeView(GetExternalOfferOutput getExternalOfferOutput);

        void onAcceptRetryFailed();

        void onAcceptTimeout();

        void onNetworkFailed();

        void onRejectInstantOfferSuccess(RejectReason rejectReason);

        void onRequestFailure(int i2);

        void refreshItinerary();

        void rejectInstantOffer(String str, Geocode geocode, int i2, RejectReason rejectReason);

        void retryToAcceptInstantOffer(String str, int i2);

        void startTravel();
    }

    public interface View {
        void decorateViewForOfferLabel(OfferUXLabel offerUXLabel, Long l2);

        Context getContext();

        void hideLoadingIndicator();

        void onAcceptOffer();

        void onDeclineOffer(RejectReason rejectReason);

        void setAccessibilityInformation(List<AccessibilityFeature> list);

        void setComplianceDisclaimerInfo(String str);

        void setMapMarkerLocations(List<InstantOfferItineraryStop> list);

        void setOfferName(String str);

        void setPackageInformation(String str);

        void setSurgePriceInfo(String str);

        void setupEstimatedDistanceAndTime(Distance distance, Long l2, Long l3, Integer num);

        void setupInstantOfferItineraryStopsDetails(List<InstantOfferItineraryStop> list);

        void setupOfferPriceAndEstimatedTips(String str, String str2, String str3, PricingUXVersion pricingUXVersion);

        void setupOfferPriceAndUpfrontTips(String str, String str2, String str3, boolean z2, boolean z3, PricingUXVersion pricingUXVersion);

        @Deprecated
        void setupPriceRangeAndTips(String str, String str2);

        void setupPriceRangeDescription(SpannableString spannableString);

        void setupSwipeButton(int i2, int i3);

        void setupToolbar();

        void showLoadingIndicator();

        void showTechnicalError();

        void showTechnicalErrorWithCode(int i2);

        void showUnableToAcceptAfterRetryError();

        void showUncertainAcceptanceError();

        void startTravel();
    }
}
