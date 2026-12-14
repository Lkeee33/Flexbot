package com.amazon.identity.auth.device;

import android.accounts.AuthenticatorDescription;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.credentials.CredentialManager;
import androidx.credentials.DigitalCredential;
import androidx.credentials.GetDigitalCredentialOption;
import com.amazon.geospatial.styles.Stylesheet;
import com.amazon.identity.auth.device.features.Feature;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.google.android.gms.fido.Fido;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet f1397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashSet f1398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ConcurrentHashMap<Uri, Boolean> f1399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ConcurrentHashMap<String, Boolean> f1400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile Boolean f1401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile Boolean f1402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile Boolean f1403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Boolean f1404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile Boolean f1405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile Boolean f1406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile Boolean f1407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile Boolean f1408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile Boolean f1409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile Boolean f1410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f1411o = 0;

    static {
        HashSet hashSet = new HashSet();
        f1397a = hashSet;
        hashSet.addAll(Arrays.asList("com.amazon.dcp", "com.amazon.sso", "com.amazon.canary", "com.amazon.fv"));
        HashSet hashSet2 = new HashSet();
        f1398b = hashSet2;
        hashSet2.addAll(Arrays.asList("com.amazon.imp"));
        new AtomicReference(null);
        f1399c = new ConcurrentHashMap<>();
        f1400d = new ConcurrentHashMap<>();
        f1401e = null;
        f1402f = null;
        f1403g = null;
        f1404h = null;
        f1405i = null;
        f1406j = null;
        f1407k = null;
        f1408l = null;
        f1409m = null;
        f1410n = null;
    }

    public static synchronized boolean a() {
        Boolean bool;
        Boolean bool2 = f1409m;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            o7.b("PlatformUtils");
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            o7.c("PlatformUtils", "Could not find AndroidxCore dependency in client app", "UnavailableAndroidxCoreDependency");
            bool = Boolean.FALSE;
        }
        f1409m = bool;
        return bool.booleanValue();
    }

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Boolean bool2 = f1406j;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            Class.forName("com.google.android.gms.fido.fido2.Fido2ApiClient");
            if (Fido.getFido2ApiClient(context) == null) {
                o7.b("PlatformUtils", "Could not initialize FidoAuthenticatorJSBridge because Fido client could not be initialized", "FidoClientInitialization:Error");
                bool = Boolean.FALSE;
            } else {
                t7.a("FidoClientInitialization:Success");
                bool = Boolean.TRUE;
            }
        } catch (Exception unused) {
            o7.a("PlatformUtils", "Could not initialize FidoAuthenticatorJSBridge because Fido client could not be initialized", "FidoClientInitialization:Error");
            bool = Boolean.FALSE;
        }
        f1406j = bool;
        return bool.booleanValue();
    }

    public static boolean a(Context context, Uri uri) {
        Boolean boolValueOf = f1399c.get(uri);
        if (boolValueOf == null) {
            boolean z2 = false;
            if (uri != null && new com.amazon.identity.auth.device.framework.p(context, false).a(uri) != null) {
                z2 = true;
            }
            Boolean boolPutIfAbsent = f1399c.putIfAbsent(uri, Boolean.valueOf(z2));
            boolValueOf = boolPutIfAbsent == null ? Boolean.valueOf(z2) : boolPutIfAbsent;
        }
        return boolValueOf.booleanValue();
    }

    public static boolean a(ub ubVar) {
        AuthenticatorDescription authenticatorDescriptionA = z2.a((Context) ubVar, false);
        return authenticatorDescriptionA != null && authenticatorDescriptionA.packageName.equals("com.amazon.canary");
    }

    public static synchronized boolean b() {
        Boolean bool;
        Boolean bool2 = f1407k;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            o7.b("PlatformUtils", "Android credential exists: " + CredentialManager.class.getCanonicalName(), "CredentialManagerInitialization:Success");
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            o7.c("PlatformUtils", "Could not initialize Passkey JS bridge because CredentialManager could not be initialized", "CredentialManagerInitialization:Exception");
            bool = Boolean.FALSE;
        }
        f1407k = bool;
        return bool.booleanValue();
    }

    public static boolean b(Context context) {
        if (context.getPackageManager().checkPermission("android.permission.MANAGE_USERS", context.getPackageName()) == 0) {
            return f(context);
        }
        o7.b("PlatformUtils");
        return false;
    }

    public static boolean b(ub ubVar) {
        Integer numValueOf;
        AuthenticatorDescription authenticatorDescriptionA = z2.a((Context) ubVar, false);
        if (authenticatorDescriptionA != null && authenticatorDescriptionA.packageName.equals("com.amazon.fv")) {
            try {
                numValueOf = Integer.valueOf(ubVar.getPackageManager().getPackageInfo(authenticatorDescriptionA.packageName, 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
                o7.b("VersionUtils");
                numValueOf = null;
            }
            if (numValueOf.intValue() >= 5) {
                o7.b("PlatformUtils", "Device has Grover with version 3 or later");
                return true;
            }
        }
        return false;
    }

    public static String c(Context context) {
        String strE = ((ob) ub.a(context).getSystemService("dcp_device_info")).e();
        o7.b("PlatformUtils");
        return strE;
    }

    public static synchronized boolean c() {
        Boolean bool;
        Boolean bool2 = f1408l;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        if (b()) {
            try {
                DigitalCredential.Companion companion = DigitalCredential.INSTANCE;
                GetDigitalCredentialOption.Companion companion2 = GetDigitalCredentialOption.INSTANCE;
                bool = Boolean.TRUE;
            } catch (Throwable unused) {
                o7.c("PlatformUtils", "Digital credential support unavailable: required classes not found", "DigitalCredentialSupport:Exception");
                bool = Boolean.FALSE;
            }
        } else {
            bool = Boolean.FALSE;
        }
        f1408l = bool;
        return bool.booleanValue();
    }

    public static boolean c(ub ubVar) {
        return ubVar.b().a(Feature.IsolateApplication);
    }

    public static boolean d() {
        return UserManager.isHeadlessSystemUserMode();
    }

    public static boolean d(Context context) {
        return a(context, y4.f3019a);
    }

    public static boolean e() {
        if (Build.MANUFACTURER.equalsIgnoreCase(Stylesheet.AMZN)) {
            return true;
        }
        try {
            Class.forName("com.amazon.acos.util.AmazonBuild");
            o7.b("PlatformUtils");
            return true;
        } catch (ClassNotFoundException unused) {
            o7.b("PlatformUtils");
            return false;
        }
    }

    public static boolean e(Context context) {
        return z2.a(context, false) != null;
    }

    public static boolean f() {
        try {
            return Build.MANUFACTURER.toLowerCase(Locale.US).contains("huawei");
        } catch (Exception unused) {
            o7.b("PlatformUtils", "Not able to identify if it's HarmonyOS");
            return false;
        }
    }

    public static boolean f(Context context) {
        return new k3(context).d();
    }

    @ChecksSdkIntAtLeast(parameter = 0)
    public static synchronized boolean g() {
        return true;
    }

    public static boolean g(Context context) {
        z2.a aVarB = z2.a(context).b();
        if (aVarB == null ? false : !f1397a.contains(aVarB.f3044a)) {
            return true;
        }
        return e();
    }

    public static boolean h() {
        Boolean bool = f1402f;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = Boolean.FALSE;
        try {
            Class.forName("amazon.os.Build.VERSION");
            bool2 = Boolean.TRUE;
            o7.b("PlatformUtils");
        } catch (ClassNotFoundException unused) {
            o7.b("PlatformUtils");
        }
        f1402f = bool2;
        return bool2.booleanValue();
    }

    public static boolean h(Context context) {
        if (f(context)) {
            z2.a aVarB = z2.b(context);
            if (aVarB == null ? false : !f1397a.contains(aVarB.f3044a)) {
                return true;
            }
        }
        return false;
    }

    public static boolean i() {
        Boolean bool = f1401e;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = Boolean.FALSE;
        try {
            Class<?> cls = Class.forName("com.amazon.android.os.MultipleProfileHelper");
            cls.getMethod("myProfileId", null);
            cls.getMethod("getCallingProfileId", null);
            cls.getMethod("getForegroundProfileId", null);
            Class cls2 = Integer.TYPE;
            cls.getMethod("isSameApp", cls2, cls2);
            bool2 = Boolean.TRUE;
            o7.b("PlatformUtils");
        } catch (ClassNotFoundException unused) {
            o7.b("PlatformUtils");
        } catch (NoSuchMethodException unused2) {
            o7.b("PlatformUtils");
        }
        f1401e = bool2;
        return bool2.booleanValue();
    }

    public static boolean i(Context context) {
        z2.a aVarB = z2.b(context);
        if (aVarB == null) {
            return true;
        }
        return f1398b.contains(aVarB.f3044a);
    }

    public static boolean j(Context context) {
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        UserManager userManager = (UserManager) context.getSystemService("user");
        if (userManager == null) {
            o7.a("PlatformUtils", "Cannot get UserManager. Something must be wrong.");
            return false;
        }
        boolean zIsManagedProfile = userManager.isManagedProfile();
        o7.b("PlatformUtils");
        return zIsManagedProfile;
    }

    public static boolean k(Context context) {
        return !f(context) && z2.c(context);
    }

    public static boolean l(Context context) {
        z2.a aVarB = z2.b(context);
        if (aVarB == null) {
            return false;
        }
        return !f1397a.contains(aVarB.f3044a);
    }

    public static boolean m(Context context) {
        z2.a aVarB = z2.b(context);
        if (aVarB == null) {
            return false;
        }
        return f1397a.contains(aVarB.f3044a);
    }

    public static boolean n(Context context) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("checkIsAmazonDevice", true);
        z2.a aVarB = z2.b(context, bundle);
        if (aVarB == null) {
            return false;
        }
        return !f1397a.contains(aVarB.f3044a);
    }

    public static boolean o(Context context) {
        Boolean bool = f1410n;
        if (bool != null) {
            o7.b("PlatformUtils");
            return bool.booleanValue();
        }
        boolean z2 = f(context) && Build.VERSION.SDK_INT >= 34;
        Boolean boolValueOf = Boolean.valueOf(z2);
        o7.b("PlatformUtils");
        f1410n = boolValueOf;
        return z2;
    }

    public static boolean p(Context context) {
        return !z2.c(context);
    }

    public static boolean q(Context context) {
        return y6.a(context, "EncryptionStatusNamespace").a(true, "SHOULD_ENCRYPT").booleanValue();
    }

    public static boolean r(Context context) {
        return y6.a(context, "EncryptionKeyStatusNamespace").a(true, "SHOULD_ENCRYPT_ENCRYPTION_KEY_V2").booleanValue();
    }

    @SuppressLint({"NewApi"})
    public static boolean s(Context context) {
        if (!u(context)) {
            return false;
        }
        Boolean bool = f1405i;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.FALSE;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null && packageManager.hasSystemFeature("com.fireos.sdk.amazon_profile_service", 11)) {
            boolValueOf = Boolean.valueOf(packageManager.checkPermission("com.amazon.permission.SET_PROFILE", context.getPackageName()) == 0);
        }
        f1405i = boolValueOf;
        return boolValueOf.booleanValue();
    }

    @SuppressLint({"NewApi"})
    public static boolean t(Context context) {
        Boolean bool = f1404h;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = Boolean.FALSE;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null && packageManager.hasSystemFeature("com.fireos.sdk.minerva") && packageManager.hasSystemFeature("com.fireos.sdk.minerva", 2)) {
            bool2 = Boolean.TRUE;
        }
        f1404h = bool2;
        return bool2.booleanValue();
    }

    @SuppressLint({"NewApi"})
    public static boolean u(Context context) {
        Boolean bool = f1403g;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = Boolean.FALSE;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || !packageManager.hasSystemFeature("com.fireos.sdk.amazon_profile_service")) {
            if (o(context)) {
                try {
                    Class.forName("com.amazon.android.amazonprofile.AmazonProfileManager");
                    o7.b("PlatformUtils", "AmazonProfileManager is supported on Streamline devices");
                    bool2 = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    o7.d("PlatformUtils", "AmazonProfileManager is not supported on Streamline devices");
                }
            }
        } else if (packageManager.hasSystemFeature("com.fireos.sdk.amazon_profile_service", 4)) {
            bool2 = Boolean.TRUE;
        }
        f1403g = bool2;
        return bool2.booleanValue();
    }

    public static boolean v(Context context) {
        PackageManager packageManager = context.getPackageManager();
        return packageManager != null && packageManager.hasSystemFeature("com.amazon.feature.cloudstreaming");
    }

    public static boolean w(Context context) {
        Boolean boolPutIfAbsent = f1400d.get(AccountConstants.INTENT_ACTION_SESSION_USER_CHANGE_SERVICE);
        if (boolPutIfAbsent == null) {
            boolean z2 = new com.amazon.identity.auth.device.framework.p(context, false).a(0, new Intent(AccountConstants.INTENT_ACTION_SESSION_USER_CHANGE_SERVICE)).size() > 0;
            boolPutIfAbsent = f1400d.putIfAbsent(AccountConstants.INTENT_ACTION_SESSION_USER_CHANGE_SERVICE, Boolean.valueOf(z2));
            if (boolPutIfAbsent == null) {
                boolPutIfAbsent = Boolean.valueOf(z2);
            }
        }
        return boolPutIfAbsent.booleanValue();
    }
}
