package com.google.zxing.oned.rss.expanded.decoders;

import com.google.inject.internal.asm.C$ClassVisitor;

/* JADX INFO: loaded from: classes15.dex */
public final class DecodedInformation extends C$ClassVisitor {
    public final String newString;
    public final boolean remaining;
    public final int remainingValue;

    public DecodedInformation(int i2, String str) {
        super(i2);
        this.newString = str;
        this.remaining = false;
        this.remainingValue = 0;
    }

    public DecodedInformation(int i2, String str, int i3) {
        super(i2);
        this.remaining = true;
        this.remainingValue = i3;
        this.newString = str;
    }
}
