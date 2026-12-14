package com.bugsnag.android.internal;

import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import com.bugsnag.android.JsonStream;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: JsonHelper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/internal/JsonHelper;", "", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JsonHelper {
    public static final JsonHelper INSTANCE = new JsonHelper();

    private JsonHelper() {
    }

    public static Map deserialize(InputStream inputStream) throws IOException, JsonCollectionParser.JsonParseException {
        JsonCollectionParser jsonCollectionParser = new JsonCollectionParser(inputStream);
        Serializable value = jsonCollectionParser.parseValue();
        jsonCollectionParser.skipWhitespace();
        if (jsonCollectionParser.current != -1) {
            throw new JsonCollectionParser.JsonParseException("Unexpected content after JSON at position " + jsonCollectionParser.position);
        }
        if (!(value instanceof Map)) {
            throw new IllegalArgumentException("Expected JSON object at root level");
        }
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        return (Map) value;
    }

    public static Long jsonToLong(Object obj) {
        long jLongValue;
        if (obj != null) {
            if (obj instanceof Number) {
                return Long.valueOf(((Number) obj).longValue());
            }
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(obj, "Cannot convert ", " to long"));
            }
            if (((CharSequence) obj).length() != 0) {
                try {
                    return Long.decode((String) obj);
                } catch (NumberFormatException e2) {
                    String str = (String) obj;
                    if (StringsKt__StringsJVMKt.startsWith$default(str, "0x", false, 2, null)) {
                        if (str.length() != 18) {
                            throw e2;
                        }
                        int length = str.length() - 2;
                        String strSubstring = str.substring(0, length);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        jLongValue = Long.parseLong(UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3.m(length, str, "this as java.lang.String…ing(startIndex, endIndex)"), CharsKt__CharJVMKt.checkRadix(16)) | (Long.decode(strSubstring).longValue() << 8);
                    } else {
                        if (str.length() < 19) {
                            throw e2;
                        }
                        int length2 = str.length() - 3;
                        String strSubstring2 = str.substring(0, length2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        long jLongValue2 = Long.decode(strSubstring2).longValue() * ((long) 1000);
                        String strSubstring3 = str.substring(length2, str.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                        jLongValue = Long.decode(strSubstring3).longValue() + jLongValue2;
                    }
                    return Long.valueOf(jLongValue);
                }
            }
        }
        return null;
    }

    public static byte[] serialize(JsonStream.Streamable streamable) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PrintWriter printWriter = new PrintWriter(byteArrayOutputStream);
            try {
                JsonStream jsonStream = new JsonStream(printWriter);
                try {
                    streamable.toStream(jsonStream);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(jsonStream, null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(printWriter, null);
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(jsonStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(printWriter, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                CloseableKt.closeFinally(byteArrayOutputStream, th5);
                throw th6;
            }
        }
    }

    public static String ulongToHex(Long l2) {
        if (l2 == null) {
            return null;
        }
        return l2.longValue() >= 0 ? DatePickerDefaults$$ExternalSyntheticOutline0.m("0x%x", "format(this, *args)", 1, new Object[]{l2}) : DatePickerDefaults$$ExternalSyntheticOutline0.m("0x%x%02x", "format(this, *args)", 2, new Object[]{Long.valueOf(l2.longValue() >>> 8), Long.valueOf(l2.longValue() & 255)});
    }
}
