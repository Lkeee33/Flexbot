package com.squareup.okhttp;

import androidx.collection.SieveCacheKt;
import com.amplifyframework.core.model.ModelIdentifier;
import com.squareup.okhttp.internal.http.HeaderParser;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes19.dex */
public final class CacheControl {
    public static final CacheControl FORCE_CACHE;
    public static final CacheControl FORCE_NETWORK;
    public String headerValue;
    public final boolean isPrivate;
    public final boolean isPublic;
    public final int maxAgeSeconds;
    public final int maxStaleSeconds;
    public final int minFreshSeconds;
    public final boolean mustRevalidate;
    public final boolean noCache;
    public final boolean noStore;
    public final boolean noTransform;
    public final boolean onlyIfCached;
    public final int sMaxAgeSeconds;

    public static final class Builder {
        public int maxStaleSeconds = -1;
        public boolean noCache;
        public boolean noStore;
        public boolean onlyIfCached;
    }

    static {
        Builder builder = new Builder();
        builder.noCache = true;
        FORCE_NETWORK = new CacheControl(builder);
        Builder builder2 = new Builder();
        builder2.onlyIfCached = true;
        long seconds = TimeUnit.SECONDS.toSeconds(Integer.MAX_VALUE);
        builder2.maxStaleSeconds = seconds <= SieveCacheKt.NodeLinkMask ? (int) seconds : Integer.MAX_VALUE;
        FORCE_CACHE = new CacheControl(builder2);
    }

    public CacheControl(Builder builder) {
        this.noCache = builder.noCache;
        this.noStore = builder.noStore;
        this.maxAgeSeconds = -1;
        this.sMaxAgeSeconds = -1;
        this.isPrivate = false;
        this.isPublic = false;
        this.mustRevalidate = false;
        this.maxStaleSeconds = builder.maxStaleSeconds;
        this.minFreshSeconds = -1;
        this.onlyIfCached = builder.onlyIfCached;
        this.noTransform = false;
    }

    public CacheControl(boolean z2, boolean z3, int i2, int i3, boolean z4, boolean z5, boolean z6, int i4, int i5, boolean z7, boolean z8, String str) {
        this.noCache = z2;
        this.noStore = z3;
        this.maxAgeSeconds = i2;
        this.sMaxAgeSeconds = i3;
        this.isPrivate = z4;
        this.isPublic = z5;
        this.mustRevalidate = z6;
        this.maxStaleSeconds = i4;
        this.minFreshSeconds = i5;
        this.onlyIfCached = z7;
        this.noTransform = z8;
        this.headerValue = str;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0107  */
    /* JADX WARN: Code duplicated, block: B:56:0x010f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Code duplicated, block: B:62:0x012b  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d A[SYNTHETIC] */
    public static CacheControl parse(Headers headers) {
        int i2;
        int iSkipUntil;
        String strTrim;
        int iSkipUntil2;
        String strTrim2;
        Headers headers2 = headers;
        int size = headers2.size();
        int i3 = 0;
        boolean z2 = true;
        String str = null;
        boolean z3 = false;
        boolean z4 = false;
        int seconds = -1;
        int seconds2 = -1;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        int seconds3 = -1;
        int seconds4 = -1;
        boolean z8 = false;
        boolean z9 = false;
        while (i3 < size) {
            String strName = headers2.name(i3);
            String strValue = headers2.value(i3);
            if (strName.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strValue;
                }
                for (i2 = 0; i2 < strValue.length(); i2 = iSkipUntil2) {
                    iSkipUntil = HeaderParser.skipUntil(strValue, i2, "=,;");
                    strTrim = strValue.substring(i2, iSkipUntil).trim();
                    if (iSkipUntil != strValue.length() || strValue.charAt(iSkipUntil) == ',' || strValue.charAt(iSkipUntil) == ';') {
                        iSkipUntil2 = iSkipUntil + 1;
                        strTrim2 = null;
                    } else {
                        int iSkipWhitespace = HeaderParser.skipWhitespace(strValue, iSkipUntil + 1);
                        if (iSkipWhitespace >= strValue.length() || strValue.charAt(iSkipWhitespace) != '\"') {
                            iSkipUntil2 = HeaderParser.skipUntil(strValue, iSkipWhitespace, ",;");
                            strTrim2 = strValue.substring(iSkipWhitespace, iSkipUntil2).trim();
                        } else {
                            int i4 = iSkipWhitespace + 1;
                            int iSkipUntil3 = HeaderParser.skipUntil(strValue, i4, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                            strTrim2 = strValue.substring(i4, iSkipUntil3);
                            iSkipUntil2 = iSkipUntil3 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(strTrim)) {
                        z3 = true;
                    } else if ("no-store".equalsIgnoreCase(strTrim)) {
                        z4 = true;
                    } else {
                        if ("max-age".equalsIgnoreCase(strTrim)) {
                            seconds = HeaderParser.parseSeconds(strTrim2, -1);
                        } else if ("s-maxage".equalsIgnoreCase(strTrim)) {
                            seconds2 = HeaderParser.parseSeconds(strTrim2, -1);
                        } else if ("private".equalsIgnoreCase(strTrim)) {
                            z5 = true;
                        } else if ("public".equalsIgnoreCase(strTrim)) {
                            z6 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(strTrim)) {
                            z7 = true;
                        } else if ("max-stale".equalsIgnoreCase(strTrim)) {
                            seconds3 = HeaderParser.parseSeconds(strTrim2, Integer.MAX_VALUE);
                        } else if ("min-fresh".equalsIgnoreCase(strTrim)) {
                            seconds4 = HeaderParser.parseSeconds(strTrim2, -1);
                        } else if ("only-if-cached".equalsIgnoreCase(strTrim)) {
                            z8 = true;
                        } else if ("no-transform".equalsIgnoreCase(strTrim)) {
                            z9 = true;
                        }
                    }
                }
                i3++;
                headers2 = headers;
            } else {
                if (strName.equalsIgnoreCase("Pragma")) {
                }
                i3++;
                headers2 = headers;
            }
            z2 = false;
            while (i2 < strValue.length()) {
                iSkipUntil = HeaderParser.skipUntil(strValue, i2, "=,;");
                strTrim = strValue.substring(i2, iSkipUntil).trim();
                if (iSkipUntil != strValue.length()) {
                    iSkipUntil2 = iSkipUntil + 1;
                    strTrim2 = null;
                } else {
                    iSkipUntil2 = iSkipUntil + 1;
                    strTrim2 = null;
                }
                if ("no-cache".equalsIgnoreCase(strTrim)) {
                    z3 = true;
                } else if ("no-store".equalsIgnoreCase(strTrim)) {
                    z4 = true;
                } else {
                    if ("max-age".equalsIgnoreCase(strTrim)) {
                        seconds = HeaderParser.parseSeconds(strTrim2, -1);
                    } else if ("s-maxage".equalsIgnoreCase(strTrim)) {
                        seconds2 = HeaderParser.parseSeconds(strTrim2, -1);
                    } else if ("private".equalsIgnoreCase(strTrim)) {
                        z5 = true;
                    } else if ("public".equalsIgnoreCase(strTrim)) {
                        z6 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(strTrim)) {
                        z7 = true;
                    } else if ("max-stale".equalsIgnoreCase(strTrim)) {
                        seconds3 = HeaderParser.parseSeconds(strTrim2, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(strTrim)) {
                        seconds4 = HeaderParser.parseSeconds(strTrim2, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(strTrim)) {
                        z8 = true;
                    } else if ("no-transform".equalsIgnoreCase(strTrim)) {
                        z9 = true;
                    }
                }
            }
            i3++;
            headers2 = headers;
        }
        return new CacheControl(z3, z4, seconds, seconds2, z5, z6, z7, seconds3, seconds4, z8, z9, !z2 ? null : str);
    }

    public final String toString() {
        String string;
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.noCache) {
            sb.append("no-cache, ");
        }
        if (this.noStore) {
            sb.append("no-store, ");
        }
        int i2 = this.maxAgeSeconds;
        if (i2 != -1) {
            sb.append("max-age=");
            sb.append(i2);
            sb.append(", ");
        }
        int i3 = this.sMaxAgeSeconds;
        if (i3 != -1) {
            sb.append("s-maxage=");
            sb.append(i3);
            sb.append(", ");
        }
        if (this.isPrivate) {
            sb.append("private, ");
        }
        if (this.isPublic) {
            sb.append("public, ");
        }
        if (this.mustRevalidate) {
            sb.append("must-revalidate, ");
        }
        int i4 = this.maxStaleSeconds;
        if (i4 != -1) {
            sb.append("max-stale=");
            sb.append(i4);
            sb.append(", ");
        }
        int i5 = this.minFreshSeconds;
        if (i5 != -1) {
            sb.append("min-fresh=");
            sb.append(i5);
            sb.append(", ");
        }
        if (this.onlyIfCached) {
            sb.append("only-if-cached, ");
        }
        if (this.noTransform) {
            sb.append("no-transform, ");
        }
        if (sb.length() == 0) {
            string = "";
        } else {
            sb.delete(sb.length() - 2, sb.length());
            string = sb.toString();
        }
        this.headerValue = string;
        return string;
    }
}
