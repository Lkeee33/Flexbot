package com.airbnb.lottie.utils;

import a.V$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes22.dex */
public class GammaEvaluator {
    private static float EOCF_sRGB(float f2) {
        return f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float OECF_sRGB(float f2) {
        return f2 <= 0.0031308f ? f2 * 12.92f : (float) ((Math.pow(f2, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int evaluate(float f2, int i2, int i3) {
        if (i2 == i3) {
            return i2;
        }
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float f4 = ((i3 >> 24) & 255) / 255.0f;
        float fEOCF_sRGB = EOCF_sRGB(((i2 >> 16) & 255) / 255.0f);
        float fEOCF_sRGB2 = EOCF_sRGB(((i2 >> 8) & 255) / 255.0f);
        float fEOCF_sRGB3 = EOCF_sRGB((i2 & 255) / 255.0f);
        float fEOCF_sRGB4 = EOCF_sRGB(((i3 >> 16) & 255) / 255.0f);
        float fEOCF_sRGB5 = EOCF_sRGB(((i3 >> 8) & 255) / 255.0f);
        float fEOCF_sRGB6 = EOCF_sRGB((i3 & 255) / 255.0f);
        float fM = V$$ExternalSyntheticOutline0.m(f4, f3, f2, f3);
        float fM2 = V$$ExternalSyntheticOutline0.m(fEOCF_sRGB4, fEOCF_sRGB, f2, fEOCF_sRGB);
        float fM3 = V$$ExternalSyntheticOutline0.m(fEOCF_sRGB5, fEOCF_sRGB2, f2, fEOCF_sRGB2);
        float fM4 = V$$ExternalSyntheticOutline0.m(fEOCF_sRGB6, fEOCF_sRGB3, f2, fEOCF_sRGB3);
        float fOECF_sRGB = OECF_sRGB(fM2) * 255.0f;
        float fOECF_sRGB2 = OECF_sRGB(fM3) * 255.0f;
        return Math.round(OECF_sRGB(fM4) * 255.0f) | (Math.round(fOECF_sRGB) << 16) | (Math.round(fM * 255.0f) << 24) | (Math.round(fOECF_sRGB2) << 8);
    }
}
