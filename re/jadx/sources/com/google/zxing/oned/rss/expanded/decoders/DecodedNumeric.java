package com.google.zxing.oned.rss.expanded.decoders;

import com.google.inject.internal.asm.C$ClassVisitor;
import com.google.zxing.FormatException;

/* JADX INFO: loaded from: classes15.dex */
public final class DecodedNumeric extends C$ClassVisitor {
    static final int FNC1 = 10;
    public final int firstDigit;
    public final int secondDigit;

    public DecodedNumeric(int i2, int i3, int i4) throws FormatException {
        super(i2);
        if (i3 < 0 || i3 > 10 || i4 < 0 || i4 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.firstDigit = i3;
        this.secondDigit = i4;
    }
}
