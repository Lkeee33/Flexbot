package com.amazon.identity.platform.setting;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.identity.auth.device.ca;
import com.amazon.identity.auth.device.mc;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class PlatformSettings {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static PlatformSettings f3103c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private mc f3104a = new mc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3105b;

    /* JADX INFO: compiled from: DCP */
    public enum Namespace {
        DeviceGlobal,
        Default
    }

    public PlatformSettings(Context context) {
        this.f3105b = context;
    }

    public static synchronized PlatformSettings a(Context context) {
        PlatformSettings platformSettings = f3103c;
        if (platformSettings != null) {
            return platformSettings;
        }
        PlatformSettings platformSettings2 = new PlatformSettings(context);
        f3103c = platformSettings2;
        return platformSettings2;
    }

    public final Boolean a(boolean z2, String str) {
        String strA = this.f3104a.a(str);
        return TextUtils.isEmpty(strA) ? Boolean.valueOf(z2) : Boolean.valueOf(Boolean.parseBoolean(strA));
    }

    public final String a(String str, String str2) {
        String strA = ca.g() ? this.f3104a.a(this.f3105b.getApplicationContext(), str) : this.f3104a.a(str);
        return TextUtils.isEmpty(strA) ? str2 : strA;
    }
}
