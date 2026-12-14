package qrcode.internals;

import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import qrcode.raw.QRCodeDataType;

/* JADX INFO: compiled from: QRData.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class QRAlphaNum extends QRData {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRAlphaNum(String data) {
        super(QRCodeDataType.UPPER_ALPHA_NUM, data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public static int charCode(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('A' <= c2 && c2 < '[') {
            return c2 - '7';
        }
        if (c2 == ' ') {
            return 36;
        }
        if (c2 == ':') {
            return 44;
        }
        if (c2 == '$') {
            return 37;
        }
        if (c2 == '%') {
            return 38;
        }
        if (c2 == '*') {
            return 39;
        }
        if (c2 == '+') {
            return 40;
        }
        switch (c2) {
            case '-':
                return 41;
            case '.':
                return 42;
            case '/':
                return 43;
            default:
                throw new IllegalArgumentException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m("Illegal character: ", c2));
        }
    }

    @Override // qrcode.internals.QRData
    public final int length() {
        return this.data.length();
    }

    @Override // qrcode.internals.QRData
    public final void write(BitBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        String str = this.data;
        int length = str.length();
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= length) {
                break;
            }
            buffer.put(charCode(str.charAt(i3)) + (charCode(str.charAt(i2)) * 45), 11);
            i2 += 2;
        }
        if (i2 < length) {
            buffer.put(charCode(str.charAt(i2)), 6);
        }
    }
}
