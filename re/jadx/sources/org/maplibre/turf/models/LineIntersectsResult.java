package org.maplibre.turf.models;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes21.dex */
public final class LineIntersectsResult {
    public final Double horizontalIntersection;
    public final boolean onLine1;
    public final boolean onLine2;
    public final Double verticalIntersection;

    public static class Builder {
        public Double horizontalIntersection;
        public Boolean onLine1;
        public Boolean onLine2;
        public Double verticalIntersection;

        public Builder() {
            Boolean bool = Boolean.FALSE;
            this.onLine1 = bool;
            this.onLine2 = bool;
        }

        public final LineIntersectsResult build() {
            String strConcat = this.onLine1 == null ? " onLine1" : "";
            if (this.onLine2 == null) {
                strConcat = strConcat.concat(" onLine2");
            }
            if (strConcat.isEmpty()) {
                return new LineIntersectsResult(this.horizontalIntersection, this.verticalIntersection, this.onLine1.booleanValue(), this.onLine2.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }
    }

    public LineIntersectsResult(Double d2, Double d3, boolean z2, boolean z3) {
        this.horizontalIntersection = d2;
        this.verticalIntersection = d3;
        this.onLine1 = z2;
        this.onLine2 = z3;
    }

    public static Builder builder() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LineIntersectsResult) {
            LineIntersectsResult lineIntersectsResult = (LineIntersectsResult) obj;
            Double d2 = lineIntersectsResult.verticalIntersection;
            Double d3 = lineIntersectsResult.horizontalIntersection;
            Double d4 = this.horizontalIntersection;
            if (d4 != null ? d4.equals(d3) : d3 == null) {
                Double d5 = this.verticalIntersection;
                if (d5 != null ? d5.equals(d2) : d2 == null) {
                    if (this.onLine1 == lineIntersectsResult.onLine1 && this.onLine2 == lineIntersectsResult.onLine2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Double d2 = this.horizontalIntersection;
        int iHashCode = ((d2 == null ? 0 : d2.hashCode()) ^ 1000003) * 1000003;
        Double d3 = this.verticalIntersection;
        return (((((d3 != null ? d3.hashCode() : 0) ^ iHashCode) * 1000003) ^ (this.onLine1 ? 1231 : 1237)) * 1000003) ^ (this.onLine2 ? 1231 : 1237);
    }

    public final Builder toBuilder() {
        Builder builder = new Builder();
        Boolean bool = Boolean.FALSE;
        builder.onLine1 = bool;
        builder.onLine2 = bool;
        builder.horizontalIntersection = this.horizontalIntersection;
        builder.verticalIntersection = this.verticalIntersection;
        builder.onLine1 = Boolean.valueOf(this.onLine1);
        builder.onLine2 = Boolean.valueOf(this.onLine2);
        return builder;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineIntersectsResult{horizontalIntersection=");
        sb.append(this.horizontalIntersection);
        sb.append(", verticalIntersection=");
        sb.append(this.verticalIntersection);
        sb.append(", onLine1=");
        sb.append(this.onLine1);
        sb.append(", onLine2=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.onLine2, VectorFormat.DEFAULT_SUFFIX);
    }
}
