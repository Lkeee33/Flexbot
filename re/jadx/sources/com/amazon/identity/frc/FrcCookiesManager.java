package com.amazon.identity.frc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import androidx.autofill.HintConstants;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.identity.frc.FrcCookiesManager.b;
import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import java.io.ByteArrayOutputStream;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes24.dex */
public final class FrcCookiesManager {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f3065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f3066c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3067a;

    static {
        HashSet hashSet = new HashSet();
        f3065b = hashSet;
        f3066c = FrcCookiesManager.class.getName();
        JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(hashSet, DataRecordKey.APP_NAME, DataRecordKey.APP_VERSION, DataRecordKey.MODEL, "DeviceOSVersion");
        JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(hashSet, DataRecordKey.DEVICE_WIDTH, DataRecordKey.DEVICE_HEIGHT, DataRecordKey.DEVICE_LANGUAGE, "TimeZone");
    }

    public FrcCookiesManager(Context context) {
        this.f3067a = context;
    }

    public static String a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            if (telephonyManager == null) {
                Log.e("com.amazon.identity.frc.FrcCookiesManager.d", "TelephonyManager returned is null");
                telephonyManager = null;
            }
            if (telephonyManager == null) {
                return null;
            }
            return telephonyManager.getNetworkOperatorName();
        } catch (Exception e2) {
            Log.e(f3066c, "Unknown exception happened when try to get Carrier: ".concat(e2.getClass().getName()), e2);
            return null;
        }
    }

    public static String b() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                Log.e(f3066c, "Network interfaces is null, this should be a bug!");
                return null;
            }
            Iterator it = Collections.list(networkInterfaces).iterator();
            String upperCase = null;
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress()) {
                        return inetAddress.getHostAddress();
                    }
                    if (inetAddress.isLoopbackAddress()) {
                        upperCase = inetAddress.getHostAddress().toUpperCase(Locale.US);
                    }
                }
            }
            return upperCase;
        } catch (Exception e2) {
            Log.e(f3066c, "Exception happened when tring to get ip address: ".concat(e2.getClass().getName()), e2);
            return null;
        }
    }

    public static String c() {
        try {
            String str = new SimpleDateFormat("Z", Locale.getDefault()).format(Calendar.getInstance(TimeZone.getTimeZone("GMT"), Locale.getDefault()).getTime());
            return str.substring(0, 3) + ":" + str.substring(3, 5);
        } catch (Exception e2) {
            Log.e(f3066c, "Unknown exception happened when try to get time zone: ".concat(e2.getClass().getName()), e2);
            return null;
        }
    }

    public final String a() {
        Integer numValueOf;
        String packageName = this.f3067a.getPackageName();
        try {
            numValueOf = Integer.valueOf(this.f3067a.getPackageManager().getPackageInfo(packageName, 0).versionCode);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("com.amazon.identity.frc.FrcCookiesManager.c", "Could not find package " + packageName, e2);
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Integer.toString(numValueOf.intValue());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r12v5 */
    public String getFrcCookies(String str) {
        String str2;
        String str3;
        String str4;
        ?? r12;
        String strEncodeToString;
        String string;
        String string2;
        Log.i(f3066c, "Start generating frc cookies");
        b bVar = new b();
        try {
            bVar.put(DataRecordKey.APP_NAME, this.f3067a.getPackageName());
            bVar.put(DataRecordKey.APP_VERSION, a());
            bVar.put("DeviceOSVersion", Build.FINGERPRINT);
            str4 = null;
            try {
                str3 = "PBKDF2WithHmacSHA1";
                try {
                    str2 = "HmacSHA256";
                    try {
                        bVar.put(DataRecordKey.MODEL, Build.HARDWARE + "/" + Build.MANUFACTURER + "/" + Build.MODEL);
                        try {
                            WindowManager windowManager = (WindowManager) this.f3067a.getSystemService("window");
                            DisplayMetrics displayMetrics = new DisplayMetrics();
                            Display defaultDisplay = windowManager.getDefaultDisplay();
                            if (defaultDisplay != null) {
                                defaultDisplay.getMetrics(displayMetrics);
                            } else {
                                Log.e("com.amazon.identity.frc.FrcCookiesManager.e", "getDefaultDisplay() returned is null.");
                            }
                            string = Integer.toString(displayMetrics.widthPixels);
                        } catch (Exception e2) {
                            Log.e(f3066c, "Unknown exception happened when try to get screen width ".concat(e2.getClass().getName()), e2);
                            string = null;
                        }
                        bVar.put(DataRecordKey.DEVICE_WIDTH, string);
                        bVar.put(DataRecordKey.THIRD_PARTY_DEVICE_AGENT, str);
                        bVar.put("FirstPartyDeviceId", str);
                        try {
                            WindowManager windowManager2 = (WindowManager) this.f3067a.getSystemService("window");
                            DisplayMetrics displayMetrics2 = new DisplayMetrics();
                            Display defaultDisplay2 = windowManager2.getDefaultDisplay();
                            if (defaultDisplay2 != null) {
                                defaultDisplay2.getMetrics(displayMetrics2);
                            } else {
                                Log.e("com.amazon.identity.frc.FrcCookiesManager.e", "getDefaultDisplay() returned is null.");
                            }
                            string2 = Integer.toString(displayMetrics2.heightPixels);
                        } catch (Exception e3) {
                            Log.e(f3066c, "Unknown exception happened when try to get screen height: ".concat(e3.getClass().getName()), e3);
                            string2 = null;
                        }
                        bVar.put(DataRecordKey.DEVICE_HEIGHT, string2);
                        bVar.put(DataRecordKey.DEVICE_LANGUAGE, Locale.getDefault().toString().replace("_", "-"));
                        bVar.put("TimeZone", c());
                        bVar.put(DataRecordKey.NETWORK_OPERATOR, a(this.f3067a));
                        bVar.put("IpAddress", b());
                        bVar.toString();
                        r12 = bVar;
                    } catch (Exception e4) {
                        e = e4;
                        Log.e(f3066c, "FRC Cookies Generation Failed", e);
                        r12 = str4;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str2 = "HmacSHA256";
                }
            } catch (Exception e6) {
                e = e6;
                str2 = "HmacSHA256";
                str3 = "PBKDF2WithHmacSHA1";
            }
        } catch (Exception e7) {
            e = e7;
            str2 = "HmacSHA256";
            str3 = "PBKDF2WithHmacSHA1";
            str4 = null;
        }
        if (r12 == 0) {
            return str4;
        }
        if (TextUtils.isEmpty(str)) {
            return r12.toString();
        }
        String string3 = r12.toString();
        try {
            if (string3 == null) {
                Log.e("com.amazon.identity.frc.FrcCookiesManager.a", "The input string should not be null!");
                strEncodeToString = str4;
            } else if (str == null) {
                Log.e("com.amazon.identity.frc.FrcCookiesManager.a", "Seed is null, cannot encrypt the input string! Just return the original string");
                strEncodeToString = string3;
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                gZIPOutputStream.write(string3.getBytes("UTF-8"));
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Cipher cipher = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD);
                cipher.init(1, new SecretKeySpec(SecretKeyFactory.getInstance(str3).generateSecret(new PBEKeySpec(str.toCharArray(), "AES/CBC/PKCS7Padding".getBytes("UTF-8"), 1000, 128)).getEncoded(), "AES"));
                byte[] bArrDoFinal = cipher.doFinal(byteArray);
                byte[] iv = cipher.getIV();
                Mac mac = Mac.getInstance(str2);
                mac.init(new SecretKeySpec(SecretKeyFactory.getInstance(str3).generateSecret(new PBEKeySpec(str.toCharArray(), str2.getBytes("UTF-8"), 1000, 128)).getEncoded(), "AES"));
                mac.update(iv);
                mac.update(bArrDoFinal);
                byte[] bArrDoFinal2 = mac.doFinal();
                byte[] bArr = new byte[bArrDoFinal.length + 25];
                bArr[0] = 0;
                System.arraycopy(bArrDoFinal2, 0, bArr, 1, 8);
                System.arraycopy(iv, 0, bArr, 9, 16);
                System.arraycopy(bArrDoFinal, 0, bArr, 25, bArrDoFinal.length);
                strEncodeToString = Base64.encodeToString(bArr, 2);
            }
        } catch (Exception e8) {
            Locale.getDefault();
            Log.e("com.amazon.identity.frc.FrcCookiesManager.a", "Exception happened when encrypting the string:".concat(e8.getClass().getName()), e8);
        }
        Log.i(f3066c, "Finish generating frc cookies.");
        return strEncodeToString;
    }
}
