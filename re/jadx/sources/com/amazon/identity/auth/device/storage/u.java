package com.amazon.identity.auth.device.storage;

import android.text.TextUtils;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.attribute.DeviceAttribute;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.identity.auth.device.z9;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class u {

    /* JADX INFO: compiled from: DCP */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2580b;

        private a(String str, String str2) {
            this.f2579a = str;
            this.f2580b = str2;
        }

        public static a a(String str) {
            if (!str.endsWith(AccountConstants.TOKEN_TYPE_DEVICE_AMAZON_OAUTH_REFRESH_TOKEN)) {
                return null;
            }
            int iIndexOf = str.indexOf(47);
            return new a(iIndexOf >= 0 ? str.substring(0, iIndexOf) : null, str);
        }

        public static a a(String str, String str2) {
            int iLastIndexOf = str.lastIndexOf("/" + str2);
            if (iLastIndexOf > 0) {
                String strSubstring = str.substring(0, iLastIndexOf);
                if (strSubstring.endsWith(AccountConstants.TOKEN_TYPE_DEVICE_AMAZON_ACTOR_REFRESH_TOKEN)) {
                    int iIndexOf = strSubstring.indexOf(47);
                    return new a(iIndexOf >= 0 ? strSubstring.substring(0, iIndexOf) : null, str);
                }
            }
            return null;
        }

        public final String a() {
            return this.f2580b;
        }

        public final String b() {
            return this.f2579a;
        }
    }

    public static String a(ub ubVar, String str, String str2) {
        return TextUtils.equals(z9.a(ubVar, DeviceAttribute.CentralDeviceType), str) ? str2 : Exif$$ExternalSyntheticOutline0.m(str, "/", str2);
    }

    public static String a(String str, String str2) {
        return str == null ? str2 : Exif$$ExternalSyntheticOutline0.m(str, "/", str2);
    }
}
