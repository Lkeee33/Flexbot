package com.amazonaws.mobileconnectors.amazonmobileanalytics.monetization;

import android.util.Log;
import com.amazon.geospatial.styles.Stylesheet;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.EventClient;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class AmazonMonetizationEventBuilder extends MonetizationEventBuilder {
    private static final String TAG = "AmazonMonetizationEventBuilder";

    public AmazonMonetizationEventBuilder(EventClient eventClient) {
        super(eventClient);
        setStore(Stylesheet.AMZN);
    }

    public static AmazonMonetizationEventBuilder create(EventClient eventClient) {
        return new AmazonMonetizationEventBuilder(eventClient);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.monetization.MonetizationEventBuilder
    public boolean isValid() {
        if (getProductId() == null) {
            Log.w(TAG, "Amazon Monetization event is not valid: it is missing the product id");
            return false;
        }
        if (getQuantity() == null) {
            Log.w(TAG, "Amazon Monetization event is not valid: it is missing the quantity");
            return false;
        }
        if (getFormattedItemPrice() != null) {
            return true;
        }
        Log.w(TAG, "Amazon Monetization event is not valid: it is missing the formatted localized price");
        return false;
    }

    public AmazonMonetizationEventBuilder withFormattedItemPrice(String str) {
        setFormattedItemPrice(str);
        return this;
    }

    public AmazonMonetizationEventBuilder withProductId(String str) {
        setProductId(str);
        return this;
    }

    public AmazonMonetizationEventBuilder withQuantity(Double d2) {
        setQuantity(d2);
        return this;
    }
}
