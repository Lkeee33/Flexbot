package com.amazon.identity.auth.device.framework;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.bootstrapSSO.BootstrapSSOService;
import com.amazon.identity.auth.device.ca;
import com.amazon.identity.auth.device.da;
import com.amazon.identity.auth.device.features.Feature;
import com.amazon.identity.auth.device.n3;
import com.amazon.identity.auth.device.o3;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.r7;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.xb;
import com.amazon.identity.auth.device.y6;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class IsolatedModeSwitcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile Boolean f1657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile Boolean f1658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile Boolean f1659c;

    private IsolatedModeSwitcher() {
    }

    public static synchronized boolean clientDrivenSwitchAppToIsolatedMode(Context context) {
        if (isAppInSealedIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher", "Sealed isolation mode cannot be switched to client driven runtime isolation mode anymore.");
            return false;
        }
        if (!doesAppSupportClientDrivenRuntimeIsolation(context)) {
            return false;
        }
        if (!ca.p(context)) {
            o7.b("IsolatedModeSwitcher");
            return false;
        }
        if (isAppInRuntimeIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher");
            return false;
        }
        try {
            switchAppToIsolatedMode(context);
            return true;
        } catch (Exception e2) {
            o7.a("IsolatedModeSwitcher", "An error occurred while switching isolation modes", e2);
            return false;
        }
    }

    public static synchronized boolean clientDrivenSwitchAppToSSOMode(Context context) {
        if (isAppInSealedIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher", "Sealed isolation mode cannot be switched to client driven sso mode anymore.");
            return false;
        }
        if (!doesAppSupportClientDrivenRuntimeIsolation(context)) {
            return false;
        }
        if (!ca.p(context)) {
            o7.b("IsolatedModeSwitcher");
            return false;
        }
        if (!isAppInRuntimeIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher");
            return false;
        }
        try {
            switchAppToSSOMode(context);
            return true;
        } catch (Exception e2) {
            o7.a("IsolatedModeSwitcher", "An error occurred while switching isolation modes", e2);
            return false;
        }
    }

    private static synchronized void doSwitchAppToSealedIsolatedMode(Context context) {
        o7.b("IsolatedModeSwitcher", "The application is being switching to sealed isolated mode.");
        com.amazon.identity.auth.accounts.e eVarB = com.amazon.identity.auth.accounts.e.b(context);
        ArrayList arrayListA = eVarB.a(eVarB.a());
        writeSealedIsolatedModeStateIntoStorage(context);
        preActionOnSwitch(context, true);
        com.amazon.identity.auth.device.features.a.a(new com.amazon.identity.auth.device.features.b(context)).a(Feature.IsolateApplication, context);
        xb.a(context);
        f1657a = null;
        f1659c = null;
        f1658b = null;
        o3.b(context).a();
        o7.b("IsolatedModeSwitcher", "Finish generating local common info (version: %d) for sealed isolated mode.", 1);
        sendAccountRemovalBroadCastToSelf(context, arrayListA);
        o7.b("IsolatedModeSwitcher", "The application is sealed to isolated mode, until uninstall/reinstall or clean the app data");
    }

    private static boolean doesAppNeedToSwitchToSSOMode(Context context) {
        if (!isAppInRuntimeIsolatedMode(context) || com.amazon.identity.auth.accounts.e.b(context).b(context.getPackageName()) != null) {
            return false;
        }
        o7.b("IsolatedModeSwitcher", "No account detected in isolated mode.");
        return true;
    }

    public static boolean doesAppSupportClientDrivenRuntimeIsolation(Context context) {
        if (isAppInSealedIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher", "Sealed isolation mode does not support client driven runtime isolation mode anymore.");
            return false;
        }
        boolean zBooleanValue = r7.a(context, context.getPackageName(), "Client_App_Driven_Runtime_Isolation").booleanValue();
        if (zBooleanValue) {
            o7.b("IsolatedModeSwitcher", "App supports client driven runtime isolation.");
            return zBooleanValue;
        }
        o7.b("IsolatedModeSwitcher", "App does not support client driven runtime isolation.");
        return zBooleanValue;
    }

    public static boolean doesAppSupportRuntimeIsolatedMode(Context context) {
        if (f1657a == null) {
            f1657a = Boolean.valueOf((TextUtils.isEmpty(r7.b(context, context.getPackageName(), "MAPRuntimeIsolateForAccountPool")) || isAppInSealedIsolatedMode(context)) ? false : true);
        }
        if (f1657a.booleanValue()) {
            o7.b("IsolatedModeSwitcher", "Application supports runtime isolated mode switch.");
        }
        return f1657a.booleanValue();
    }

    public static synchronized boolean isAppInIsolatedMode(Context context) {
        if (isAppInStaticIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher", "The application is in static isolated mode");
            return true;
        }
        if (isAppInRuntimeIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher", "The application is in runtime isolated mode");
            return true;
        }
        if (!isAppInSealedIsolatedMode(context)) {
            return false;
        }
        o7.b("IsolatedModeSwitcher", "The application is switched to sealed isolated mode");
        return true;
    }

    public static boolean isAppInRuntimeIsolatedMode(Context context) {
        if (isAppInSealedIsolatedMode(context) || !(doesAppSupportRuntimeIsolatedMode(context) || doesAppSupportClientDrivenRuntimeIsolation(context))) {
            return false;
        }
        boolean zBooleanValue = new y6(context, "runtime_isolated_mode").a(false, "isolated").booleanValue();
        o7.b("IsolatedModeSwitcher", "Restoring current runtime isolated mode: " + zBooleanValue);
        return zBooleanValue;
    }

    public static synchronized boolean isAppInSealedIsolatedMode(Context context) {
        try {
            if (f1658b == null) {
                f1658b = new y6(context, "runtime_isolated_mode").a(false, "sealed_isolated");
                o7.b("IsolatedModeSwitcher", "Current sealed isolated mode: " + f1658b);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1658b.booleanValue();
    }

    public static boolean isAppInStaticIsolatedMode(Context context) {
        if (r7.a(context, context.getPackageName(), "MAPIsolateApplication").booleanValue()) {
            return true;
        }
        if (f1659c != null) {
            return f1659c.booleanValue();
        }
        String packageName = context.getPackageName();
        ArrayList<String> arrayList = new ArrayList();
        String strB = r7.b(context, packageName, "MAPIsolateApplicationOnDevice");
        if (!TextUtils.isEmpty(strB)) {
            for (String str : strB.split("\\|")) {
                arrayList.add(str);
            }
        }
        if (n3.a(arrayList)) {
            return false;
        }
        da daVar = new da(context);
        o7.b("IsolatedModeSwitcher", "App needs isolation on devices: " + arrayList);
        for (String str2 : arrayList) {
            if (str2.equalsIgnoreCase("FireOS")) {
                if ((ca.n(context) ? true : ca.e()) && ca.n(context)) {
                    return setAppInStaticIsolatedModeAndReturn(true, "FireOS");
                }
            }
            if (str2.equalsIgnoreCase("Canary") && daVar.f()) {
                return setAppInStaticIsolatedModeAndReturn(true, "Canary");
            }
            if (str2.equalsIgnoreCase("Grover") && daVar.j()) {
                return setAppInStaticIsolatedModeAndReturn(true, "Grover");
            }
            if (str2.equalsIgnoreCase("3P") && daVar.s()) {
                return setAppInStaticIsolatedModeAndReturn(true, "3P");
            }
        }
        return setAppInStaticIsolatedModeAndReturn(false, null);
    }

    private static void preActionOnSwitch(Context context, boolean z2) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) BootstrapSSOService.class), z2 ? 2 : 1, 1);
        } catch (IllegalArgumentException unused) {
            o7.a("Component Class %s not found in manifest", "BootstrapSSOService");
        }
    }

    private static void sendAccountRemovalBroadCastToSelf(Context context, List<com.amazon.identity.auth.accounts.e.f> list) {
        com.amazon.identity.auth.accounts.e eVarB = com.amazon.identity.auth.accounts.e.b(context);
        Set<String> setA = eVarB.a();
        ArrayList arrayList = new ArrayList();
        for (com.amazon.identity.auth.accounts.e.f fVar : list) {
            if (!((HashSet) setA).contains(fVar.a())) {
                arrayList.add(fVar);
            }
        }
        eVarB.a(arrayList, context.getPackageName(), new Bundle());
    }

    private static boolean setAppInStaticIsolatedModeAndReturn(boolean z2, String str) {
        if (z2 && !TextUtils.isEmpty(str)) {
            Locale locale = Locale.ENGLISH;
            o7.b("IsolatedModeSwitcher", "Current platform is " + str + ", entering static isolation mode");
        }
        f1659c = Boolean.valueOf(z2);
        return z2;
    }

    private static synchronized void switchAppToIsolatedMode(Context context) {
        o7.b("IsolatedModeSwitcher", "The application is entering isolated mode.");
        preActionOnSwitch(context, true);
        writeIsolatedModeStateIntoStorage(context, true);
        com.amazon.identity.auth.device.features.a.a(new com.amazon.identity.auth.device.features.b(context)).a(Feature.IsolateApplication, context);
        xb.a(context);
        o3.b(context).a();
        o7.b("IsolatedModeSwitcher", "Finish generating local common info (version: %d) for isolated mode.", 1);
    }

    public static synchronized void switchAppToIsolatedModeIfNecessary(Context context, String str) {
        if (isAppInSealedIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher", "Sealed isolation mode cannot be switched to runtime isolation mode anymore.");
            return;
        }
        if (doesAppSupportRuntimeIsolatedMode(context)) {
            if (!TextUtils.isEmpty(str)) {
                String strB = r7.b(context, context.getPackageName(), "MAPRuntimeIsolateForAccountPool");
                o7.a("The account is in account pool: %s. Runtime isolated mode needed for account pool: %s.", str, strB);
                if (!TextUtils.equals(str, strB)) {
                    o7.b("IsolatedModeSwitcher", "Keep application in SSO mode.");
                    return;
                }
                switchAppToIsolatedMode(context);
                t7.a("EnterRuntimeIsolatedMode:" + strB);
            }
        }
    }

    public static synchronized void switchAppToSSOMode(Context context) {
        o7.b("IsolatedModeSwitcher", "The application is entering SSO mode.");
        preActionOnSwitch(context, false);
        writeIsolatedModeStateIntoStorage(context, false);
        com.amazon.identity.auth.device.features.a.a(new com.amazon.identity.auth.device.features.b(context)).a(Feature.IsolateApplication, context);
        xb.a(context);
        t7.a("ExitRuntimeIsolatedMode");
    }

    public static synchronized void switchAppToSSOModeIfNecessary(Context context) {
        try {
            if (doesAppNeedToSwitchToSSOMode(context)) {
                switchAppToSSOMode(context);
            } else {
                o7.b("IsolatedModeSwitcher");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized boolean switchAppToSealedIsolatedMode(Context context) {
        if (!ca.p(context)) {
            o7.b("IsolatedModeSwitcher");
            return false;
        }
        if (isAppInStaticIsolatedMode(context)) {
            context.getPackageName();
            o7.b("IsolatedModeSwitcher");
            return false;
        }
        if (isAppInSealedIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher");
            return false;
        }
        if (isAppInRuntimeIsolatedMode(context)) {
            o7.b("IsolatedModeSwitcher", "Runtime isolation mode isswitching to sealed isolation mode", "RuntimeToSealedIsolation");
        }
        try {
            doSwitchAppToSealedIsolatedMode(context);
            o7.b("IsolatedModeSwitcher", "Successfully switch to sealed isolation mode");
            return true;
        } catch (Exception e2) {
            o7.a("IsolatedModeSwitcher", "An error occurred while switching to seled isolation mode", e2);
            return false;
        }
    }

    private static void writeIsolatedModeStateIntoStorage(Context context, boolean z2) {
        new y6(context, "runtime_isolated_mode").a("isolated", Boolean.valueOf(z2));
    }

    private static synchronized void writeSealedIsolatedModeStateIntoStorage(Context context) {
        y6 y6Var = new y6(context, "runtime_isolated_mode");
        Boolean bool = Boolean.TRUE;
        y6Var.a("sealed_isolated", bool);
        f1658b = bool;
    }
}
