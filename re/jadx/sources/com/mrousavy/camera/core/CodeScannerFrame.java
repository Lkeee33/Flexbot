package com.mrousavy.camera.core;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CodeScannerFrame.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class CodeScannerFrame {
    public final int height;
    public final int width;

    public CodeScannerFrame(int i2, int i3) {
        this.width = i2;
        this.height = i3;
    }

    public static CodeScannerFrame copy$default(CodeScannerFrame codeScannerFrame, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = codeScannerFrame.width;
        }
        if ((i4 & 2) != 0) {
            i3 = codeScannerFrame.height;
        }
        codeScannerFrame.getClass();
        return new CodeScannerFrame(i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CodeScannerFrame)) {
            return false;
        }
        CodeScannerFrame codeScannerFrame = (CodeScannerFrame) obj;
        return this.width == codeScannerFrame.width && this.height == codeScannerFrame.height;
    }

    public final int hashCode() {
        return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
    }

    public final String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("CodeScannerFrame(width=", this.width, ", height=", this.height, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
