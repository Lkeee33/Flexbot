package com.amazon.identity.auth.device;

import android.net.Uri;
import android.net.UrlQuerySanitizer;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashSet;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class bd {

    /* JADX INFO: compiled from: DCP */
    public static class a extends UrlQuerySanitizer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1325a = "UTF-8";

        @Override // android.net.UrlQuerySanitizer
        public final void addSanitizedEntry(String str, String str2) {
            if (str == null) {
                o7.b("UrlUtils", "ignoring <null> named parameter to a Sanitizer", new IllegalArgumentException());
                return;
            }
            if (str2 == null) {
                o7.b("UrlUtils", GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ignoring <null> value to parameter '", str, "' to a Sanitizer"), new IllegalArgumentException());
                return;
            }
            String strTrim = str.trim();
            String strTrim2 = str2.trim();
            if (!strTrim.equals(str) || !strTrim2.equals(str2)) {
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Parameter or value was trimmed on the parameter ", strTrim, " (");
                sbM.append(strTrim.equals(str));
                sbM.append(", ");
                sbM.append(strTrim2.equals(str2));
                sbM.append("). MAP trims the query parameter keys and values in the URL, however auth portal does not accept non-trimmed parameters. Please consider fixing the auth portal parameters passed to MAP.");
                o7.b("UrlUtils", sbM.toString());
            }
            super.addSanitizedEntry(strTrim, strTrim2);
        }

        @Override // android.net.UrlQuerySanitizer
        public final String unescape(String str) {
            if (str == null) {
                o7.d("UrlUtils", "Unescaping <null> string");
                return null;
            }
            try {
                return URLDecoder.decode(str, this.f1325a);
            } catch (UnsupportedEncodingException e2) {
                o7.a("UrlUtils", this.f1325a + " is not supported. Using decoder without encoding.", e2);
                return super.unescape(str);
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri.Builder f1326a = new Uri.Builder();

        public final String a() {
            return this.f1326a.build().getQuery();
        }

        public final void a(String str, String str2) {
            if (str2 == null) {
                o7.b("QueryStringBuilder", GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Parameter '", str, "' has <null> value, will not append parameter to query string."), new IllegalArgumentException());
                return;
            }
            try {
                this.f1326a.appendQueryParameter(URLEncoder.encode(str, "UTF-8"), URLEncoder.encode(str2, "UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                o7.c("QueryStringBuilder", "UTF-8 is not supported. This should not happen according to http://developer.android.com/reference/java/nio/charset/Charset.html", e2);
            }
        }

        public final void b(String str, String str2) {
            if (str == null) {
                o7.b("QueryStringBuilder", "Parameter name is <null>, will not append parameter to query string.", new IllegalArgumentException());
            } else if (str2 == null) {
                o7.b("QueryStringBuilder", GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Parameter '", str, "' has <null> value, will not append parameter to query string."), new IllegalArgumentException());
            } else {
                this.f1326a.appendQueryParameter(str, str2);
            }
        }
    }

    public static UrlQuerySanitizer a(String str) {
        a aVar = new a();
        aVar.setAllowUnregisteredParamaters(true);
        aVar.setUnregisteredParameterValueSanitizer(UrlQuerySanitizer.getAllButNulLegal());
        if (str != null) {
            aVar.parseUrl(str);
            return aVar;
        }
        o7.d("UrlUtils", "Attempted to retrive a Sanitizer for a <null> url (string).");
        return aVar;
    }

    public static String a(String str, HashSet hashSet) {
        Uri uri = Uri.parse(str);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str2 : uri.getQueryParameterNames()) {
            if (!hashSet.contains(str2)) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        return builderClearQuery.build().toString();
    }
}
