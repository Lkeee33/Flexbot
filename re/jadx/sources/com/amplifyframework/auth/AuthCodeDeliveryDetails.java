package com.amplifyframework.auth;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.autofill.HintConstants;
import androidx.core.util.ObjectsCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class AuthCodeDeliveryDetails {
    private String attributeName;
    private DeliveryMedium deliveryMedium;
    private String destination;

    public enum DeliveryMedium {
        EMAIL("email"),
        SMS("sms"),
        PHONE(HintConstants.AUTOFILL_HINT_PHONE),
        UNKNOWN("unknown");

        private String value;

        DeliveryMedium(String str) {
            Objects.requireNonNull(str);
            this.value = str;
        }

        @NonNull
        public static DeliveryMedium fromString(String str) {
            for (DeliveryMedium deliveryMedium : values()) {
                if (deliveryMedium.getValue().equalsIgnoreCase(str)) {
                    return deliveryMedium;
                }
            }
            return UNKNOWN;
        }

        @NonNull
        public String getValue() {
            return this.value;
        }
    }

    public AuthCodeDeliveryDetails(@NonNull String str, @NonNull DeliveryMedium deliveryMedium) {
        this(str, deliveryMedium, null);
    }

    public AuthCodeDeliveryDetails(@NonNull String str, @NonNull DeliveryMedium deliveryMedium, @Nullable String str2) {
        Objects.requireNonNull(str);
        this.destination = str;
        Objects.requireNonNull(deliveryMedium);
        this.deliveryMedium = deliveryMedium;
        this.attributeName = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AuthCodeDeliveryDetails.class == obj.getClass()) {
            AuthCodeDeliveryDetails authCodeDeliveryDetails = (AuthCodeDeliveryDetails) obj;
            if (ObjectsCompat.equals(getDestination(), authCodeDeliveryDetails.getDestination()) && ObjectsCompat.equals(getDeliveryMedium(), authCodeDeliveryDetails.getDeliveryMedium()) && ObjectsCompat.equals(getAttributeName(), authCodeDeliveryDetails.getAttributeName())) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public String getAttributeName() {
        return this.attributeName;
    }

    @NonNull
    public DeliveryMedium getDeliveryMedium() {
        return this.deliveryMedium;
    }

    @NonNull
    public String getDestination() {
        return this.destination;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getDestination(), getDeliveryMedium(), getAttributeName());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AuthCodeDeliveryDetails{destination='");
        sb.append(this.destination);
        sb.append("', deliveryMedium=");
        sb.append(this.deliveryMedium);
        sb.append(", attributeName='");
        return G$$ExternalSyntheticOutline0.m(sb, this.attributeName, "'}");
    }
}
