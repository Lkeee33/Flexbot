package com.amazon.identity.auth.device;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class rc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final AtomicBoolean f2336b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f2337c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2338a;

    public rc(ub ubVar) {
        this.f2338a = ubVar;
    }

    public static void a() {
        f2336b.get();
    }

    public static void b() {
        f2336b.get();
    }

    public final boolean a(String str, String str2, Set<String> set) {
        if (TextUtils.equals(str, d8.b(this.f2338a).a(MultipleAccountManager.PrimaryUserMappingType.createPrimaryMappingForProfile(m1.a())))) {
            return true;
        }
        if (set.contains(str)) {
            f2336b.get();
            o7.b("TokenAccessInterceptor");
            o7.a("TokenAccessInterceptor", "App(Unknown) fetching token (key: " + str2 + ") for a different android user is forbidden. Please contact MOBI team if you do have a valid use case for cross user token fetch", new Throwable());
        } else {
            o7.b("TokenAccessInterceptor");
        }
        return false;
    }
}
