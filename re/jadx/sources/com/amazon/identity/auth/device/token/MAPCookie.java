package com.amazon.identity.auth.device.token;

import android.text.TextUtils;
import com.amazon.identity.auth.device.o7;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.weblab.metrics.MetricConstants;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class MAPCookie implements Serializable {
    private static final long serialVersionUID = 551200964665L;
    private final Map<String, String> mCookieData;
    private int[] mPorts;

    public MAPCookie(String str, String str2, String str3, String str4, String str5, String str6, boolean z2, boolean z3) {
        HashMap map = new HashMap();
        this.mCookieData = map;
        map.put(StandardDeliveryMetrics.NAME, str);
        map.put("Value", str2);
        map.put(MetricConstants.MetricKey.DOMAIN, str3);
        map.put("Expires", str4);
        map.put("Path", str5);
        map.put("DirectedId", str6);
        b(z2);
        a(z3);
        c();
    }

    public MAPCookie(String str, String str2, String str3, String str4, boolean z2) {
        HashMap map = new HashMap();
        this.mCookieData = map;
        map.put(StandardDeliveryMetrics.NAME, str);
        map.put("Value", str2);
        map.put("DirectedId", str4);
        map.put(MetricConstants.MetricKey.DOMAIN, str3);
        b(z2);
        c();
    }

    private void c() {
        o7.a("Creating Cookie: %s , domain: %s , for id: %s from cookie data %s", a(StandardDeliveryMetrics.NAME), a(MetricConstants.MetricKey.DOMAIN), a("DirectedId"), a("Value"));
    }

    public final String a(String str) {
        return this.mCookieData.get(str);
    }

    public final Date a() {
        String strA = a("Expires");
        if (strA != null) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy kk:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                return simpleDateFormat.parse(strA);
            } catch (ParseException unused) {
                o7.c("MAPCookie");
            }
        }
        return null;
    }

    public final void a(String str, String str2) {
        this.mCookieData.put(str, str2);
    }

    public final void a(boolean z2) {
        this.mCookieData.put("HttpOnly", Boolean.toString(z2));
    }

    public final String b() {
        StringBuilder sb = new StringBuilder(a(StandardDeliveryMetrics.NAME).trim());
        sb.append("=");
        sb.append(a("Value").trim());
        sb.append("; path=");
        String strA = a("Path");
        if (TextUtils.isEmpty(strA)) {
            sb.append("/");
        } else {
            sb.append(strA);
        }
        sb.append("; domain=" + a(MetricConstants.MetricKey.DOMAIN).trim());
        if (Boolean.parseBoolean(a("Secure"))) {
            sb.append("; secure");
        }
        String strA2 = a("HttpOnly");
        if (TextUtils.isEmpty(strA2) ? false : Boolean.parseBoolean(strA2)) {
            sb.append("; httponly");
        }
        Date dateA = a();
        if (dateA != null) {
            sb.append("; expires=");
            if (dateA.getTime() < System.currentTimeMillis()) {
                o7.a("Cookie %s expired : ", a(StandardDeliveryMetrics.NAME), dateA.toGMTString());
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy kk:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            sb.append(simpleDateFormat.format(dateA));
        }
        return sb.toString();
    }

    public final void b(String str) {
        this.mCookieData.put(MetricConstants.MetricKey.DOMAIN, str);
    }

    public final void b(boolean z2) {
        a("Secure", Boolean.toString(z2));
    }
}
