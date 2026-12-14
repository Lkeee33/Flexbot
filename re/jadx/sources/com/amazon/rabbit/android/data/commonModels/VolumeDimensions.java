package com.amazon.rabbit.android.data.commonModels;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VolumeDimensions {
    public static final double MICRO_PRECISION = 1.0E-6d;
    public static final double NANO_PRECISION = 1.0E-9d;
    public double height;
    public double length;
    public double width;

    public VolumeDimensions(double d2, double d3, double d4) {
        Preconditions.checkArgument(d2 > 0.0d, "length must be positive");
        Preconditions.checkArgument(d3 > 0.0d, "width must be positive");
        Preconditions.checkArgument(d4 > 0.0d, "height must be positive");
        this.length = d2;
        this.width = d3;
        this.height = d4;
    }

    public boolean canContain(VolumeDimensions volumeDimensions, double d2) {
        Preconditions.checkNotNull(volumeDimensions, "VolumeDimesions to be checked can't be null");
        List listAsList = Arrays.asList(Double.valueOf(this.length), Double.valueOf(this.width), Double.valueOf(this.height));
        List listAsList2 = Arrays.asList(Double.valueOf(volumeDimensions.length), Double.valueOf(volumeDimensions.width), Double.valueOf(volumeDimensions.height));
        Collections.sort(listAsList);
        Collections.sort(listAsList2);
        for (int i2 = 0; i2 < listAsList.size(); i2++) {
            if (((Double) listAsList.get(i2)).doubleValue() < ((Double) listAsList2.get(i2)).doubleValue() - d2) {
                return false;
            }
        }
        return true;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof VolumeDimensions;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VolumeDimensions)) {
            return false;
        }
        VolumeDimensions volumeDimensions = (VolumeDimensions) obj;
        return volumeDimensions.canEqual(this) && Double.compare(this.length, volumeDimensions.length) == 0 && Double.compare(this.width, volumeDimensions.width) == 0 && Double.compare(this.height, volumeDimensions.height) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.length);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.width);
        int i2 = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 59) * 59) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.height);
        return (i2 * 59) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }
}
