package com.amazon.identity.auth.device;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Binder;
import com.amazon.identity.auth.device.framework.MAPApplicationInformationQueryer;
import com.amazon.identity.platform.setting.PlatformSettings;
import java.util.Iterator;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class sb {
    public static void a(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            activity.getPackageName();
            o7.b("SecurityHelpers");
        } else {
            if (new com.amazon.identity.auth.device.framework.p(activity, false).d(callingActivity.getPackageName())) {
                return;
            }
            o7.a("SecurityHelpers", "Package is an unauthorized caller");
            throw new SecurityException();
        }
    }

    public static void a(Context context) {
        com.amazon.identity.auth.device.framework.p pVar = new com.amazon.identity.auth.device.framework.p(context, false);
        pVar.a();
        if (pVar.a(Binder.getCallingUid())) {
            return;
        }
        o7.a("SecurityHelpers", "Unauthorized caller, the caller does not have permission or is signed with a different cert. Please check your manifest file and signature.");
        throw new SecurityException();
    }

    public static void a(ub ubVar, Intent intent, String str, m1 m1Var) {
        try {
            if ((ubVar.getPackageManager().getApplicationInfo(ubVar.getPackageName(), 0).flags & 1) == 0 || !ca.f(ubVar)) {
                if (intent.getPackage() == null && intent.getComponent() == null) {
                    if (m1Var != null) {
                        throw new IllegalStateException("We can only fire a broadcast to a user if we are a system app");
                    }
                    Iterator it = MAPApplicationInformationQueryer.a(ubVar).a().iterator();
                    while (it.hasNext()) {
                        String strF = ((com.amazon.identity.auth.device.framework.k) it.next()).f();
                        Intent intent2 = new Intent(intent);
                        intent2.setPackage(strF);
                        String.format("On 3P devices, %s sends broadcast %s", ubVar.getPackageName(), intent2);
                        o7.b("SecurityHelpers");
                        b(ubVar, intent2, str, null);
                    }
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            o7.a("SecurityHelpers", "Cannot calculate whether current app is a system app or not", e2);
        }
        o7.b("SecurityHelpers");
        b(ubVar, intent, str, m1Var);
    }

    private static void b(ub ubVar, Intent intent, String str, m1 m1Var) {
        Intent intent2;
        if (m1Var == null) {
            try {
                if (PlatformSettings.a(ubVar).a(true, "ordered.broadcast").booleanValue()) {
                    intent.getAction();
                    o7.b("SecurityHelpers");
                    ubVar.sendOrderedBroadcast(intent, str, null, null, -1, null, null);
                    return;
                } else {
                    intent.getAction();
                    o7.b("SecurityHelpers");
                    ubVar.sendBroadcast(intent, str);
                    return;
                }
            } catch (Exception e2) {
                o7.a("SecurityHelpers", "Fail to send the broadcast. " + intent.getAction(), e2, "MAPBroadcastException:" + intent.getAction());
                return;
            }
        }
        try {
            if (PlatformSettings.a(ubVar).a(true, "ordered.broadcast").booleanValue()) {
                intent.getAction();
                o7.b("SecurityHelpers");
                ubVar.sendOrderedBroadcastAsUser(intent, m1Var.b(), str, null, null, -1, null, null);
                return;
            }
            intent.getAction();
            o7.b("SecurityHelpers");
            intent2 = intent;
            try {
                ubVar.sendBroadcastAsUser(intent2, m1Var.b(), str);
            } catch (Exception e3) {
                e = e3;
                o7.a("SecurityHelpers", "Fail to send the broadcast. " + intent2.getAction(), e, "MAPBroadcastException:" + intent2.getAction());
            }
        } catch (Exception e4) {
            e = e4;
            intent2 = intent;
        }
    }
}
