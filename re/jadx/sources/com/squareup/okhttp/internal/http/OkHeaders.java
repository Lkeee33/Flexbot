package com.squareup.okhttp.internal.http;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.CookieAuthenticationInterceptorKt;
import com.amplifyframework.core.model.ModelIdentifier;
import com.squareup.okhttp.Authenticator;
import com.squareup.okhttp.Challenge;
import com.squareup.okhttp.Credentials;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.internal.Platform;
import com.squareup.okhttp.internal.Util;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import org.apache.commons.math3.geometry.VectorFormat;
import org.apache.http.protocol.HTTP;

/* JADX INFO: loaded from: classes19.dex */
public final class OkHeaders {
    private static final Comparator<String> FIELD_NAME_COMPARATOR = new Comparator<String>() { // from class: com.squareup.okhttp.internal.http.OkHeaders.1
        @Override // java.util.Comparator
        public final int compare(String str, String str2) {
            String str3 = str;
            String str4 = str2;
            if (str3 == str4) {
                return 0;
            }
            if (str3 == null) {
                return -1;
            }
            if (str4 == null) {
                return 1;
            }
            return String.CASE_INSENSITIVE_ORDER.compare(str3, str4);
        }
    };
    static final String PREFIX;
    public static final String RECEIVED_MILLIS;
    public static final String SELECTED_PROTOCOL;
    public static final String SENT_MILLIS;

    static {
        Platform.get().getClass();
        PREFIX = "OkHttp";
        SENT_MILLIS = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("OkHttp", "-Sent-Millis");
        RECEIVED_MILLIS = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("OkHttp", "-Received-Millis");
        SELECTED_PROTOCOL = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("OkHttp", "-Selected-Protocol");
    }

    private OkHeaders() {
    }

    public static void addCookies(Request.Builder builder, Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (CookieAuthenticationInterceptorKt.HEADER_COOKIE.equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                if (!entry.getValue().isEmpty()) {
                    builder.headers.add(key, buildCookieHeader(entry.getValue()));
                }
            }
        }
    }

    private static String buildCookieHeader(List<String> list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                sb.append(VectorFormat.DEFAULT_SEPARATOR);
            }
            sb.append(list.get(i2));
        }
        return sb.toString();
    }

    public static long contentLength(Headers headers) {
        return stringToLong(headers.get("Content-Length"));
    }

    public static long contentLength(Request request) {
        return contentLength(request.headers);
    }

    public static long contentLength(Response response) {
        return contentLength(response.headers);
    }

    public static boolean hasVaryAll(Response response) {
        return varyFields(response).contains("*");
    }

    public static boolean isEndToEnd(String str) {
        return ("Connection".equalsIgnoreCase(str) || HTTP.CONN_KEEP_ALIVE.equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HTTP.TRANSFER_ENCODING.equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static List<Challenge> parseChallenges(Headers headers, String str) {
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (str.equalsIgnoreCase(headers.name(i2))) {
                String strValue = headers.value(i2);
                int i3 = 0;
                while (i3 < strValue.length()) {
                    int iSkipUntil = HeaderParser.skipUntil(strValue, i3, " ");
                    String strTrim = strValue.substring(i3, iSkipUntil).trim();
                    int iSkipWhitespace = HeaderParser.skipWhitespace(strValue, iSkipUntil);
                    if (!strValue.regionMatches(true, iSkipWhitespace, "realm=\"", 0, 7)) {
                        break;
                    }
                    int i4 = iSkipWhitespace + 7;
                    int iSkipUntil2 = HeaderParser.skipUntil(strValue, i4, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                    String strSubstring = strValue.substring(i4, iSkipUntil2);
                    int iSkipWhitespace2 = HeaderParser.skipWhitespace(strValue, HeaderParser.skipUntil(strValue, iSkipUntil2 + 1, ",") + 1);
                    arrayList.add(new Challenge(strTrim, strSubstring));
                    i3 = iSkipWhitespace2;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0107 A[SYNTHETIC] */
    public static Request processAuthHeader(Authenticator authenticator, Response response, Proxy proxy) throws IOException {
        List<Challenge> challenges;
        URL url;
        int size;
        Challenge challenge;
        InetAddress byName;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        List<Challenge> challenges2;
        URL url2;
        int size2;
        Challenge challenge2;
        InetAddress byName2;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication2;
        int i2 = response.code;
        Headers headers = response.headers;
        int i3 = response.code;
        Request request = response.request;
        String str = "Proxy-Authenticate";
        int i4 = 0;
        if (i2 != 407) {
            ((AuthenticatorAdapter) authenticator).getClass();
            if (i3 != 401) {
                if (i3 != 407) {
                    challenges = Collections.EMPTY_LIST;
                }
                url = request.url();
                size = challenges.size();
                while (i4 < size) {
                    challenge = challenges.get(i4);
                    if (!"Basic".equalsIgnoreCase(challenge.scheme)) {
                        String host = url.getHost();
                        if (proxy != null || proxy.type() == Proxy.Type.DIRECT) {
                            byName = InetAddress.getByName(url.getHost());
                        } else {
                            byName = ((InetSocketAddress) proxy.address()).getAddress();
                        }
                        passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(host, byName, url.getPort(), url.getProtocol(), challenge.realm, challenge.scheme, url, java.net.Authenticator.RequestorType.SERVER);
                        if (passwordAuthenticationRequestPasswordAuthentication == null) {
                            String strBasic = Credentials.basic(passwordAuthenticationRequestPasswordAuthentication.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()));
                            Request.Builder builderNewBuilder = request.newBuilder();
                            builderNewBuilder.headers.set("Authorization", strBasic);
                            return builderNewBuilder.build();
                        }
                    }
                    i4++;
                }
                return null;
            }
            str = "WWW-Authenticate";
            challenges = parseChallenges(headers, str);
            url = request.url();
            size = challenges.size();
            while (i4 < size) {
                challenge = challenges.get(i4);
                if (!"Basic".equalsIgnoreCase(challenge.scheme)) {
                    String host2 = url.getHost();
                    if (proxy != null) {
                        byName = InetAddress.getByName(url.getHost());
                    } else {
                        byName = InetAddress.getByName(url.getHost());
                    }
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(host2, byName, url.getPort(), url.getProtocol(), challenge.realm, challenge.scheme, url, java.net.Authenticator.RequestorType.SERVER);
                    if (passwordAuthenticationRequestPasswordAuthentication == null) {
                        String strBasic2 = Credentials.basic(passwordAuthenticationRequestPasswordAuthentication.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()));
                        Request.Builder builderNewBuilder2 = request.newBuilder();
                        builderNewBuilder2.headers.set("Authorization", strBasic2);
                        return builderNewBuilder2.build();
                    }
                }
                i4++;
            }
            return null;
        }
        ((AuthenticatorAdapter) authenticator).getClass();
        if (i3 != 401) {
            if (i3 != 407) {
                challenges2 = Collections.EMPTY_LIST;
            }
            url2 = request.url();
            size2 = challenges2.size();
            while (i4 < size2) {
                challenge2 = challenges2.get(i4);
                if (!"Basic".equalsIgnoreCase(challenge2.scheme)) {
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                    String hostName = inetSocketAddress.getHostName();
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        byName2 = ((InetSocketAddress) proxy.address()).getAddress();
                    } else {
                        byName2 = InetAddress.getByName(url2.getHost());
                    }
                    passwordAuthenticationRequestPasswordAuthentication2 = java.net.Authenticator.requestPasswordAuthentication(hostName, byName2, inetSocketAddress.getPort(), url2.getProtocol(), challenge2.realm, challenge2.scheme, url2, java.net.Authenticator.RequestorType.PROXY);
                    if (passwordAuthenticationRequestPasswordAuthentication2 == null) {
                        String strBasic3 = Credentials.basic(passwordAuthenticationRequestPasswordAuthentication2.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication2.getPassword()));
                        Request.Builder builderNewBuilder3 = request.newBuilder();
                        builderNewBuilder3.headers.set("Proxy-Authorization", strBasic3);
                        return builderNewBuilder3.build();
                    }
                }
                i4++;
            }
            return null;
        }
        str = "WWW-Authenticate";
        challenges2 = parseChallenges(headers, str);
        url2 = request.url();
        size2 = challenges2.size();
        while (i4 < size2) {
            challenge2 = challenges2.get(i4);
            if (!"Basic".equalsIgnoreCase(challenge2.scheme)) {
                InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
                String hostName2 = inetSocketAddress2.getHostName();
                if (proxy.type() != Proxy.Type.DIRECT) {
                    byName2 = ((InetSocketAddress) proxy.address()).getAddress();
                } else {
                    byName2 = InetAddress.getByName(url2.getHost());
                }
                passwordAuthenticationRequestPasswordAuthentication2 = java.net.Authenticator.requestPasswordAuthentication(hostName2, byName2, inetSocketAddress2.getPort(), url2.getProtocol(), challenge2.realm, challenge2.scheme, url2, java.net.Authenticator.RequestorType.PROXY);
                if (passwordAuthenticationRequestPasswordAuthentication2 == null) {
                    String strBasic4 = Credentials.basic(passwordAuthenticationRequestPasswordAuthentication2.getUserName(), new String(passwordAuthenticationRequestPasswordAuthentication2.getPassword()));
                    Request.Builder builderNewBuilder4 = request.newBuilder();
                    builderNewBuilder4.headers.set("Proxy-Authorization", strBasic4);
                    return builderNewBuilder4.build();
                }
            }
            i4++;
        }
        return null;
    }

    private static long stringToLong(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Map<String, List<String>> toMultimap(Headers headers, String str) {
        TreeMap treeMap = new TreeMap(FIELD_NAME_COMPARATOR);
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strName = headers.name(i2);
            String strValue = headers.value(i2);
            ArrayList arrayList = new ArrayList();
            List list = (List) treeMap.get(strName);
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.add(strValue);
            treeMap.put(strName, Collections.unmodifiableList(arrayList));
        }
        if (str != null) {
            treeMap.put(null, Collections.unmodifiableList(Collections.singletonList(str)));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    private static Set<String> varyFields(Response response) {
        Set<String> treeSet = Collections.EMPTY_SET;
        Headers headers = response.headers;
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            if ("Vary".equalsIgnoreCase(headers.name(i2))) {
                String strValue = headers.value(i2);
                if (treeSet.isEmpty()) {
                    treeSet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strValue.split(",")) {
                    treeSet.add(str.trim());
                }
            }
        }
        return treeSet;
    }

    public static Headers varyHeaders(Response response) {
        Set<String> setVaryFields = varyFields(response);
        if (setVaryFields.isEmpty()) {
            return new Headers(new Headers.Builder());
        }
        Headers headers = response.networkResponse.request.headers;
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strName = headers.name(i2);
            if (setVaryFields.contains(strName)) {
                builder.add(strName, headers.value(i2));
            }
        }
        return new Headers(builder);
    }

    public static boolean varyMatches(Response response, Headers headers, Request request) {
        for (String str : varyFields(response)) {
            if (!Util.equal(headers.values(str), request.headers.values(str))) {
                return false;
            }
        }
        return true;
    }
}
