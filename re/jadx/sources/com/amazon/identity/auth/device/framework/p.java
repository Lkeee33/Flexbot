package com.amazon.identity.auth.device.framework;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.vb;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda42;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile vb f1768f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PackageManager f1770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f1772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Set<Signature> f1773e;

    public p(Context context) {
        this(context, false);
    }

    public p(Context context, boolean z2) {
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        if (f1768f == null) {
            o7.b("TrustedPackageManager", "Trying to use default signature based package trust logic. This should be on 3P device");
            a(new vb());
        }
        this.f1772d = context;
        this.f1769a = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        this.f1770b = packageManager;
        if (z2) {
            this.f1773e = TrustedAppUtils.b(context, packageManager);
            this.f1771c = false;
        } else {
            this.f1773e = TrustedAppUtils.a(context, packageManager);
            this.f1771c = IsolatedModeSwitcher.isAppInStaticIsolatedMode(context);
        }
    }

    public static PackageInfo a(String str, int i2, PackageManager packageManager) throws PackageManager.NameNotFoundException {
        try {
            return packageManager.getPackageInfo(str, i2);
        } catch (PackageManager.NameNotFoundException e2) {
            throw e2;
        } catch (Exception e3) {
            a(e3);
            return packageManager.getPackageInfo(str, i2);
        }
    }

    public static ProviderInfo a(Uri uri, PackageManager packageManager) {
        try {
            return packageManager.resolveContentProvider(uri.getAuthority(), 0);
        } catch (Exception e2) {
            a(e2);
            return packageManager.resolveContentProvider(uri.getAuthority(), 0);
        }
    }

    public static synchronized void a(vb vbVar) {
        f1768f = vbVar;
        o7.b("TrustedPackageManager", "Setting package trust logic as: signature based package trust logic");
    }

    public static void a(Exception exc) {
        o7.c("TrustedPackageManager", "PackageManager call failed; retrying. Error Message : " + exc.getMessage(), "PackageManagerError");
    }

    private boolean c(String str) throws PackageManager.NameNotFoundException {
        Signature[] signatureArr = a(str, 64, this.f1770b).signatures;
        Set<Signature> set = this.f1773e;
        if (set != null) {
            for (Signature signature : signatureArr) {
                if (set.contains(signature)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int a(String str, Bundle bundle) {
        int iCheckSignatures;
        if (this.f1769a.equals(str)) {
            return 0;
        }
        if (this.f1771c && !bundle.getBoolean("checkIsAmazonDevice")) {
            return -3;
        }
        try {
            iCheckSignatures = this.f1770b.checkSignatures(this.f1769a, str);
        } catch (Exception e2) {
            a(e2);
            iCheckSignatures = this.f1770b.checkSignatures(this.f1769a, str);
        }
        if (iCheckSignatures == 0) {
            return 0;
        }
        if (this.f1773e == null) {
            return -3;
        }
        try {
            return !c(str) ? -3 : 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return -4;
        }
    }

    public final PackageInfo a(String str) throws PackageManager.NameNotFoundException, SecurityException {
        if (d(str)) {
            return a(str, 8, this.f1770b);
        }
        o7.a("TrustedPackageManager", "Package is not trusted");
        throw new SecurityException("Package is not trusted");
    }

    public final ProviderInfo a(Uri uri) {
        ProviderInfo providerInfoA = a(uri, this.f1770b);
        if (providerInfoA == null) {
            return null;
        }
        if (d(providerInfoA.packageName)) {
            return providerInfoA;
        }
        o7.a("TrustedPackageManager", "Package does not qualify as a trusted package.");
        return null;
    }

    public final ServiceInfo a(ComponentName componentName) throws PackageManager.NameNotFoundException {
        ServiceInfo serviceInfo;
        try {
            serviceInfo = this.f1770b.getServiceInfo(componentName, 128);
        } catch (PackageManager.NameNotFoundException e2) {
            throw e2;
        } catch (Exception e3) {
            a(e3);
            serviceInfo = this.f1770b.getServiceInfo(componentName, 128);
        }
        if (serviceInfo == null) {
            return null;
        }
        if (d(serviceInfo.packageName)) {
            return serviceInfo;
        }
        o7.a("TrustedPackageManager", "Cannot get ServiceInfo from package since it is not signed with the Amazon Cert.", new Object[0]);
        return null;
    }

    public final XmlResourceParser a(ServiceInfo serviceInfo) {
        if (serviceInfo != null) {
            return serviceInfo.loadXmlMetaData(this.f1770b, "com.amazon.dcp.sso.AccountSubAuthenticator");
        }
        o7.a("TrustedPackageManager", "PackageItemInfo cannot be null in getParserForPackage");
        return null;
    }

    public final String a() {
        Context context = this.f1772d;
        int callingUid = Binder.getCallingUid();
        try {
            return context.getPackageManager().getNameForUid(callingUid);
        } catch (Exception e2) {
            NativeModuleInitializer$$ExternalSyntheticLambda42.m("Cannot get calling package name. Error Message : ", e2.getMessage(), "TrustedPackageManager");
            Locale locale = Locale.US;
            return Transition$$ExternalSyntheticLambda2.m(callingUid, "Unknown (Uid=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public final ArrayList a(int i2, Intent intent) {
        List<ResolveInfo> listQueryIntentServices;
        try {
            listQueryIntentServices = this.f1770b.queryIntentServices(intent, i2);
        } catch (Exception e2) {
            a(e2);
            listQueryIntentServices = this.f1770b.queryIntentServices(intent, i2);
        }
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            String str = resolveInfo.serviceInfo.packageName;
            vb vbVar = f1768f;
            Context context = this.f1772d;
            vbVar.getClass();
            if (vb.a(context, str, false, new Bundle())) {
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    public final ArrayList a(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities;
        try {
            listQueryIntentActivities = this.f1770b.queryIntentActivities(intent, 0);
        } catch (Exception e2) {
            a(e2);
            listQueryIntentActivities = this.f1770b.queryIntentActivities(intent, 0);
        }
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            String str = resolveInfo.activityInfo.packageName;
            vb vbVar = f1768f;
            Context context = this.f1772d;
            vbVar.getClass();
            if (vb.a(context, str, false, new Bundle())) {
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    public final boolean a(int i2) {
        int iCheckSignatures;
        String[] packagesForUid;
        int iMyUid = Process.myUid();
        boolean z2 = true;
        if (i2 == iMyUid) {
            return true;
        }
        if (this.f1771c) {
            o7.b("TrustedPackageManager");
            return false;
        }
        try {
            iCheckSignatures = this.f1770b.checkSignatures(i2, iMyUid);
        } catch (Exception e2) {
            a(e2);
            iCheckSignatures = this.f1770b.checkSignatures(i2, iMyUid);
        }
        if (iCheckSignatures == 0) {
            return true;
        }
        if (this.f1773e == null) {
            return false;
        }
        try {
            packagesForUid = this.f1770b.getPackagesForUid(i2);
        } catch (Exception e3) {
            a(e3);
            packagesForUid = this.f1770b.getPackagesForUid(i2);
        }
        if (packagesForUid == null) {
            o7.a("TrustedPackageManager", "Package name not found for the uid");
            return false;
        }
        int length = packagesForUid.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                z2 = false;
                break;
            }
            try {
                if (c(packagesForUid[i3])) {
                    break;
                }
                i3++;
            } catch (PackageManager.NameNotFoundException unused) {
                o7.a("TrustedPackageManager", "Package name not found");
            }
        }
        if (!z2) {
            Locale locale = Locale.US;
            o7.a("TrustedPackageManager", "Other uid and my uid are do not have matching signatures (result: " + iCheckSignatures + "). The trusted app check also failed.");
        }
        return z2;
    }

    public final Resources b(String str) throws PackageManager.NameNotFoundException {
        vb vbVar = f1768f;
        Context context = this.f1772d;
        vbVar.getClass();
        if (!vb.a(context, str, false, new Bundle())) {
            return null;
        }
        try {
            return this.f1770b.getResourcesForApplication(str);
        } catch (PackageManager.NameNotFoundException e2) {
            throw e2;
        } catch (Exception e3) {
            a(e3);
            return this.f1770b.getResourcesForApplication(str);
        }
    }

    public final HashSet b() {
        List<PackageInfo> installedPackages;
        try {
            installedPackages = this.f1770b.getInstalledPackages(0);
        } catch (Exception e2) {
            a(e2);
            installedPackages = this.f1770b.getInstalledPackages(0);
        }
        HashSet hashSet = new HashSet();
        for (PackageInfo packageInfo : installedPackages) {
            String str = packageInfo.packageName;
            vb vbVar = f1768f;
            Context context = this.f1772d;
            vbVar.getClass();
            if (vb.a(context, str, false, new Bundle())) {
                hashSet.add(packageInfo.packageName);
            }
        }
        return hashSet;
    }

    public final boolean b(String str, Bundle bundle) {
        vb vbVar = f1768f;
        Context context = this.f1772d;
        vbVar.getClass();
        return vb.a(context, str, true, bundle);
    }

    public final ArrayList c() {
        ProviderInfo[] providerInfoArr;
        ApplicationInfo applicationInfo;
        ArrayList arrayList = new ArrayList();
        Iterator it = b().iterator();
        while (it.hasNext()) {
            try {
                PackageInfo packageInfoA = a((String) it.next(), 8, this.f1770b);
                if (packageInfoA != null && (providerInfoArr = packageInfoA.providers) != null) {
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        if (providerInfo != null && providerInfo.enabled && (applicationInfo = providerInfo.applicationInfo) != null && applicationInfo.enabled) {
                            arrayList.add(providerInfo);
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                o7.b("TrustedPackageManager", "Caught NameNotFoundException querying for package that existed a moment ago", e2);
            }
        }
        return arrayList;
    }

    public final boolean d(String str) {
        vb vbVar = f1768f;
        Context context = this.f1772d;
        vbVar.getClass();
        return vb.a(context, str, true, new Bundle());
    }
}
