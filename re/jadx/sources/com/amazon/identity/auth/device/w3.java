package com.amazon.identity.auth.device;

import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.api.CookieKeys;
import com.amazon.identity.auth.device.token.MAPCookie;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class w3 {
    public static String a() {
        Date date = new Date(System.currentTimeMillis() + 946080000000L);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy kk:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(date);
    }

    public static String a(List<MAPCookie> list) {
        String[] strArr;
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<MAPCookie> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().b());
            }
            strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        } else {
            strArr = new String[0];
        }
        if (strArr != null) {
            for (String str : strArr) {
                jSONArray.put(str);
            }
        }
        return jSONArray.toString();
    }

    public static ArrayList a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(c(jSONArray.getString(i2), str2));
                }
            } catch (JSONException e2) {
                o7.b("CookieUtils", "Failed to parse cookies", e2);
                return arrayList;
            }
        }
        return arrayList;
    }

    @Deprecated
    public static ArrayList b(String str, String str2) {
        String[] stringArray;
        ArrayList arrayList = new ArrayList();
        Bundle bundleB = l9.b(str);
        if (bundleB != null) {
            try {
                stringArray = bundleB.getStringArray(CookieKeys.KEY_COOKIES);
            } catch (Exception e2) {
                o7.b("CookieUtils", "Failed to deserialize parcel", e2);
                stringArray = null;
            }
            if (stringArray != null) {
                for (String str3 : stringArray) {
                    arrayList.add(c(str3, str2));
                }
            }
        }
        return arrayList;
    }

    public static MAPCookie c(String str, String str2) {
        String strSubstring;
        StringTokenizer stringTokenizer = new StringTokenizer(str.trim(), ";");
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        boolean z2 = false;
        boolean z3 = false;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            int iIndexOf = strTrim.indexOf("=");
            if (iIndexOf == -1) {
                strSubstring = null;
            } else {
                String strSubstring2 = strTrim.substring(0, iIndexOf);
                strSubstring = strTrim.substring(iIndexOf + 1);
                strTrim = strSubstring2;
            }
            if (strTrim.equalsIgnoreCase("domain")) {
                str5 = strSubstring;
            } else if (strTrim.equalsIgnoreCase("Expires")) {
                str6 = strSubstring;
            } else if (strTrim.equalsIgnoreCase("Path")) {
                str7 = strSubstring;
            } else if (strTrim.equalsIgnoreCase("Secure")) {
                z2 = true;
            } else if (strTrim.equalsIgnoreCase("HttpOnly")) {
                z3 = true;
            } else {
                str3 = strTrim;
                str4 = strSubstring;
            }
        }
        return new MAPCookie(str3, str4, str5, str6, str7, str2, z2, z3);
    }
}
