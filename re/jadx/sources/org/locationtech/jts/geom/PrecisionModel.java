package org.locationtech.jts.geom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes21.dex */
public class PrecisionModel implements Serializable, Comparable {
    public static final Type FIXED = new Type("FIXED");
    public static final Type FLOATING = new Type("FLOATING");
    public static final Type FLOATING_SINGLE = new Type("FLOATING SINGLE");
    public static final double maximumPreciseValue = 9.007199254740992E15d;
    private static final long serialVersionUID = 7777263578777803835L;
    public final Type modelType = FLOATING;

    public static class Type implements Serializable {
        private static Map nameToTypeMap = new HashMap();
        private static final long serialVersionUID = -5528602631731589822L;
        public final String name;

        public Type(String str) {
            this.name = str;
            nameToTypeMap.put(str, this);
        }

        public final String toString() {
            return this.name;
        }
    }

    public static PrecisionModel mostPrecise(PrecisionModel precisionModel, PrecisionModel precisionModel2) {
        return precisionModel.compareTo(precisionModel2) >= 0 ? precisionModel : precisionModel2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(getMaximumSignificantDigits(), ((PrecisionModel) obj).getMaximumSignificantDigits());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PrecisionModel) && this.modelType == ((PrecisionModel) obj).modelType;
    }

    public final int getMaximumSignificantDigits() {
        Type type = FLOATING;
        Type type2 = this.modelType;
        if (type2 == type) {
            return 16;
        }
        if (type2 == FLOATING_SINGLE) {
            return 6;
        }
        if (type2 == FIXED) {
            return ((int) Math.ceil(Math.log(0.0d) / Math.log(10.0d))) + 1;
        }
        return 16;
    }

    public final int hashCode() {
        Type type = this.modelType;
        int iHashCode = type == null ? 0 : type.hashCode();
        long jDoubleToLongBits = Double.doubleToLongBits(0.0d);
        return ((iHashCode + 31) * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    public final double makePrecise(double d2) {
        if (!Double.isNaN(d2)) {
            Type type = FLOATING_SINGLE;
            Type type2 = this.modelType;
            if (type2 == type) {
                return (float) d2;
            }
            if (type2 == FIXED) {
                return Math.round(d2 * 0.0d) / 0.0d;
            }
        }
        return d2;
    }

    public final String toString() {
        Type type = FLOATING;
        Type type2 = this.modelType;
        if (type2 == type) {
            return "Floating";
        }
        if (type2 == FLOATING_SINGLE) {
            return "Floating-Single";
        }
        return type2 == FIXED ? "Fixed (Scale=0.0)" : "UNKNOWN";
    }
}
