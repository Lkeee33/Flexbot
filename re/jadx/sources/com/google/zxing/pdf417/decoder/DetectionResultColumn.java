package com.google.zxing.pdf417.decoder;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.Formatter;

/* JADX INFO: loaded from: classes15.dex */
public class DetectionResultColumn {
    private static final int MAX_NEARBY_DISTANCE = 5;
    public final BoundingBox boundingBox;
    public final Codeword[] codewords;

    public DetectionResultColumn(BoundingBox boundingBox) {
        BoundingBox boundingBox2 = new BoundingBox();
        BitMatrix bitMatrix = boundingBox.image;
        ResultPoint resultPoint = boundingBox.topLeft;
        ResultPoint resultPoint2 = boundingBox.bottomLeft;
        ResultPoint resultPoint3 = boundingBox.topRight;
        ResultPoint resultPoint4 = boundingBox.bottomRight;
        boundingBox2.image = bitMatrix;
        boundingBox2.topLeft = resultPoint;
        boundingBox2.bottomLeft = resultPoint2;
        boundingBox2.topRight = resultPoint3;
        boundingBox2.bottomRight = resultPoint4;
        boundingBox2.calculateMinMaxValues();
        this.boundingBox = boundingBox2;
        this.codewords = new Codeword[(boundingBox.maxY - boundingBox.minY) + 1];
    }

    public final Codeword getCodewordNearby(int i2) {
        Codeword codeword;
        Codeword codeword2;
        int iImageRowToCodewordIndex = imageRowToCodewordIndex(i2);
        Codeword[] codewordArr = this.codewords;
        Codeword codeword3 = codewordArr[iImageRowToCodewordIndex];
        if (codeword3 != null) {
            return codeword3;
        }
        for (int i3 = 1; i3 < 5; i3++) {
            int iImageRowToCodewordIndex2 = imageRowToCodewordIndex(i2) - i3;
            if (iImageRowToCodewordIndex2 >= 0 && (codeword2 = codewordArr[iImageRowToCodewordIndex2]) != null) {
                return codeword2;
            }
            int iImageRowToCodewordIndex3 = imageRowToCodewordIndex(i2) + i3;
            if (iImageRowToCodewordIndex3 < codewordArr.length && (codeword = codewordArr[iImageRowToCodewordIndex3]) != null) {
                return codeword;
            }
        }
        return null;
    }

    public final int imageRowToCodewordIndex(int i2) {
        return i2 - this.boundingBox.minY;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        int i2 = 0;
        for (Codeword codeword : this.codewords) {
            if (codeword == null) {
                formatter.format("%3d:    |   %n", Integer.valueOf(i2));
                i2++;
            } else {
                formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i2), Integer.valueOf(codeword.rowNumber), Integer.valueOf(codeword.value));
                i2++;
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
