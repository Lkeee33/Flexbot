package com.microblink.util;

import androidx.annotation.Keep;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/microblink/util/StringUtils;", "", "()V", "convertByteArrayToString", "", "rawBytes", "", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StringUtils {
    public static final StringUtils INSTANCE = new StringUtils();

    private StringUtils() {
    }

    @JvmStatic
    @Keep
    public static final String convertByteArrayToString(byte[] rawBytes) {
        Intrinsics.checkNotNullParameter(rawBytes, "rawBytes");
        String[] strArr = {"UTF-8", "ISO-8859-1", "UTF-16", "US-ASCII"};
        for (int i2 = 0; i2 < 4; i2++) {
            try {
                String string = Charset.forName(strArr[i2]).newDecoder().decode(ByteBuffer.wrap(rawBytes)).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            } catch (CharacterCodingException unused) {
            }
        }
        Charset charsetForName = Charset.forName("US-ASCII");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        return new String(rawBytes, charsetForName);
    }
}
