package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes22.dex */
public final class GradientColorParser implements ValueParser<GradientColor> {
    public int colorPoints;

    @Override // com.airbnb.lottie.parser.ValueParser
    public final GradientColor parse(JsonReader jsonReader, float f2) throws IOException {
        int i2;
        double dLerp;
        ArrayList arrayList = new ArrayList();
        boolean z2 = jsonReader.peek() == JsonReader.Token.BEGIN_ARRAY;
        if (z2) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (z2) {
            jsonReader.endArray();
        }
        if (this.colorPoints == -1) {
            this.colorPoints = arrayList.size() / 4;
        }
        int i3 = this.colorPoints;
        float[] fArr = new float[i3];
        int[] iArr = new int[i3];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i2 = this.colorPoints * 4;
            if (i4 >= i2) {
                break;
            }
            int i7 = i4 / 4;
            double dFloatValue = ((Float) arrayList.get(i4)).floatValue();
            int i8 = i4 % 4;
            if (i8 == 0) {
                fArr[i7] = (float) dFloatValue;
            } else if (i8 == 1) {
                i5 = (int) (dFloatValue * 255.0d);
            } else if (i8 == 2) {
                i6 = (int) (dFloatValue * 255.0d);
            } else if (i8 == 3) {
                iArr[i7] = Color.argb(255, i5, i6, (int) (dFloatValue * 255.0d));
            }
            i4++;
        }
        GradientColor gradientColor = new GradientColor(fArr, iArr);
        if (arrayList.size() > i2) {
            int size = (arrayList.size() - i2) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i9 = 0;
            while (i2 < arrayList.size()) {
                if (i2 % 2 == 0) {
                    dArr[i9] = ((Float) arrayList.get(i2)).floatValue();
                } else {
                    dArr2[i9] = ((Float) arrayList.get(i2)).floatValue();
                    i9++;
                }
                i2++;
            }
            for (int i10 = 0; i10 < iArr.length; i10++) {
                int i11 = iArr[i10];
                double d2 = gradientColor.positions[i10];
                int i12 = 1;
                while (true) {
                    if (i12 >= size) {
                        dLerp = dArr2[size - 1];
                        break;
                    }
                    int i13 = i12 - 1;
                    double d3 = dArr[i13];
                    double d4 = dArr[i12];
                    if (d4 >= d2) {
                        dLerp = MiscUtils.lerp(dArr2[i13], dArr2[i12], (d2 - d3) / (d4 - d3));
                        break;
                    }
                    i12++;
                }
                iArr[i10] = Color.argb((int) (dLerp * 255.0d), Color.red(i11), Color.green(i11), Color.blue(i11));
            }
        }
        return gradientColor;
    }
}
