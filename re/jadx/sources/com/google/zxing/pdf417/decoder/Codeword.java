package com.google.zxing.pdf417.decoder;

import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;

/* JADX INFO: loaded from: classes15.dex */
public final class Codeword {
    private static final int BARCODE_ROW_UNKNOWN = -1;
    public final int bucket;
    public final int endX;
    public int rowNumber = -1;
    public final int startX;
    public final int value;

    public Codeword(int i2, int i3, int i4, int i5) {
        this.startX = i2;
        this.endX = i3;
        this.bucket = i4;
        this.value = i5;
    }

    public final boolean isValidRowNumber(int i2) {
        if (i2 != -1) {
            return this.bucket == (i2 % 3) * 3;
        }
        return false;
    }

    public final void setRowNumberAsRowIndicatorColumn() {
        this.rowNumber = (this.bucket / 3) + ((this.value / 30) * 3);
    }

    public final String toString() {
        return this.rowNumber + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + this.value;
    }
}
