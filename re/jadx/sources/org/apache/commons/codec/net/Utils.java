package org.apache.commons.codec.net;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import org.apache.commons.codec.DecoderException;

/* JADX INFO: loaded from: classes20.dex */
class Utils {
    public static int digit16(byte b2) throws DecoderException {
        int iDigit = Character.digit((char) b2, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new DecoderException(j$a$$ExternalSyntheticOutline1.m(b2, "Invalid URL encoding: not a valid digit (radix 16): "));
    }
}
