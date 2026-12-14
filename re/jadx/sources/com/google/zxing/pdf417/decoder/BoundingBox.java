package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes15.dex */
public final class BoundingBox {
    public ResultPoint bottomLeft;
    public ResultPoint bottomRight;
    public BitMatrix image;
    public int maxX;
    public int maxY;
    public int minX;
    public int minY;
    public ResultPoint topLeft;
    public ResultPoint topRight;

    public BoundingBox(BitMatrix bitMatrix, ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, ResultPoint resultPoint4) throws NotFoundException {
        if ((resultPoint == null && resultPoint3 == null) || ((resultPoint2 == null && resultPoint4 == null) || ((resultPoint != null && resultPoint2 == null) || (resultPoint3 != null && resultPoint4 == null)))) {
            throw NotFoundException.getNotFoundInstance();
        }
        this.image = bitMatrix;
        this.topLeft = resultPoint;
        this.bottomLeft = resultPoint2;
        this.topRight = resultPoint3;
        this.bottomRight = resultPoint4;
        calculateMinMaxValues();
    }

    public static BoundingBox merge(BoundingBox boundingBox, BoundingBox boundingBox2) throws NotFoundException {
        if (boundingBox == null) {
            return boundingBox2;
        }
        return boundingBox2 == null ? boundingBox : new BoundingBox(boundingBox.image, boundingBox.topLeft, boundingBox.bottomLeft, boundingBox2.topRight, boundingBox2.bottomRight);
    }

    public final void calculateMinMaxValues() {
        ResultPoint resultPoint = this.topLeft;
        if (resultPoint == null) {
            this.topLeft = new ResultPoint(0.0f, this.topRight.f3333y);
            this.bottomLeft = new ResultPoint(0.0f, this.bottomRight.f3333y);
        } else if (this.topRight == null) {
            int i2 = this.image.width;
            this.topRight = new ResultPoint(i2 - 1, resultPoint.f3333y);
            this.bottomRight = new ResultPoint(i2 - 1, this.bottomLeft.f3333y);
        }
        this.minX = (int) Math.min(this.topLeft.f3332x, this.bottomLeft.f3332x);
        this.maxX = (int) Math.max(this.topRight.f3332x, this.bottomRight.f3332x);
        this.minY = (int) Math.min(this.topLeft.f3333y, this.topRight.f3333y);
        this.maxY = (int) Math.max(this.bottomLeft.f3333y, this.bottomRight.f3333y);
    }
}
