package coil3;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Path;

/* JADX INFO: compiled from: Uri.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class UriKt {
    public static final Uri Uri(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str == null && str2 == null && str3 == null && str4 == null && str5 == null) {
            throw new IllegalArgumentException("At least one of scheme, authority, path, query, or fragment must be non-null.");
        }
        return new Uri(buildData(str, str2, str3, str4, str5), str6, str, str2, str3);
    }

    public static /* synthetic */ Uri Uri$default(String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        if ((i2 & 16) != 0) {
            str5 = null;
        }
        if ((i2 & 32) != 0) {
            str6 = Path.DIRECTORY_SEPARATOR;
        }
        return Uri(str, str2, str3, str4, str5, str6);
    }

    private static final String buildData(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append(str);
            sb.append(AbstractJsonLexerKt.COLON);
        }
        if (str2 != null) {
            sb.append("//");
            sb.append(str2);
        }
        if (str3 != null) {
            sb.append(str3);
        }
        if (str4 != null) {
            sb.append('?');
            sb.append(str4);
        }
        if (str5 != null) {
            sb.append('#');
            sb.append(str5);
        }
        return sb.toString();
    }

    public static final String getFilePath(Uri uri) {
        List<String> pathSegments = getPathSegments(uri);
        if (pathSegments.isEmpty()) {
            return null;
        }
        String str = uri.path;
        String str2 = uri.separator;
        Intrinsics.checkNotNull(str);
        if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
            str2 = "";
        }
        return CollectionsKt___CollectionsKt.joinToString$default(pathSegments, uri.separator, str2, null, 0, null, null, 60, null);
    }

    private static final int getLength(String str) {
        if (str != null) {
            return str.length();
        }
        return 0;
    }

    public static final List<String> getPathSegments(Uri uri) {
        String str = uri.path;
        if (str == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int iIndexOf$default = -1;
        while (iIndexOf$default < str.length()) {
            int i2 = iIndexOf$default + 1;
            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '/', i2, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = str.length();
            }
            String strSubstring = str.substring(i2, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
        }
        return arrayList;
    }

    private static final Uri parseUri(String str, String str2, String str3) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String strSubstring4;
        boolean z2 = true;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = 0;
        while (i7 < str.length()) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i4 == -1 && i2 == -1) {
                            i4 = i7 + 1;
                        }
                    } else if (z2 && i4 == -1 && i2 == -1) {
                        int i8 = i7 + 2;
                        if (i8 < str2.length() && str2.charAt(i7 + 1) == '/' && str2.charAt(i8) == '/') {
                            i5 = i7 + 3;
                            z2 = false;
                            i6 = i7;
                            i7 = i8;
                        } else if (Intrinsics.areEqual(str, str2)) {
                            i3 = i7 + 1;
                            i6 = i7;
                            i7 = i3;
                            i5 = i7;
                        }
                    }
                } else if (i3 == -1 && i4 == -1 && i2 == -1) {
                    i3 = i5 == -1 ? 0 : i7;
                    z2 = false;
                }
            } else if (i2 == -1) {
                i2 = i7 + 1;
            }
            i7++;
        }
        int iMin = Math.min(i2 == -1 ? Integer.MAX_VALUE : i2 - 1, str.length());
        int iMin2 = Math.min(i4 == -1 ? Integer.MAX_VALUE : i4 - 1, iMin);
        if (i5 != -1) {
            strSubstring2 = str.substring(0, i6);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            strSubstring = str.substring(i5, Math.min(i3 != -1 ? i3 : Integer.MAX_VALUE, iMin2));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        if (i3 != -1) {
            strSubstring3 = str.substring(i3, iMin2);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        } else {
            strSubstring3 = null;
        }
        if (i4 != -1) {
            strSubstring4 = str.substring(i4, iMin);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        } else {
            strSubstring4 = null;
        }
        String strM = i2 != -1 ? UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3.m(i2, str, "substring(...)") : null;
        byte[] bArr = new byte[Math.max(0, Math.max(getLength(strSubstring2), Math.max(getLength(strSubstring), Math.max(getLength(strSubstring3), Math.max(getLength(strSubstring4), getLength(strM))))) - 2)];
        String strPercentDecode = strSubstring2 != null ? percentDecode(strSubstring2, bArr) : null;
        String strPercentDecode2 = strSubstring != null ? percentDecode(strSubstring, bArr) : null;
        String strPercentDecode3 = strSubstring3 != null ? percentDecode(strSubstring3, bArr) : null;
        if (strSubstring4 != null) {
            percentDecode(strSubstring4, bArr);
        }
        if (strM != null) {
            percentDecode(strM, bArr);
        }
        return new Uri(str, str3, strPercentDecode, strPercentDecode2, strPercentDecode3);
    }

    private static final String percentDecode(String str, byte[] bArr) {
        byte[] bArr2;
        int length = str.length();
        int i2 = 0;
        int iMax = Math.max(0, length - 2);
        int i3 = 0;
        while (true) {
            if (i2 < iMax) {
                bArr2 = bArr;
                if (str.charAt(i2) == '%') {
                    int i4 = i2 + 3;
                    try {
                        String strSubstring = str.substring(i2 + 1, i4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        bArr2[i3] = (byte) Integer.parseInt(strSubstring, CharsKt__CharJVMKt.checkRadix(16));
                        i3++;
                        bArr = bArr2;
                        i2 = i4;
                    } catch (NumberFormatException unused) {
                        bArr2[i3] = (byte) str.charAt(i2);
                        i3++;
                        i2++;
                        bArr = bArr2;
                    }
                }
            } else {
                if (i2 == i3) {
                    return str;
                }
                if (i2 >= length) {
                    return StringsKt__StringsJVMKt.decodeToString$default(bArr, 0, i3, false, 5, null);
                }
                bArr2 = bArr;
            }
            bArr2[i3] = (byte) str.charAt(i2);
            i3++;
            i2++;
            bArr = bArr2;
        }
    }

    public static final Uri toUri(String str) {
        return toUri$default(str, null, 1, null);
    }

    public static final Uri toUri(String str, String str2) {
        String str3;
        String str4;
        if (Intrinsics.areEqual(str2, "/")) {
            str3 = str;
            str4 = str2;
        } else {
            str3 = str;
            str4 = str2;
            str = StringsKt__StringsJVMKt.replace$default(str3, str4, "/", false, 4, (Object) null);
        }
        return parseUri(str, str3, str4);
    }

    public static /* synthetic */ Uri toUri$default(String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str2 = Path.DIRECTORY_SEPARATOR;
        }
        return toUri(str, str2);
    }
}
