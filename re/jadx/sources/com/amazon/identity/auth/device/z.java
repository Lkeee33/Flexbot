package com.amazon.identity.auth.device;

import android.text.TextUtils;
import com.amazon.identity.auth.device.storage.BackwardsCompatiableDataStorage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f3039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, String> f3040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.amazon.identity.auth.device.storage.f f3041d;

    public z(String str, Map map, Map map2, BackwardsCompatiableDataStorage backwardsCompatiableDataStorage) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("AccountData directedId cannot be null");
        }
        this.f3038a = str;
        if (map == null) {
            this.f3039b = new HashMap();
        } else {
            this.f3039b = map;
        }
        if (map2 == null) {
            this.f3040c = new HashMap();
        } else {
            this.f3040c = map2;
        }
        this.f3041d = backwardsCompatiableDataStorage;
    }

    public final String a() {
        return this.f3038a;
    }

    public final String a(String str) {
        com.amazon.identity.auth.device.storage.f fVar;
        String str2 = this.f3040c.get(str);
        return (str2 != null || (fVar = this.f3041d) == null) ? str2 : fVar.d(this.f3038a, str);
    }

    public final void a(String str, String str2) {
        this.f3040c.put(str, str2);
    }

    public final String b(String str) {
        com.amazon.identity.auth.device.storage.f fVar;
        String str2 = this.f3039b.get(str);
        return (str2 != null || (fVar = this.f3041d) == null) ? str2 : fVar.e(this.f3038a, str);
    }

    public final Map<String, String> b() {
        return this.f3040c;
    }

    public final void b(String str, String str2) {
        this.f3039b.put(str, str2);
    }

    public final Map<String, String> c() {
        return this.f3039b;
    }
}
