package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.coral.profiler.ProfilerCategory;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.identity.kcpsdk.common.HttpVerb;
import com.amazon.identity.kcpsdk.common.WebProtocol;
import com.facebook.common.util.UriUtil;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class id {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1934g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1937j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1930c = UriUtil.HTTP_SCHEME;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HttpVerb f1935h = HttpVerb.HttpVerbGet;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f1928a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f1929b = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f1936i = new byte[0];

    public static boolean a(String str) {
        return new id().f(str);
    }

    private boolean f(String str) {
        if (str != null && !str.equals("")) {
            try {
                URI uri = new URI(str);
                this.f1930c = uri.getScheme();
                this.f1931d = uri.getHost();
                int port = uri.getPort();
                if (port != -1) {
                    this.f1932e = Integer.toString(port);
                } else {
                    this.f1932e = null;
                }
                String rawPath = uri.getRawPath();
                this.f1933f = rawPath;
                if (rawPath != null && !"".equals(rawPath) && !this.f1933f.startsWith("/")) {
                    this.f1933f = "/" + this.f1933f;
                }
                this.f1934g = uri.getRawQuery();
                return true;
            } catch (URISyntaxException e2) {
                o7.a("WebRequest", "tryToParseUrl: URL is malformed: " + e2.getMessage());
            }
        }
        return false;
    }

    public final String a(int i2) {
        if (i2 >= 0 && i2 < this.f1929b.size()) {
            return (String) this.f1929b.get(i2);
        }
        o7.a("WebRequest", "getHeader: index is out of range");
        return null;
    }

    public final void a(HttpVerb httpVerb) {
        this.f1935h = httpVerb;
    }

    public final void a(WebProtocol webProtocol) {
        if (webProtocol != null) {
            this.f1930c = webProtocol.getValue();
        } else {
            this.f1930c = null;
        }
    }

    public final void a(String str, String str2) {
        if (str == null || "".equals(str) || str2 == null) {
            o7.a("WebRequest", "addQueryParameter: could not add query parameter because the supplied arguments are invalid (null or empty name or null value).");
            return;
        }
        if (this.f1934g != null) {
            this.f1934g = G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.f1934g, "&");
        } else {
            this.f1934g = "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f1934g);
            sb.append(URLEncoder.encode(str, "UTF-8") + "=" + URLEncoder.encode(str2, "UTF-8"));
            this.f1934g = sb.toString();
        } catch (UnsupportedEncodingException e2) {
            o7.a("WebRequest", "addQueryParameter: Could not add query parameter because of UnsupportedEncodingException: " + e2.getMessage());
        }
    }

    public final void a(boolean z2) {
        this.f1937j = z2;
    }

    public final boolean a() {
        return this.f1937j;
    }

    public final String b(int i2) {
        String strA = a(i2);
        if (strA == null) {
            return null;
        }
        return (String) this.f1928a.get(strA.toLowerCase(Locale.US));
    }

    public final void b(String str) {
        try {
            this.f1936i = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            o7.a("WebRequest", "setBody: UnsupportedEncodingException error: " + e2.getMessage());
        }
    }

    public final void b(String str, String str2) {
        if (str == null || "".equals(str)) {
            o7.d("WebRequest", "setHeader: failed because the given header name was null or empty.");
            return;
        }
        if (str2 == null) {
            this.f1929b.remove(str);
            this.f1928a.remove(str.toLowerCase(Locale.US));
        } else {
            String strReplace = str2.replace("\n", "\n ");
            this.f1929b.add(str);
            this.f1928a.put(str.toLowerCase(Locale.US), strReplace);
        }
    }

    public final byte[] b() {
        return this.f1936i;
    }

    public final int c() {
        return this.f1929b.size();
    }

    public final void c(int i2) {
        if (i2 != -1) {
            this.f1932e = Integer.toString(i2);
        } else {
            this.f1932e = null;
        }
    }

    public final void c(String str) {
        this.f1931d = str;
    }

    public final String d() {
        String str = this.f1933f;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (this.f1934g != null) {
            str2 = ProfilerCategory.UNKNOWN + this.f1934g;
        }
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, str2);
    }

    public final void d(String str) {
        if (!str.equals("") && !str.startsWith("/")) {
            str = "/".concat(str);
        }
        try {
            this.f1933f = new URI(UriUtil.HTTP_SCHEME, "www.amazon.com", str, null).getRawPath();
        } catch (URISyntaxException e2) {
            o7.a("WebRequest", "setPath: Could not set path because of URISyntaxException: " + e2.getMessage());
            throw new IllegalArgumentException(e2);
        }
    }

    public final String e() {
        String str = this.f1934g;
        return str == null ? "" : str;
    }

    public final void e(String str) {
        if (f(str)) {
            return;
        }
        o7.a("WebRequest", "setUrl: url was malformed. Cannot be set.");
    }

    public final String f() {
        StringBuilder sb = new StringBuilder();
        String str = this.f1930c;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("://");
        String str2 = this.f1931d;
        sb.append(str2 != null ? str2 : "");
        if (this.f1932e != null) {
            sb.append(":" + this.f1932e);
        }
        sb.append(d());
        return sb.toString();
    }

    public final HttpVerb g() {
        return this.f1935h;
    }

    public final String h() {
        HttpVerb httpVerb = this.f1935h;
        if (httpVerb != null) {
            return httpVerb.getValue();
        }
        return null;
    }
}
