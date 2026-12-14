package androidx.constraintlayout.core.motion.utils;

import com.amazon.geostudiogam.model.AttributeData$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes13.dex */
public class Schlick extends Easing {
    private static final boolean DEBUG = false;
    double mEps;
    double mS;
    double mT;

    public Schlick(String str) {
        this.mStr = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.mS = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i2 = iIndexOf2 + 1;
        this.mT = Double.parseDouble(str.substring(i2, str.indexOf(44, i2)).trim());
    }

    private double dfunc(double d2) {
        double d3;
        double dM;
        double d4 = this.mT;
        if (d2 < d4) {
            double d5 = this.mS;
            d3 = d5 * d4 * d4;
            dM = (((d4 - d2) * d5) + d2) * AttributeData$$ExternalSyntheticOutline0.m(d4, d2, d5, d2);
        } else {
            double d6 = this.mS;
            d3 = (d4 - 1.0d) * (d4 - 1.0d) * d6;
            dM = ((((d4 - d2) * (-d6)) - d2) + 1.0d) * ((((d4 - d2) * (-d6)) - d2) + 1.0d);
        }
        return d3 / dM;
    }

    private double func(double d2) {
        double d3 = this.mT;
        if (d2 < d3) {
            return (d3 * d2) / (((d3 - d2) * this.mS) + d2);
        }
        return ((d2 - 1.0d) * (1.0d - d3)) / ((1.0d - d2) - ((d3 - d2) * this.mS));
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double get(double d2) {
        return func(d2);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double getDiff(double d2) {
        return dfunc(d2);
    }
}
