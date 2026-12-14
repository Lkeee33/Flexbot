package com.amazon.rabbit.android.data.transporter;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes28.dex */
public class VehicleAttributes {
    private String vin;

    public static class VehicleAttributesBuilder {
        private String vin;

        public VehicleAttributes build() {
            return new VehicleAttributes(this.vin);
        }

        public String toString() {
            return G$$ExternalSyntheticOutline0.m(new StringBuilder("VehicleAttributes.VehicleAttributesBuilder(vin="), this.vin, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public VehicleAttributesBuilder vin(String str) {
            this.vin = str;
            return this;
        }
    }

    public VehicleAttributes(String str) {
        this.vin = str;
    }

    public static VehicleAttributesBuilder builder() {
        return new VehicleAttributesBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof VehicleAttributes;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VehicleAttributes)) {
            return false;
        }
        VehicleAttributes vehicleAttributes = (VehicleAttributes) obj;
        if (!vehicleAttributes.canEqual(this)) {
            return false;
        }
        String vin = getVin();
        String vin2 = vehicleAttributes.getVin();
        return vin != null ? vin.equals(vin2) : vin2 == null;
    }

    public String getVin() {
        return this.vin;
    }

    public int hashCode() {
        String vin = getVin();
        return 59 + (vin == null ? 43 : vin.hashCode());
    }

    public String toString() {
        return "VehicleAttributes(vin=" + getVin() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
