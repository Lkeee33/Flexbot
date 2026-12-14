package com.amazonaws.mobileconnectors.amazonmobileanalytics.monetization;

import android.util.Log;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.EventClient;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class GooglePlayMonetizationEventBuilder extends MonetizationEventBuilder {
    private static final String TAG = "GooglePlayMonetizationEventBuilder";

    public GooglePlayMonetizationEventBuilder(EventClient eventClient) {
        super(eventClient);
        setStore("Google Play");
    }

    public static GooglePlayMonetizationEventBuilder create(EventClient eventClient) {
        return new GooglePlayMonetizationEventBuilder(eventClient);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.monetization.MonetizationEventBuilder
    public boolean isValid() {
        if (getProductId() == null) {
            Log.w(TAG, "Cannot build Google Monetization event: it is missing the product id");
            return false;
        }
        if (getQuantity() == null) {
            Log.w(TAG, "Google Monetization event is not valid: it is missing the quantity");
            return false;
        }
        if (getFormattedItemPrice() == null) {
            Log.w(TAG, "Google Monetization event is not valid: it is missing the formatted localized price");
            return false;
        }
        if (getTransactionId() != null) {
            return true;
        }
        Log.w(TAG, "Google Monetization event is not valid: it is missing the transaction id");
        return false;
    }

    public GooglePlayMonetizationEventBuilder withFormattedItemPrice(String str) {
        setFormattedItemPrice(str);
        return this;
    }

    public GooglePlayMonetizationEventBuilder withProductId(String str) {
        setProductId(str);
        return this;
    }

    public GooglePlayMonetizationEventBuilder withQuantity(Double d2) {
        setQuantity(d2);
        return this;
    }

    public GooglePlayMonetizationEventBuilder withTransactionId(String str) {
        setTransactionId(str);
        return this;
    }
}
