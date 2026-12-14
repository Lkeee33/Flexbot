package com.amazon.identity.auth.device;

import android.accounts.AccountManager;
import android.accounts.AuthenticatorDescription;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.utils.AccountConstants;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicReference<fd<a>> f3043a = new AtomicReference<>(null);

    /* JADX INFO: compiled from: DCP */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3044a;

        public a(String str) {
            this.f3044a = str;
        }
    }

    public static AuthenticatorDescription a(Context context, boolean z2) {
        boolean zA;
        for (AuthenticatorDescription authenticatorDescription : AccountManager.get(context).getAuthenticatorTypes()) {
            if (AccountConstants.AMAZON_ACCOUNT_TYPE.equals(authenticatorDescription.type)) {
                String str = authenticatorDescription.packageName;
                Bundle bundle = new Bundle();
                bundle.putString("central_package_name", str);
                bundle.putBoolean("ignore_isolation_mode", z2);
                zA = l3.a(context, bundle);
            } else {
                zA = false;
            }
            if (zA) {
                o7.b("CentralApkUtils");
                return authenticatorDescription;
            }
        }
        o7.b("CentralApkUtils", "Cannot find amazon authenticator. returning null");
        return null;
    }

    public static fd<a> a(Context context) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("skip_security_check", true);
        bundle.putBoolean("detect_new_central_apk", true);
        return a(context, bundle);
    }

    private static fd<a> a(Context context, Bundle bundle) {
        ProviderInfo providerInfoA = com.amazon.identity.auth.device.framework.p.a(w5.f2930i, context.getPackageManager());
        Integer numValueOf = null;
        if (providerInfoA != null) {
            if (ca.j(context)) {
                return new fd<>(null);
            }
            if (bundle.getBoolean("skip_security_check", false)) {
                o7.b("CentralApkUtils");
                try {
                    numValueOf = Integer.valueOf(context.getPackageManager().getPackageInfo(providerInfoA.packageName, 0).versionCode);
                } catch (PackageManager.NameNotFoundException unused) {
                    o7.b("VersionUtils");
                }
                String.format(Locale.ENGLISH, "Retrieved central APK info from package manager using content provider %s without verifying signature. The package name is : %s and version is: %d.", w5.f2930i, providerInfoA.packageName, numValueOf);
                o7.b("CentralApkUtils");
                return new fd<>(new a(providerInfoA.packageName));
            }
            String str = providerInfoA.packageName;
            Bundle bundle2 = new Bundle();
            bundle2.putString("central_package_name", str);
            bundle2.putBoolean("ignore_isolation_mode", true);
            if (bundle.getBoolean("checkIsAmazonDevice")) {
                bundle2.putBoolean("checkIsAmazonDevice", true);
            }
            if (l3.a(context, bundle2)) {
                try {
                    numValueOf = Integer.valueOf(context.getPackageManager().getPackageInfo(providerInfoA.packageName, 0).versionCode);
                } catch (PackageManager.NameNotFoundException unused2) {
                    o7.b("VersionUtils");
                }
                String.format(Locale.ENGLISH, "Retrieved central APK info from package manager using content provider %s. The package name is : %s and version is: %d.", w5.f2930i, providerInfoA.packageName, numValueOf);
                o7.b("CentralApkUtils");
                return new fd<>(new a(providerInfoA.packageName));
            }
        }
        if (bundle.getBoolean("detect_new_central_apk", false)) {
            o7.b("CentralApkUtils", "No central apk detected. This should be a 3P device or under work profile on Streamline devices.");
            return new fd<>(null);
        }
        AuthenticatorDescription authenticatorDescriptionA = a(context, true);
        if (authenticatorDescriptionA == null) {
            o7.b("CentralApkUtils", "No central apk detected. This should be a 3P device.");
            return new fd<>(null);
        }
        String str2 = authenticatorDescriptionA.packageName;
        try {
            numValueOf = Integer.valueOf(context.getPackageManager().getPackageInfo(str2, 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused3) {
            o7.b("VersionUtils");
        }
        Locale locale = Locale.ENGLISH;
        StringBuilder sb = new StringBuilder("Retrieved central APK info from account manager using account authenticator. The package name is: ");
        sb.append(str2);
        sb.append(" and version is: ");
        sb.append(numValueOf);
        o7.b("CentralApkUtils");
        return new fd<>(new a(str2));
    }

    private static boolean a(Context context, a aVar) {
        boolean zEquals = TextUtils.equals(context.getPackageName(), aVar.f3044a);
        if (!zEquals) {
            o7.b("CentralApkUtils");
        }
        return zEquals;
    }

    public static a b(Context context) {
        if (ca.c(ub.a(context))) {
            return null;
        }
        if (f3043a.get() == null) {
            f3043a.compareAndSet(null, a(context, new Bundle()));
        }
        return f3043a.get().b();
    }

    public static a b(Context context, Bundle bundle) {
        return a(context, bundle).b();
    }

    public static boolean c(Context context) {
        return b(context) != null;
    }

    public static boolean d(Context context) {
        return b(context, new Bundle()) != null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0055 A[RETURN] */
    public static boolean e(Context context) {
        boolean zA;
        for (AuthenticatorDescription authenticatorDescription : AccountManager.get(context).getAuthenticatorTypes()) {
            if (AccountConstants.AMAZON_ACCOUNT_TYPE.equals(authenticatorDescription.type)) {
                String str = authenticatorDescription.packageName;
                Bundle bundle = new Bundle();
                bundle.putString("central_package_name", str);
                bundle.putBoolean("ignore_isolation_mode", true);
                zA = l3.a(context, bundle);
            } else {
                zA = false;
            }
            if (zA) {
                o7.b("CentralApkUtils", "SSO was found in package " + authenticatorDescription.packageName);
                if (authenticatorDescription != null) {
                    return true;
                }
                return false;
            }
        }
        o7.b("CentralApkUtils", "Cannot find amazon authenticator. returning null");
        authenticatorDescription = null;
        if (authenticatorDescription != null) {
            return true;
        }
        return false;
    }

    public static boolean f(Context context) {
        a aVarB = b(context);
        if (aVarB == null) {
            return false;
        }
        return a(context, aVarB);
    }

    public static boolean g(Context context) {
        a aVarB = b(context);
        if (aVarB == null) {
            return true;
        }
        return a(context, aVarB);
    }

    public static boolean h(Context context) {
        return Build.VERSION.SDK_INT >= 34 && "com.amazon.imp".equals(context.getPackageName());
    }
}
