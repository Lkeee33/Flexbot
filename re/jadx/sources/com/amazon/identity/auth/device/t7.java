package com.amazon.identity.auth.device;

import android.content.Context;
import android.os.Bundle;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.diagnose.MAPCommonError;
import com.amazon.minerva.client.thirdparty.api.MetricEvent;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f2596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Boolean f2597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile Boolean f2598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f2599d = "yes".equals(new mc().a("com.amazon.map.verbose.metrics"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f2600e = 0;

    /* JADX INFO: compiled from: DCP */
    public class a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ba f2601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callback f2602b;

        public a(ba baVar, Callback callback) {
            this.f2601a = baVar;
            this.f2602b = callback;
        }

        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onError(Bundle bundle) {
            this.f2601a.a();
            Callback callback = this.f2602b;
            if (callback != null) {
                callback.onError(bundle);
            }
        }

        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onSuccess(Bundle bundle) {
            this.f2601a.a();
            Callback callback = this.f2602b;
            if (callback != null) {
                callback.onSuccess(bundle);
            }
        }
    }

    public static Callback a(Callback callback, wc wcVar, MAPAccountManager.RegistrationError registrationError) {
        return new u7(callback, registrationError, null, wcVar, null, true);
    }

    public static Callback a(ba baVar, Callback callback) {
        return new a(baVar, callback);
    }

    public static Callback a(wc wcVar, Callback callback) {
        return new u7(callback, MAPAccountManager.RegistrationError.UNRECOGNIZED, null, wcVar, null, false);
    }

    public static Callback a(wc wcVar, Callback callback, com.amazon.identity.auth.device.token.d dVar) {
        return new u7(callback, MAPAccountManager.RegistrationError.UNRECOGNIZED, null, wcVar, dVar, false);
    }

    public static Callback a(wc wcVar, Callback callback, ub ubVar) {
        return new u7(callback, MAPAccountManager.RegistrationError.UNRECOGNIZED, ubVar, wcVar, null, false);
    }

    public static Callback a(wc wcVar, Callback callback, ub ubVar, boolean z2) {
        return new u7(callback, MAPAccountManager.RegistrationError.UNRECOGNIZED, ubVar, wcVar, null, z2);
    }

    public static v7.b<?> a() {
        if (f2596a == null) {
            return v7.b();
        }
        if (c()) {
            return v7.c();
        }
        return b(f2596a) ? v7.d() : v7.b();
    }

    public static void a(Context context) {
        f2596a = context.getApplicationContext();
    }

    public static void a(String str) {
        a().a(str).a(qb.f2277a).build().e();
    }

    public static void a(String str, String str2) {
        a().a(str).a(qb.f2277a).e(str2).build().e();
    }

    public static ba b(String str, String str2) {
        w7 w7Var = new w7(a(), Exif$$ExternalSyntheticOutline0.m(str, ":", str2));
        w7Var.e();
        return w7Var;
    }

    public static void b() {
        if (f2596a != null) {
            if (c()) {
                s5.a(f2596a);
            } else if (b(f2596a)) {
                com.amazon.identity.platform.metric.minerva.client.c.a(f2596a);
            }
        }
    }

    public static boolean b(Context context) {
        Boolean bool = f2597b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = Boolean.FALSE;
        try {
            int i2 = MetricEvent.$r8$clinit;
            if (!(ca.n(context) ? true : ca.e()) || r7.a(context, context.getPackageName(), "MinervaForceThirdParty").booleanValue()) {
                try {
                    bool2 = Boolean.TRUE;
                    o7.b("MetricsHelper", "ThirdParty Minerva metrics is supported");
                } catch (ClassNotFoundException unused) {
                    MAPCommonError.MinervaIntegrationError.addContextLog("Minerva version too low, please integrate with AmazonMinervaAndroid3rdParty version 1.1 or higher");
                }
            } else {
                MAPCommonError.MinervaIntegrationError.addContextLog("You are using Amazon Minerva third party library on Amazon device!!!! Please use Minerva phoenix SDK: \nhttps://wiki.labcollab.net/confluence/display/FIREOS/FOS+5+SDK+to+Phoenix+SDK+Transition+Checklist#FOS5SDKtoPhoenixSDKTransitionChecklist-STEP2-AdddependenciesonthePhoenixSDK");
            }
        } catch (ClassNotFoundException unused2) {
            o7.d("MetricsHelper", "ThirdParty DCP metrics not supported");
        }
        f2597b = bool2;
        if (!f2597b.booleanValue() && !ca.f(context)) {
            MAPCommonError mAPCommonError = MAPCommonError.PandaForbiddenError;
            o7.d("MetricsHelper", "ThirdParty Metrics component is not integrated. Please integrate with latest metrics component.");
        }
        return bool2.booleanValue();
    }

    public static ba c(String str, String str2) {
        return f2599d ? b(str, str2) : new ba.a();
    }

    public static boolean c() {
        Boolean bool = f2598c;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = Boolean.FALSE;
        if (ca.t(f2596a)) {
            try {
                Class.forName("com.amazon.minerva.client.api.MetricEvent");
                bool2 = Boolean.TRUE;
                o7.b("MetricsHelper", "FireOS Minerva metrics is supported");
            } catch (ClassNotFoundException unused) {
                o7.d("MetricsHelper", "FireOS Minerva metrics not supported");
            }
        } else {
            o7.d("MetricsHelper", "FireOS Minerva metrics not supported on this device.");
        }
        f2598c = bool2;
        if (!f2598c.booleanValue() && ca.f(f2596a)) {
            MAPCommonError mAPCommonError = MAPCommonError.PandaForbiddenError;
            o7.d("MetricsHelper", "FireOS Metrics component is not integrated. Please integrate with latest metrics component.");
        }
        return bool2.booleanValue();
    }
}
