package com.squareup.okhttp.internal.tls;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes19.dex */
public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;
    public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();
    private static final Pattern VERIFY_AS_IP_ADDRESS = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    private OkHostnameVerifier() {
    }

    public static List<String> allSubjectAltNames(X509Certificate x509Certificate) {
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 7);
        List<String> subjectAltNames2 = getSubjectAltNames(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(subjectAltNames2.size() + subjectAltNames.size());
        arrayList.addAll(subjectAltNames);
        arrayList.addAll(subjectAltNames2);
        return arrayList;
    }

    private static List<String> getSubjectAltNames(X509Certificate x509Certificate, int i2) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i2 && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    public static boolean verify(String str, X509Certificate x509Certificate) {
        boolean z2;
        boolean z3;
        String str2;
        char[] cArr;
        char c2;
        int i2;
        char c3;
        boolean z4 = false;
        boolean z5 = true;
        if (verifyAsIpAddress(str)) {
            List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 7);
            int size = subjectAltNames.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (str.equalsIgnoreCase(subjectAltNames.get(i3))) {
                    return true;
                }
            }
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        char c4 = 2;
        List<String> subjectAltNames2 = getSubjectAltNames(x509Certificate, 2);
        int size2 = subjectAltNames2.size();
        int i4 = 0;
        boolean z6 = false;
        while (i4 < size2) {
            if (verifyHostName(lowerCase, subjectAltNames2.get(i4))) {
                return true;
            }
            i4++;
            z6 = true;
        }
        if (!z6) {
            DistinguishedNameParser distinguishedNameParser = new DistinguishedNameParser(x509Certificate.getSubjectX500Principal());
            distinguishedNameParser.pos = 0;
            distinguishedNameParser.beg = 0;
            distinguishedNameParser.end = 0;
            distinguishedNameParser.cur = 0;
            String str3 = distinguishedNameParser.dn;
            distinguishedNameParser.chars = str3.toCharArray();
            String strNextAT = distinguishedNameParser.nextAT();
            String str4 = null;
            if (strNextAT == null) {
                z2 = z4;
            } else {
                while (true) {
                    int i5 = distinguishedNameParser.pos;
                    int i6 = distinguishedNameParser.length;
                    if (i5 == i6) {
                        break;
                    }
                    char c5 = distinguishedNameParser.chars[i5];
                    char c6 = c4;
                    z2 = z4;
                    if (c5 == '\"') {
                        z3 = z5;
                        int i7 = i5 + 1;
                        distinguishedNameParser.pos = i7;
                        distinguishedNameParser.beg = i7;
                        distinguishedNameParser.end = i7;
                        while (true) {
                            int i8 = distinguishedNameParser.pos;
                            if (i8 == i6) {
                                throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                            }
                            char[] cArr2 = distinguishedNameParser.chars;
                            char c7 = cArr2[i8];
                            if (c7 == '\"') {
                                distinguishedNameParser.pos = i8 + 1;
                                while (true) {
                                    int i9 = distinguishedNameParser.pos;
                                    if (i9 >= i6 || distinguishedNameParser.chars[i9] != ' ') {
                                        break;
                                    }
                                    distinguishedNameParser.pos = i9 + 1;
                                }
                                char[] cArr3 = distinguishedNameParser.chars;
                                int i10 = distinguishedNameParser.beg;
                                str2 = new String(cArr3, i10, distinguishedNameParser.end - i10);
                                break;
                            }
                            if (c7 == '\\') {
                                cArr2[distinguishedNameParser.end] = distinguishedNameParser.getEscaped();
                            } else {
                                cArr2[distinguishedNameParser.end] = c7;
                            }
                            distinguishedNameParser.pos++;
                            distinguishedNameParser.end++;
                        }
                    } else if (c5 == '#') {
                        z3 = z5;
                        if (i5 + 4 >= i6) {
                            throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                        }
                        distinguishedNameParser.beg = i5;
                        distinguishedNameParser.pos = i5 + 1;
                        while (true) {
                            int i11 = distinguishedNameParser.pos;
                            if (i11 == i6 || (c2 = (cArr = distinguishedNameParser.chars)[i11]) == '+' || c2 == ',' || c2 == ';') {
                                distinguishedNameParser.end = i11;
                                break;
                            }
                            if (c2 == ' ') {
                                distinguishedNameParser.end = i11;
                                distinguishedNameParser.pos = i11 + 1;
                                while (true) {
                                    int i12 = distinguishedNameParser.pos;
                                    if (i12 >= i6 || distinguishedNameParser.chars[i12] != ' ') {
                                        break;
                                    }
                                    distinguishedNameParser.pos = i12 + 1;
                                }
                            } else {
                                if (c2 >= 'A' && c2 <= 'F') {
                                    cArr[i11] = (char) (c2 + ' ');
                                }
                                distinguishedNameParser.pos = i11 + 1;
                            }
                        }
                        int i13 = distinguishedNameParser.end;
                        int i14 = distinguishedNameParser.beg;
                        int i15 = i13 - i14;
                        if (i15 < 5 || (i15 & 1) == 0) {
                            throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                        }
                        int i16 = i15 / 2;
                        byte[] bArr = new byte[i16];
                        int i17 = i14 + 1;
                        for (?? r12 = z2; r12 < i16; r12++) {
                            bArr[r12] = (byte) distinguishedNameParser.getByte(i17);
                            i17 += 2;
                        }
                        str2 = new String(distinguishedNameParser.chars, distinguishedNameParser.beg, i15);
                    } else if (c5 == '+' || c5 == ',' || c5 == ';') {
                        z3 = z5;
                        str2 = "";
                    } else {
                        distinguishedNameParser.beg = i5;
                        distinguishedNameParser.end = i5;
                        while (true) {
                            int i18 = distinguishedNameParser.pos;
                            if (i18 >= i6) {
                                char[] cArr4 = distinguishedNameParser.chars;
                                int i19 = distinguishedNameParser.beg;
                                str2 = new String(cArr4, i19, distinguishedNameParser.end - i19);
                                z3 = z5;
                            } else {
                                char[] cArr5 = distinguishedNameParser.chars;
                                char c8 = cArr5[i18];
                                if (c8 != ' ') {
                                    if (c8 != ';') {
                                        if (c8 == '\\') {
                                            z3 = z5;
                                            int i20 = distinguishedNameParser.end;
                                            distinguishedNameParser.end = i20 + 1;
                                            cArr5[i20] = distinguishedNameParser.getEscaped();
                                            distinguishedNameParser.pos++;
                                        } else if (c8 != '+' && c8 != ',') {
                                            int i21 = distinguishedNameParser.end;
                                            z3 = z5;
                                            distinguishedNameParser.end = i21 + 1;
                                            cArr5[i21] = c8;
                                            distinguishedNameParser.pos = i18 + 1;
                                        }
                                        z5 = z3;
                                    }
                                    z3 = z5;
                                    int i22 = distinguishedNameParser.beg;
                                    str2 = new String(cArr5, i22, distinguishedNameParser.end - i22);
                                } else {
                                    z3 = z5;
                                    int i23 = distinguishedNameParser.end;
                                    distinguishedNameParser.cur = i23;
                                    distinguishedNameParser.pos = i18 + 1;
                                    distinguishedNameParser.end = i23 + 1;
                                    cArr5[i23] = ' ';
                                    while (true) {
                                        i2 = distinguishedNameParser.pos;
                                        if (i2 >= i6) {
                                            break;
                                        }
                                        char[] cArr6 = distinguishedNameParser.chars;
                                        if (cArr6[i2] != ' ') {
                                            break;
                                        }
                                        int i24 = distinguishedNameParser.end;
                                        distinguishedNameParser.end = i24 + 1;
                                        cArr6[i24] = ' ';
                                        distinguishedNameParser.pos = i2 + 1;
                                    }
                                    if (i2 == i6 || (c3 = distinguishedNameParser.chars[i2]) == ',' || c3 == '+' || c3 == ';') {
                                        char[] cArr7 = distinguishedNameParser.chars;
                                        int i25 = distinguishedNameParser.beg;
                                        str2 = new String(cArr7, i25, distinguishedNameParser.cur - i25);
                                    } else {
                                        z5 = z3;
                                    }
                                }
                            }
                        }
                    }
                    if ("cn".equalsIgnoreCase(strNextAT)) {
                        str4 = str2;
                    } else {
                        int i26 = distinguishedNameParser.pos;
                        if (i26 < i6) {
                            char c9 = distinguishedNameParser.chars[i26];
                            if (c9 != ',' && c9 != ';' && c9 != '+') {
                                throw new IllegalStateException("Malformed DN: ".concat(str3));
                            }
                            distinguishedNameParser.pos = i26 + 1;
                            strNextAT = distinguishedNameParser.nextAT();
                            if (strNextAT == null) {
                                throw new IllegalStateException("Malformed DN: ".concat(str3));
                            }
                            c4 = c6;
                            z4 = z2;
                            z5 = z3;
                        }
                    }
                }
                z2 = z4;
            }
            return str4 != null ? verifyHostName(lowerCase, str4) : z2;
        }
        return false;
    }

    public static boolean verifyAsIpAddress(String str) {
        return VERIFY_AS_IP_ADDRESS.matcher(str).matches();
    }

    public static boolean verifyHostName(String str, String str2) {
        if (str == null || str.length() == 0 || str.startsWith(InstructionFileId.DOT) || str.endsWith("..") || str2 == null || str2.length() == 0 || str2.startsWith(InstructionFileId.DOT) || str2.endsWith("..")) {
            return false;
        }
        if (!str.endsWith(InstructionFileId.DOT)) {
            str = str.concat(InstructionFileId.DOT);
        }
        if (!str2.endsWith(InstructionFileId.DOT)) {
            str2 = str2.concat(InstructionFileId.DOT);
        }
        String lowerCase = str2.toLowerCase(Locale.US);
        if (!lowerCase.contains("*")) {
            return str.equals(lowerCase);
        }
        if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
            return false;
        }
        String strSubstring = lowerCase.substring(1);
        if (!str.endsWith(strSubstring)) {
            return false;
        }
        int length = str.length() - strSubstring.length();
        return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return verify(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
