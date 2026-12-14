package com.google.zxing.qrcode.encoder;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;

/* JADX INFO: loaded from: classes15.dex */
public final class QRCode {
    public static final int NUM_MASK_PATTERNS = 8;
    public ErrorCorrectionLevel ecLevel;
    public int maskPattern = -1;
    public ByteMatrix matrix;
    public Mode mode;
    public Version version;

    public static boolean isValidMaskPattern(int i2) {
        return i2 >= 0 && i2 < 8;
    }

    public final String toString() {
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(200, "<<\n mode: ");
        sbM.append(this.mode);
        sbM.append("\n ecLevel: ");
        sbM.append(this.ecLevel);
        sbM.append("\n version: ");
        sbM.append(this.version);
        sbM.append("\n maskPattern: ");
        sbM.append(this.maskPattern);
        if (this.matrix == null) {
            sbM.append("\n matrix: null\n");
        } else {
            sbM.append("\n matrix:\n");
            sbM.append(this.matrix);
        }
        sbM.append(">>\n");
        return sbM.toString();
    }
}
