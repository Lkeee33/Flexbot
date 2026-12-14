package com.amazon.identity.auth.device;

import android.content.Context;
import android.os.Build;
import com.amazon.identity.auth.device.framework.InvalidEnumValueException;
import com.amazon.identity.auth.device.framework.MAPApplicationInformationQueryer;
import com.amazon.identity.auth.device.utils.BuildConfiguration;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda42;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class z0 extends ob {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ub f3042b;

    public z0(Context context) {
        this.f3042b = ub.a(context.getApplicationContext());
    }

    public static BuildConfiguration a(Context context) {
        if (!ca.g(context)) {
            return null;
        }
        String str = Build.TYPE;
        try {
            return BuildConfiguration.fromString(str);
        } catch (InvalidEnumValueException unused) {
            NativeModuleInitializer$$ExternalSyntheticLambda42.m("Unable to determine the build type : ", str, "SSODeviceInfo");
            return BuildConfiguration.User;
        }
    }

    public static BuildConfiguration b(Context context) {
        if (!ca.g(context)) {
            return null;
        }
        String str = Build.TYPE;
        try {
            return BuildConfiguration.fromString(str);
        } catch (InvalidEnumValueException unused) {
            NativeModuleInitializer$$ExternalSyntheticLambda42.m("Unable to determine the build type : ", str, "SSODeviceInfo");
            return BuildConfiguration.User;
        }
    }

    @Override // com.amazon.identity.auth.device.ob
    public final String a() {
        String strB = MAPApplicationInformationQueryer.a(this.f3042b).b(this.f3042b.getPackageName());
        return strB == null ? d() : strB;
    }

    @Override // com.amazon.identity.auth.device.ob
    public final long b() {
        o7.b("SSODeviceInfo", "Amazon Device Info will try to get build number");
        o7.b("ClientSideAmazonPlatformDependencyImpl");
        return s2.a().f2356a;
    }

    @Override // com.amazon.identity.auth.device.ob
    public final void c() {
        o7.b("SSODeviceInfo", "Amazon Device Info will try to get device secret");
        o7.d("ClientSideAmazonPlatformDependencyImpl", "getDeviceSecret() in ClientSideAmazonPlatformDependencyImpl is called which is not expected");
    }

    @Override // com.amazon.identity.auth.device.ob
    public String d() {
        o7.b("SSODeviceInfo", "Amazon Device Info will try to get central device serial");
        return new k3(this.f3042b).a();
    }

    @Override // com.amazon.identity.auth.device.ob
    public final String f() {
        o7.b("SSODeviceInfo", "Amazon Device Info will try to get central device type");
        return new k3(this.f3042b).c();
    }

    @Override // com.amazon.identity.auth.device.ob
    public final void g() {
        synchronized (d1.class) {
        }
        o7.b("SSODeviceInfo", "This should be a 1p device, DHA is not supported");
    }
}
