package io.ktor.http;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Cookie.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Cookie {
    public final String domain;
    public final CookieEncoding encoding;
    public final GMTDate expires;
    public final Map<String, String> extensions;
    public final boolean httpOnly;
    public final int maxAge;
    public final String name;
    public final String path;
    public final boolean secure;
    public final String value;

    public Cookie(String name, String value, CookieEncoding encoding, int i2, GMTDate gMTDate, String str, String str2, boolean z2, boolean z3, Map<String, String> extensions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.name = name;
        this.value = value;
        this.encoding = encoding;
        this.maxAge = i2;
        this.expires = gMTDate;
        this.domain = str;
        this.path = str2;
        this.secure = z2;
        this.httpOnly = z3;
        this.extensions = extensions;
    }

    public static Cookie copy$default(Cookie cookie, String name, String value, CookieEncoding encoding, int i2, GMTDate gMTDate, String str, String str2, boolean z2, boolean z3, Map map, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            name = cookie.name;
        }
        if ((i3 & 2) != 0) {
            value = cookie.value;
        }
        if ((i3 & 4) != 0) {
            encoding = cookie.encoding;
        }
        if ((i3 & 8) != 0) {
            i2 = cookie.maxAge;
        }
        if ((i3 & 16) != 0) {
            gMTDate = cookie.expires;
        }
        if ((i3 & 32) != 0) {
            str = cookie.domain;
        }
        if ((i3 & 64) != 0) {
            str2 = cookie.path;
        }
        if ((i3 & 128) != 0) {
            z2 = cookie.secure;
        }
        if ((i3 & 256) != 0) {
            z3 = cookie.httpOnly;
        }
        if ((i3 & 512) != 0) {
            map = cookie.extensions;
        }
        Map extensions = map;
        cookie.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        boolean z4 = z2;
        String str3 = str;
        boolean z5 = z3;
        String str4 = str2;
        GMTDate gMTDate2 = gMTDate;
        CookieEncoding cookieEncoding = encoding;
        return new Cookie(name, value, cookieEncoding, i2, gMTDate2, str3, str4, z4, z5, extensions);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        return Intrinsics.areEqual(this.name, cookie.name) && Intrinsics.areEqual(this.value, cookie.value) && this.encoding == cookie.encoding && this.maxAge == cookie.maxAge && Intrinsics.areEqual(this.expires, cookie.expires) && Intrinsics.areEqual(this.domain, cookie.domain) && Intrinsics.areEqual(this.path, cookie.path) && this.secure == cookie.secure && this.httpOnly == cookie.httpOnly && Intrinsics.areEqual(this.extensions, cookie.extensions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    public final int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.maxAge, (this.encoding.hashCode() + c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.value)) * 31, 31);
        GMTDate gMTDate = this.expires;
        int iHashCode = (iM + (gMTDate == null ? 0 : gMTDate.hashCode())) * 31;
        String str = this.domain;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.path;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z2 = this.secure;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i2 = (iHashCode3 + r3) * 31;
        boolean z3 = this.httpOnly;
        return this.extensions.hashCode() + ((i2 + (z3 ? 1 : z3)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cookie(name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", encoding=");
        sb.append(this.encoding);
        sb.append(", maxAge=");
        sb.append(this.maxAge);
        sb.append(", expires=");
        sb.append(this.expires);
        sb.append(", domain=");
        sb.append(this.domain);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", secure=");
        sb.append(this.secure);
        sb.append(", httpOnly=");
        sb.append(this.httpOnly);
        sb.append(", extensions=");
        return F$$ExternalSyntheticOutline0.m(sb, (Map) this.extensions, ')');
    }
}
