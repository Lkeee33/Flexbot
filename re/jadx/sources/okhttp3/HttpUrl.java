package okhttp3;

import androidx.autofill.HintConstants;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda3;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.facebook.common.util.UriUtil;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okio.Buffer;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: HttpUrl.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class HttpUrl {
    public static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
    public static final String FRAGMENT_ENCODE_SET = "";
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";
    public static final String QUERY_ENCODE_SET = " \"'<>#";
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    public final String fragment;
    public final String host;
    public final boolean isHttps;
    public final String password;
    public final ArrayList pathSegments;
    public final int port;
    public final List<String> queryNamesAndValues;
    public final String scheme;
    public final String url;
    public final String username;
    public static final Companion Companion = new Companion(0);
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: compiled from: HttpUrl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/HttpUrl$Builder;", "", "<init>", "()V", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(0);
        public static final String INVALID_HOST = "Invalid URL host";
        public String encodedFragment;
        public final ArrayList encodedPathSegments;
        public ArrayList encodedQueryNamesAndValues;
        public String host;
        public String scheme;
        public String encodedUsername = "";
        public String encodedPassword = "";
        public int port = -1;

        /* JADX INFO: compiled from: HttpUrl.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/HttpUrl$Builder$Companion;", "", "<init>", "()V", "", "INVALID_HOST", "Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i2) {
                this();
            }

            public static final int access$parsePort(Companion companion, String str, int i2, int i3) {
                companion.getClass();
                try {
                    int i4 = Integer.parseInt(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i2, i3, "", false, false, false, false, null, 248, null));
                    if (1 <= i4 && 65535 >= i4) {
                        return i4;
                    }
                    return -1;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            public static final int access$portColonOffset(Companion companion, String str, int i2, int i3) {
                companion.getClass();
                while (i2 < i3) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == ':') {
                        return i2;
                    }
                    if (cCharAt == '[') {
                        do {
                            i2++;
                            if (i2 >= i3) {
                                break;
                            }
                        } while (str.charAt(i2) != ']');
                    }
                    i2++;
                }
                return i3;
            }

            public static final int access$schemeDelimiterOffset(Companion companion, String str, int i2, int i3) {
                companion.getClass();
                if (i3 - i2 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i2);
                if ((Intrinsics.compare((int) cCharAt, 97) < 0 || Intrinsics.compare((int) cCharAt, 122) > 0) && (Intrinsics.compare((int) cCharAt, 65) < 0 || Intrinsics.compare((int) cCharAt, 90) > 0)) {
                    return -1;
                }
                while (true) {
                    i2++;
                    if (i2 >= i3) {
                        return -1;
                    }
                    char cCharAt2 = str.charAt(i2);
                    if ('a' > cCharAt2 || 'z' < cCharAt2) {
                        if ('A' > cCharAt2 || 'Z' < cCharAt2) {
                            if ('0' > cCharAt2 || '9' < cCharAt2) {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i2;
                                    }
                                    return -1;
                                }
                            }
                        }
                    }
                }
            }

            public static final int access$slashCount(Companion companion, String str, int i2, int i3) {
                companion.getClass();
                int i4 = 0;
                while (i2 < i3) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i4++;
                    i2++;
                }
                return i4;
            }
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.encodedPathSegments = arrayList;
            arrayList.add("");
        }

        public final void addPathSegments(String pathSegments) throws EOFException {
            Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
            int i2 = 0;
            while (true) {
                int iDelimiterOffset = Util.delimiterOffset(pathSegments, "/\\", i2, pathSegments.length());
                Builder builder = this;
                String str = pathSegments;
                builder.push(i2, str, iDelimiterOffset, iDelimiterOffset < pathSegments.length(), false);
                i2 = iDelimiterOffset + 1;
                if (i2 > str.length()) {
                    return;
                }
                this = builder;
                pathSegments = str;
            }
        }

        public final void addQueryParameter(String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            ArrayList arrayList = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(arrayList);
            Companion companion = HttpUrl.Companion;
            arrayList.add(Companion.canonicalize$okhttp$default(companion, name, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
            ArrayList arrayList2 = this.encodedQueryNamesAndValues;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(str != null ? Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null) : null);
        }

        public final HttpUrl build() {
            ArrayList arrayList;
            String str = this.scheme;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            Companion companion = HttpUrl.Companion;
            String strPercentDecode$okhttp$default = Companion.percentDecode$okhttp$default(companion, this.encodedUsername, 0, 0, false, 7, null);
            String strPercentDecode$okhttp$default2 = Companion.percentDecode$okhttp$default(companion, this.encodedPassword, 0, 0, false, 7, null);
            String str2 = this.host;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iDefaultPort = this.port;
            if (iDefaultPort == -1) {
                String str3 = this.scheme;
                Intrinsics.checkNotNull(str3);
                companion.getClass();
                iDefaultPort = Companion.defaultPort(str3);
            }
            ArrayList arrayList2 = this.encodedPathSegments;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(Companion.percentDecode$okhttp$default(HttpUrl.Companion, (String) it.next(), 0, 0, false, 7, null));
            }
            ArrayList<String> arrayList4 = this.encodedQueryNamesAndValues;
            if (arrayList4 != null) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                for (String str4 : arrayList4) {
                    arrayList5.add(str4 != null ? Companion.percentDecode$okhttp$default(HttpUrl.Companion, str4, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList5;
            } else {
                arrayList = null;
            }
            String str5 = this.encodedFragment;
            return new HttpUrl(str, strPercentDecode$okhttp$default, strPercentDecode$okhttp$default2, str2, iDefaultPort, arrayList3, arrayList, str5 != null ? Companion.percentDecode$okhttp$default(HttpUrl.Companion, str5, 0, 0, false, 7, null) : null, toString());
        }

        public final void encodedQuery(String str) {
            ArrayList queryNamesAndValues$okhttp;
            Companion companion;
            String strCanonicalize$okhttp$default;
            if (str == null || (strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default((companion = HttpUrl.Companion), str, 0, 0, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 211, null)) == null) {
                queryNamesAndValues$okhttp = null;
            } else {
                companion.getClass();
                queryNamesAndValues$okhttp = Companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
            }
            this.encodedQueryNamesAndValues = queryNamesAndValues$okhttp;
        }

        public final void host(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String canonicalHost = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, host, 0, 0, false, 7, null));
            if (canonicalHost == null) {
                throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("unexpected host: ", host));
            }
            this.host = canonicalHost;
        }

        public final void parse$okhttp(HttpUrl httpUrl, String str) throws EOFException {
            int iDelimiterOffset;
            ArrayList arrayList;
            int i2;
            boolean z2;
            ArrayList arrayList2;
            int i3;
            int i4;
            boolean z3;
            int i5;
            boolean z4;
            String str2;
            char c2;
            Builder builder = this;
            String input = str;
            Intrinsics.checkNotNullParameter(input, "input");
            int iIndexOfFirstNonAsciiWhitespace$default = Util.indexOfFirstNonAsciiWhitespace$default(input, 0, 0, 3, null);
            int iIndexOfLastNonAsciiWhitespace$default = Util.indexOfLastNonAsciiWhitespace$default(input, iIndexOfFirstNonAsciiWhitespace$default, 0, 2, null);
            Companion companion = INSTANCE;
            int iAccess$schemeDelimiterOffset = Companion.access$schemeDelimiterOffset(companion, input, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
            String str3 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            int i6 = -1;
            if (iAccess$schemeDelimiterOffset != -1) {
                if (StringsKt__StringsJVMKt.startsWith(input, "https:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                    builder.scheme = "https";
                    iIndexOfFirstNonAsciiWhitespace$default += 6;
                } else {
                    if (!StringsKt__StringsJVMKt.startsWith(input, "http:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                        StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input.substring(0, iAccess$schemeDelimiterOffset);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("'");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    builder.scheme = UriUtil.HTTP_SCHEME;
                    iIndexOfFirstNonAsciiWhitespace$default += 5;
                }
            } else {
                if (httpUrl == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                builder.scheme = httpUrl.scheme;
            }
            int iAccess$slashCount = Companion.access$slashCount(companion, input, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
            int i7 = 63;
            int i8 = 92;
            int i9 = 47;
            ArrayList arrayList3 = builder.encodedPathSegments;
            int i10 = 35;
            if (iAccess$slashCount >= 2 || httpUrl == null || !Intrinsics.areEqual(httpUrl.scheme, builder.scheme)) {
                int i11 = iIndexOfFirstNonAsciiWhitespace$default + iAccess$slashCount;
                boolean z5 = false;
                boolean z6 = false;
                while (true) {
                    iDelimiterOffset = Util.delimiterOffset(input, "@/\\?#", i11, iIndexOfLastNonAsciiWhitespace$default);
                    int iCharAt = iDelimiterOffset != iIndexOfLastNonAsciiWhitespace$default ? input.charAt(iDelimiterOffset) : i6;
                    if (iCharAt == i6 || iCharAt == i10 || iCharAt == i9 || iCharAt == i8 || iCharAt == i7) {
                        break;
                    }
                    if (iCharAt != 64) {
                        arrayList2 = arrayList3;
                        iIndexOfLastNonAsciiWhitespace$default = iIndexOfLastNonAsciiWhitespace$default;
                        str3 = str3;
                        i3 = i6;
                    } else {
                        if (z5) {
                            arrayList2 = arrayList3;
                            i3 = i6;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(builder.encodedPassword);
                            sb2.append("%40");
                            input = str;
                            i4 = iDelimiterOffset;
                            sb2.append(Companion.canonicalize$okhttp$default(HttpUrl.Companion, input, i11, iDelimiterOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            builder.encodedPassword = sb2.toString();
                            z3 = z6;
                        } else {
                            int iDelimiterOffset2 = Util.delimiterOffset(input, AbstractJsonLexerKt.COLON, i11, iDelimiterOffset);
                            Companion companion2 = HttpUrl.Companion;
                            arrayList2 = arrayList3;
                            i3 = i6;
                            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion2, input, i11, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z6) {
                                strCanonicalize$okhttp$default = MetricSchema$$ExternalSyntheticOutline1.m(new StringBuilder(), builder.encodedUsername, "%40", strCanonicalize$okhttp$default);
                            }
                            builder.encodedUsername = strCanonicalize$okhttp$default;
                            if (iDelimiterOffset2 != iDelimiterOffset) {
                                i5 = iDelimiterOffset;
                                builder.encodedPassword = Companion.canonicalize$okhttp$default(companion2, str, iDelimiterOffset2 + 1, i5, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z4 = true;
                            } else {
                                i5 = iDelimiterOffset;
                                z4 = z5;
                            }
                            input = str;
                            i4 = i5;
                            z5 = z4;
                            z3 = true;
                        }
                        i11 = i4 + 1;
                        z6 = z3;
                    }
                    arrayList3 = arrayList2;
                    i6 = i3;
                    iIndexOfLastNonAsciiWhitespace$default = iIndexOfLastNonAsciiWhitespace$default;
                    str3 = str3;
                    i7 = 63;
                    i8 = 92;
                    i9 = 47;
                    i10 = 35;
                }
                arrayList = arrayList3;
                i2 = iIndexOfLastNonAsciiWhitespace$default;
                String str4 = str3;
                z2 = true;
                int i12 = i6;
                Companion companion3 = INSTANCE;
                int iAccess$portColonOffset = Companion.access$portColonOffset(companion3, input, i11, iDelimiterOffset);
                int i13 = iAccess$portColonOffset + 1;
                if (i13 < iDelimiterOffset) {
                    builder.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, input, i11, iAccess$portColonOffset, false, 4, null));
                    int iAccess$parsePort = Companion.access$parsePort(companion3, input, i13, iDelimiterOffset);
                    builder.port = iAccess$parsePort;
                    if (iAccess$parsePort == i12) {
                        StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i13, iDelimiterOffset);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, str4);
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    Companion companion4 = HttpUrl.Companion;
                    builder.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(companion4, input, i11, iAccess$portColonOffset, false, 4, null));
                    String str5 = builder.scheme;
                    Intrinsics.checkNotNull(str5);
                    companion4.getClass();
                    builder.port = Companion.defaultPort(str5);
                }
                if (builder.host == null) {
                    StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i11, iAccess$portColonOffset);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, str4);
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iIndexOfFirstNonAsciiWhitespace$default = iDelimiterOffset;
            } else {
                builder.encodedUsername = httpUrl.encodedUsername();
                builder.encodedPassword = httpUrl.encodedPassword();
                builder.host = httpUrl.host;
                builder.port = httpUrl.port;
                arrayList3.clear();
                arrayList3.addAll(httpUrl.encodedPathSegments());
                if (iIndexOfFirstNonAsciiWhitespace$default == iIndexOfLastNonAsciiWhitespace$default || input.charAt(iIndexOfFirstNonAsciiWhitespace$default) == '#') {
                    builder.encodedQuery(httpUrl.encodedQuery());
                }
                arrayList = arrayList3;
                i2 = iIndexOfLastNonAsciiWhitespace$default;
                z2 = true;
            }
            int i14 = i2;
            int iDelimiterOffset3 = Util.delimiterOffset(input, "?#", iIndexOfFirstNonAsciiWhitespace$default, i14);
            if (iIndexOfFirstNonAsciiWhitespace$default != iDelimiterOffset3) {
                char cCharAt = input.charAt(iIndexOfFirstNonAsciiWhitespace$default);
                if (cCharAt == '/' || cCharAt == '\\') {
                    ArrayList arrayList4 = arrayList;
                    arrayList4.clear();
                    arrayList4.add("");
                    iIndexOfFirstNonAsciiWhitespace$default++;
                } else {
                    arrayList.set(arrayList.size() - 1, "");
                }
                int i15 = iIndexOfFirstNonAsciiWhitespace$default;
                while (i15 < iDelimiterOffset3) {
                    int iDelimiterOffset4 = Util.delimiterOffset(input, "/\\", i15, iDelimiterOffset3);
                    boolean z7 = iDelimiterOffset4 < iDelimiterOffset3 ? z2 : false;
                    builder.push(i15, input, iDelimiterOffset4, z7, true);
                    Builder builder2 = builder;
                    if (z7) {
                        iDelimiterOffset4++;
                    }
                    i15 = iDelimiterOffset4;
                    builder = builder2;
                }
            }
            Builder builder3 = builder;
            if (iDelimiterOffset3 >= i14 || input.charAt(iDelimiterOffset3) != '?') {
                str2 = input;
                c2 = '#';
            } else {
                c2 = '#';
                int iDelimiterOffset5 = Util.delimiterOffset(input, '#', iDelimiterOffset3, i14);
                Companion companion5 = HttpUrl.Companion;
                str2 = str;
                String strCanonicalize$okhttp$default2 = Companion.canonicalize$okhttp$default(companion5, str2, iDelimiterOffset3 + 1, iDelimiterOffset5, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 208, null);
                companion5.getClass();
                builder3.encodedQueryNamesAndValues = Companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default2);
                iDelimiterOffset3 = iDelimiterOffset5;
            }
            if (iDelimiterOffset3 >= i14 || str2.charAt(iDelimiterOffset3) != c2) {
                return;
            }
            builder3.encodedFragment = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str2, iDelimiterOffset3 + 1, i14, "", true, false, false, true, null, 176, null);
        }

        public final void port(int i2) {
            if (1 > i2 || 65535 < i2) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "unexpected port: ").toString());
            }
            this.port = i2;
        }

        public final void push(int i2, String str, int i3, boolean z2, boolean z3) throws EOFException {
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i2, i3, HttpUrl.PATH_SEGMENT_ENCODE_SET, z3, false, false, false, null, 240, null);
            if (Intrinsics.areEqual(strCanonicalize$okhttp$default, InstructionFileId.DOT) || StringsKt__StringsJVMKt.equals(strCanonicalize$okhttp$default, "%2e", true)) {
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual(strCanonicalize$okhttp$default, "..");
            ArrayList arrayList = this.encodedPathSegments;
            if (zAreEqual || StringsKt__StringsJVMKt.equals(strCanonicalize$okhttp$default, "%2e.", true) || StringsKt__StringsJVMKt.equals(strCanonicalize$okhttp$default, ".%2e", true) || StringsKt__StringsJVMKt.equals(strCanonicalize$okhttp$default, "%2e%2e", true)) {
                if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                    arrayList.add("");
                    return;
                } else {
                    arrayList.set(arrayList.size() - 1, "");
                    return;
                }
            }
            if (((CharSequence) Transition$$ExternalSyntheticLambda3.m(1, arrayList)).length() == 0) {
                arrayList.set(arrayList.size() - 1, strCanonicalize$okhttp$default);
            } else {
                arrayList.add(strCanonicalize$okhttp$default);
            }
            if (z2) {
                arrayList.add("");
            }
        }

        public final void scheme(String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (StringsKt__StringsJVMKt.equals(scheme, UriUtil.HTTP_SCHEME, true)) {
                this.scheme = UriUtil.HTTP_SCHEME;
            } else {
                if (!StringsKt__StringsJVMKt.equals(scheme, "https", true)) {
                    throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("unexpected scheme: ", scheme));
                }
                this.scheme = "https";
            }
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0095  */
        public final String toString() {
            StringBuilder out = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                out.append(str);
                out.append("://");
            } else {
                out.append("//");
            }
            if (this.encodedUsername.length() > 0 || this.encodedPassword.length() > 0) {
                out.append(this.encodedUsername);
                if (this.encodedPassword.length() > 0) {
                    out.append(AbstractJsonLexerKt.COLON);
                    out.append(this.encodedPassword);
                }
                out.append('@');
            }
            String str2 = this.host;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsKt.contains$default((CharSequence) str2, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                    out.append(AbstractJsonLexerKt.BEGIN_LIST);
                    out.append(this.host);
                    out.append(AbstractJsonLexerKt.END_LIST);
                } else {
                    out.append(this.host);
                }
            }
            int iDefaultPort = this.port;
            if (iDefaultPort != -1 || this.scheme != null) {
                if (iDefaultPort == -1) {
                    Companion companion = HttpUrl.Companion;
                    String str3 = this.scheme;
                    Intrinsics.checkNotNull(str3);
                    companion.getClass();
                    iDefaultPort = Companion.defaultPort(str3);
                }
                String str4 = this.scheme;
                if (str4 != null) {
                    Companion companion2 = HttpUrl.Companion;
                    Intrinsics.checkNotNull(str4);
                    companion2.getClass();
                    if (iDefaultPort != Companion.defaultPort(str4)) {
                        out.append(AbstractJsonLexerKt.COLON);
                        out.append(iDefaultPort);
                    }
                } else {
                    out.append(AbstractJsonLexerKt.COLON);
                    out.append(iDefaultPort);
                }
            }
            HttpUrl.Companion.getClass();
            ArrayList toPathString = this.encodedPathSegments;
            Intrinsics.checkNotNullParameter(toPathString, "$this$toPathString");
            Intrinsics.checkNotNullParameter(out, "out");
            int size = toPathString.size();
            for (int i2 = 0; i2 < size; i2++) {
                out.append('/');
                out.append((String) toPathString.get(i2));
            }
            if (this.encodedQueryNamesAndValues != null) {
                out.append('?');
                Companion companion3 = HttpUrl.Companion;
                ArrayList arrayList = this.encodedQueryNamesAndValues;
                Intrinsics.checkNotNull(arrayList);
                companion3.getClass();
                Companion.toQueryString$okhttp(out, arrayList);
            }
            if (this.encodedFragment != null) {
                out.append('#');
                out.append(this.encodedFragment);
            }
            String string = out.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: HttpUrl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Lokhttp3/HttpUrl$Companion;", "", "<init>", "()V", "", "FORM_ENCODE_SET", "Ljava/lang/String;", "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "", "HEX_DIGITS", "[C", "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "QUERY_COMPONENT_REENCODE_SET", "QUERY_ENCODE_SET", "USERNAME_ENCODE_SET", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static String canonicalize$okhttp$default(Companion companion, String canonicalize, int i2, int i3, String encodeSet, boolean z2, boolean z3, boolean z4, boolean z5, Charset charset, int i4, Object obj) throws EOFException {
            int i5 = (i4 & 1) != 0 ? 0 : i2;
            int length = (i4 & 2) != 0 ? canonicalize.length() : i3;
            boolean z6 = (i4 & 8) != 0 ? false : z2;
            boolean z7 = (i4 & 16) != 0 ? false : z3;
            boolean z8 = (i4 & 32) != 0 ? false : z4;
            boolean z9 = (i4 & 64) != 0 ? false : z5;
            int i6 = 128;
            Object obj2 = null;
            Charset charset2 = (i4 & 128) != 0 ? null : charset;
            companion.getClass();
            Intrinsics.checkNotNullParameter(canonicalize, "$this$canonicalize");
            Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
            int iCharCount = i5;
            while (iCharCount < length) {
                int iCodePointAt = canonicalize.codePointAt(iCharCount);
                int i7 = 32;
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= i6 && !z9) || StringsKt__StringsKt.contains$default((CharSequence) encodeSet, (char) iCodePointAt, false, 2, (Object) null) || ((iCodePointAt == 37 && (!z6 || (z7 && !isPercentEncoded(iCharCount, length, canonicalize)))) || (iCodePointAt == 43 && z8)))) {
                    Buffer buffer = new Buffer();
                    buffer.m23048writeUtf8(i5, iCharCount, canonicalize);
                    Buffer buffer2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = canonicalize.codePointAt(iCharCount);
                        if (!z6 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 == 43 && z8) {
                                buffer.m23049writeUtf8(z6 ? "+" : "%2B");
                            } else {
                                if (iCodePointAt2 >= i7 && iCodePointAt2 != 127 && (iCodePointAt2 < 128 || z9)) {
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) encodeSet, (char) iCodePointAt2, false, 2, obj2) && (iCodePointAt2 != 37 || (z6 && (!z7 || isPercentEncoded(iCharCount, length, canonicalize))))) {
                                        buffer.writeUtf8CodePoint(iCodePointAt2);
                                    }
                                }
                                if (buffer2 == null) {
                                    buffer2 = new Buffer();
                                }
                                if (charset2 == null || Intrinsics.areEqual(charset2, StandardCharsets.UTF_8)) {
                                    buffer2.writeUtf8CodePoint(iCodePointAt2);
                                } else {
                                    buffer2.writeString(canonicalize, iCharCount, Character.charCount(iCodePointAt2) + iCharCount, charset2);
                                }
                                while (!buffer2.exhausted()) {
                                    byte b2 = buffer2.readByte();
                                    buffer.m23043writeByte(37);
                                    buffer.m23043writeByte((int) HttpUrl.HEX_DIGITS[((b2 & 255) >> 4) & 15]);
                                    buffer.m23043writeByte((int) HttpUrl.HEX_DIGITS[b2 & 15]);
                                }
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        obj2 = null;
                        i7 = 32;
                    }
                    return buffer.readUtf8();
                }
                iCharCount += Character.charCount(iCodePointAt);
                i6 = 128;
            }
            String strSubstring = canonicalize.substring(i5, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        @JvmStatic
        public static int defaultPort(String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            int iHashCode = scheme.hashCode();
            if (iHashCode != 3213448) {
                return (iHashCode == 99617003 && scheme.equals("https")) ? 443 : -1;
            }
            return scheme.equals(UriUtil.HTTP_SCHEME) ? 80 : -1;
        }

        @JvmStatic
        public static HttpUrl get(String toHttpUrl) throws EOFException {
            Intrinsics.checkNotNullParameter(toHttpUrl, "$this$toHttpUrl");
            Builder builder = new Builder();
            builder.parse$okhttp(null, toHttpUrl);
            return builder.build();
        }

        public static boolean isPercentEncoded(int i2, int i3, String str) {
            int i4 = i2 + 2;
            return i4 < i3 && str.charAt(i2) == '%' && Util.parseHexDigit(str.charAt(i2 + 1)) != -1 && Util.parseHexDigit(str.charAt(i4)) != -1;
        }

        @JvmStatic
        public static HttpUrl parse(String toHttpUrlOrNull) {
            Intrinsics.checkNotNullParameter(toHttpUrlOrNull, "$this$toHttpUrlOrNull");
            try {
                return get(toHttpUrlOrNull);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public static String percentDecode$okhttp$default(Companion companion, String percentDecode, int i2, int i3, boolean z2, int i4, Object obj) {
            int i5;
            if ((i4 & 1) != 0) {
                i2 = 0;
            }
            if ((i4 & 2) != 0) {
                i3 = percentDecode.length();
            }
            if ((i4 & 4) != 0) {
                z2 = false;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(percentDecode, "$this$percentDecode");
            int iCharCount = i2;
            while (iCharCount < i3) {
                char cCharAt = percentDecode.charAt(iCharCount);
                if (cCharAt == '%' || (cCharAt == '+' && z2)) {
                    Buffer buffer = new Buffer();
                    buffer.m23048writeUtf8(i2, iCharCount, percentDecode);
                    while (iCharCount < i3) {
                        int iCodePointAt = percentDecode.codePointAt(iCharCount);
                        if (iCodePointAt == 37 && (i5 = iCharCount + 2) < i3) {
                            int hexDigit = Util.parseHexDigit(percentDecode.charAt(iCharCount + 1));
                            int hexDigit2 = Util.parseHexDigit(percentDecode.charAt(i5));
                            if (hexDigit == -1 || hexDigit2 == -1) {
                                buffer.writeUtf8CodePoint(iCodePointAt);
                                iCharCount += Character.charCount(iCodePointAt);
                            } else {
                                buffer.m23043writeByte((hexDigit << 4) + hexDigit2);
                                iCharCount = Character.charCount(iCodePointAt) + i5;
                            }
                        } else if (iCodePointAt == 43 && z2) {
                            buffer.m23043writeByte(32);
                            iCharCount++;
                        } else {
                            buffer.writeUtf8CodePoint(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return buffer.readUtf8();
                }
                iCharCount++;
            }
            String strSubstring = percentDecode.substring(i2, i3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public static ArrayList toQueryNamesAndValues$okhttp(String toQueryNamesAndValues) {
            Intrinsics.checkNotNullParameter(toQueryNamesAndValues, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 <= toQueryNamesAndValues.length()) {
                String str = toQueryNamesAndValues;
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '&', i2, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    iIndexOf$default = str.length();
                }
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, '=', i2, false, 4, (Object) null);
                if (iIndexOf$default2 == -1 || iIndexOf$default2 > iIndexOf$default) {
                    String strSubstring = str.substring(i2, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i2, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iIndexOf$default2 + 1, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i2 = iIndexOf$default + 1;
                toQueryNamesAndValues = str;
            }
            return arrayList;
        }

        public static void toQueryString$okhttp(StringBuilder out, List toQueryString) {
            Intrinsics.checkNotNullParameter(toQueryString, "$this$toQueryString");
            Intrinsics.checkNotNullParameter(out, "out");
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, toQueryString.size()), 2);
            int i2 = intProgressionStep.first;
            int i3 = intProgressionStep.last;
            int i4 = intProgressionStep.step;
            if (i4 >= 0) {
                if (i2 > i3) {
                    return;
                }
            } else if (i2 < i3) {
                return;
            }
            while (true) {
                String str = (String) toQueryString.get(i2);
                String str2 = (String) toQueryString.get(i2 + 1);
                if (i2 > 0) {
                    out.append('&');
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (i2 == i3) {
                    return;
                } else {
                    i2 += i4;
                }
            }
        }
    }

    public HttpUrl(String scheme, String username, String password, String host, int i2, ArrayList pathSegments, ArrayList arrayList, String str, String url) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(url, "url");
        this.scheme = scheme;
        this.username = username;
        this.password = password;
        this.host = host;
        this.port = i2;
        this.pathSegments = pathSegments;
        this.queryNamesAndValues = arrayList;
        this.fragment = str;
        this.url = url;
        this.isHttps = Intrinsics.areEqual(scheme, "https");
    }

    @JvmStatic
    public static final int defaultPort(String str) {
        Companion.getClass();
        return Companion.defaultPort(str);
    }

    @JvmStatic
    public static final HttpUrl get(String str) {
        Companion.getClass();
        return Companion.get(str);
    }

    @JvmStatic
    public static final HttpUrl get(URI toHttpUrlOrNull) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(toHttpUrlOrNull, "$this$toHttpUrlOrNull");
        String string = toHttpUrlOrNull.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString()");
        return Companion.parse(string);
    }

    @JvmStatic
    public static final HttpUrl get(URL toHttpUrlOrNull) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(toHttpUrlOrNull, "$this$toHttpUrlOrNull");
        String string = toHttpUrlOrNull.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString()");
        return Companion.parse(string);
    }

    @JvmStatic
    public static final HttpUrl parse(String str) {
        Companion.getClass();
        return Companion.parse(str);
    }

    public final String encodedPassword() {
        if (this.password.length() == 0) {
            return "";
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) this.url, AbstractJsonLexerKt.COLON, this.scheme.length() + 3, false, 4, (Object) null) + 1;
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) this.url, '@', 0, false, 6, (Object) null);
        String str = this.url;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String encodedPath() {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) this.url, '/', this.scheme.length() + 3, false, 4, (Object) null);
        String str = this.url;
        int iDelimiterOffset = Util.delimiterOffset(str, "?#", iIndexOf$default, str.length());
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iIndexOf$default, iDelimiterOffset);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList encodedPathSegments() {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) this.url, '/', this.scheme.length() + 3, false, 4, (Object) null);
        String str = this.url;
        int iDelimiterOffset = Util.delimiterOffset(str, "?#", iIndexOf$default, str.length());
        ArrayList arrayList = new ArrayList();
        while (iIndexOf$default < iDelimiterOffset) {
            int i2 = iIndexOf$default + 1;
            int iDelimiterOffset2 = Util.delimiterOffset(str, '/', i2, iDelimiterOffset);
            String strSubstring = str.substring(i2, iDelimiterOffset2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iIndexOf$default = iDelimiterOffset2;
        }
        return arrayList;
    }

    public final String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) this.url, '?', 0, false, 6, (Object) null) + 1;
        String str = this.url;
        int iDelimiterOffset = Util.delimiterOffset(str, '#', iIndexOf$default, str.length());
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iIndexOf$default, iDelimiterOffset);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String encodedUsername() {
        if (this.username.length() == 0) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        int iDelimiterOffset = Util.delimiterOffset(str, ":@", length, str.length());
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(length, iDelimiterOffset);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HttpUrl) && Intrinsics.areEqual(((HttpUrl) obj).url, this.url);
    }

    public final int hashCode() {
        return this.url.hashCode();
    }

    public final Builder newBuilder() {
        String strSubstring;
        Builder builder = new Builder();
        String str = this.scheme;
        builder.scheme = str;
        String strEncodedUsername = encodedUsername();
        Intrinsics.checkNotNullParameter(strEncodedUsername, "<set-?>");
        builder.encodedUsername = strEncodedUsername;
        String strEncodedPassword = encodedPassword();
        Intrinsics.checkNotNullParameter(strEncodedPassword, "<set-?>");
        builder.encodedPassword = strEncodedPassword;
        builder.host = this.host;
        Companion.getClass();
        int iDefaultPort = Companion.defaultPort(str);
        int i2 = this.port;
        if (i2 == iDefaultPort) {
            i2 = -1;
        }
        builder.port = i2;
        ArrayList arrayList = builder.encodedPathSegments;
        arrayList.clear();
        arrayList.addAll(encodedPathSegments());
        builder.encodedQuery(encodedQuery());
        if (this.fragment == null) {
            strSubstring = null;
        } else {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) this.url, '#', 0, false, 6, (Object) null) + 1;
            String str2 = this.url;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str2.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
        }
        builder.encodedFragment = strSubstring;
        return builder;
    }

    public final Builder newBuilder(String link) throws EOFException {
        Intrinsics.checkNotNullParameter(link, "link");
        try {
            Builder builder = new Builder();
            builder.parse$okhttp(this, link);
            return builder;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String redact() throws EOFException {
        Builder builderNewBuilder = newBuilder("/...");
        Intrinsics.checkNotNull(builderNewBuilder);
        builderNewBuilder.getClass();
        Intrinsics.checkNotNullParameter("", HintConstants.AUTOFILL_HINT_USERNAME);
        Companion companion = Companion;
        builderNewBuilder.encodedUsername = Companion.canonicalize$okhttp$default(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
        Intrinsics.checkNotNullParameter("", "password");
        builderNewBuilder.encodedPassword = Companion.canonicalize$okhttp$default(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
        return builderNewBuilder.build().url;
    }

    public final HttpUrl resolve(String link) throws EOFException {
        Intrinsics.checkNotNullParameter(link, "link");
        Builder builderNewBuilder = newBuilder(link);
        if (builderNewBuilder != null) {
            return builderNewBuilder.build();
        }
        return null;
    }

    public final String toString() {
        return this.url;
    }

    public final URI uri() {
        Builder builderNewBuilder = newBuilder();
        ArrayList arrayList = builderNewBuilder.encodedPathSegments;
        String str = builderNewBuilder.host;
        builderNewBuilder.host = str != null ? ExternalValue$$ExternalSyntheticOutline0.m("[\"<>^`{|}]", str, "") : null;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.set(i2, Companion.canonicalize$okhttp$default(Companion, (String) arrayList.get(i2), 0, 0, PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, null, 227, null));
        }
        ArrayList arrayList2 = builderNewBuilder.encodedQueryNamesAndValues;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str2 = (String) arrayList2.get(i3);
                arrayList2.set(i3, str2 != null ? Companion.canonicalize$okhttp$default(Companion, str2, 0, 0, QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, null, 195, null) : null);
            }
        }
        String str3 = builderNewBuilder.encodedFragment;
        builderNewBuilder.encodedFragment = str3 != null ? Companion.canonicalize$okhttp$default(Companion, str3, 0, 0, FRAGMENT_ENCODE_SET_URI, true, true, false, true, null, 163, null) : null;
        String string = builderNewBuilder.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e2) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                Intrinsics.checkNotNullExpressionValue(uriCreate, "try {\n        val stripp…e) // Unexpected!\n      }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final URL url() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e2) {
            throw new RuntimeException(e2);
        }
    }
}
