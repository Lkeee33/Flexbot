package com.amazon.identity.auth.device.api;

import android.content.Context;
import android.os.Bundle;
import com.amazon.fireos.sdk.annotations.FireOsSdk;
import com.amazon.identity.auth.device.b7;
import com.amazon.identity.auth.device.ba;
import com.amazon.identity.auth.device.c7;
import com.amazon.identity.auth.device.ca;
import com.amazon.identity.auth.device.env.EnvironmentUtils;
import com.amazon.identity.auth.device.f7;
import com.amazon.identity.auth.device.g4;
import com.amazon.identity.auth.device.nd;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.p3;
import com.amazon.identity.auth.device.pc;
import com.amazon.identity.auth.device.q7;
import com.amazon.identity.auth.device.s2;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.w7;
import com.amazon.identity.auth.device.y0;
import com.amazon.identity.auth.device.z2;
import com.amazon.identity.platform.setting.PlatformSettings;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class MAPInit {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f1262c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static MAPInit f1263d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1265b;

    private MAPInit(Context context) {
        this.f1264a = context;
    }

    public static void b(MAPInit mAPInit) {
        EnvironmentUtils.toggleEnvironment(mAPInit.f1264a);
        g4.a(mAPInit.f1264a);
    }

    @FireOsSdk
    public static synchronized MAPInit getInstance(Context context) {
        b7.a(context, "context");
        MAPInit mAPInit = f1263d;
        if (mAPInit != null) {
            return mAPInit;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return new MAPInit(null);
        }
        MAPInit mAPInit2 = new MAPInit(applicationContext);
        f1263d = mAPInit2;
        return mAPInit2;
    }

    public static boolean isRunningInFunctionalTest() {
        return f1262c;
    }

    public static void setIsRunningInFunctionalTest(boolean z2) {
        f1262c = z2;
    }

    @FireOsSdk
    public synchronized void initialize() {
        try {
            Context context = this.f1264a;
            if (context == null) {
                return;
            }
            if (this.f1265b) {
                return;
            }
            this.f1265b = true;
            o7.f(context.getPackageName());
            Locale locale = Locale.ENGLISH;
            s2 s2VarA = s2.a();
            String packageName = this.f1264a.getPackageName();
            int i2 = q7.f2263f;
            o7.b("MAPInit", "Initializing MAP (" + s2VarA + ") for app " + packageName + ". MAP release version: 20251216N");
            this.f1264a.getApplicationContext();
            t7.a(this.f1264a);
            final w7 w7Var = new w7("MAPInit:initialize:NecessaryTime");
            final w7 w7Var2 = new w7("MAPInit:initialize:TotalTime");
            w7Var.e();
            w7Var2.e();
            o7.b("MAPInit", "Running MAPInit on main thread: " + pc.b());
            if (ca.p(this.f1264a)) {
                y0.a(this.f1264a).a();
            }
            pc.a(new Runnable() { // from class: com.amazon.identity.auth.device.api.MAPInit.1
                @Override // java.lang.Runnable
                public void run() {
                    PlatformSettings.a(MAPInit.this.f1264a);
                    ca.a(MAPInit.this.f1264a);
                    Context context2 = MAPInit.this.f1264a;
                    int i3 = p3.f2186g;
                    if (!z2.c(context2) || z2.f(context2)) {
                        p3.b(MAPInit.this.f1264a).c();
                    } else {
                        o7.b("CommonInfoGetter");
                    }
                    MAPInit.b(MAPInit.this);
                    nd.a().a(MAPInit.this.f1264a);
                    final MAPInit mAPInit = MAPInit.this;
                    final ba baVar = w7Var2;
                    mAPInit.getClass();
                    pc.c(new Runnable() { // from class: com.amazon.identity.auth.device.api.MAPInit.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                new f7(MAPInit.this.f1264a).a();
                            } finally {
                                baVar.a();
                            }
                        }
                    });
                    w7Var.a();
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    @FireOsSdk
    public synchronized void initialize(Bundle bundle) {
        initialize();
        if (bundle != null) {
            c7.a(bundle);
        }
    }
}
