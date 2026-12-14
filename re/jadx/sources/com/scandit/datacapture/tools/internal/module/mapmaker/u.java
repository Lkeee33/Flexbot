package com.scandit.datacapture.tools.internal.module.mapmaker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes19.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3184s f7632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f7633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ u[] f7634c;

    static {
        C3184s c3184s = new C3184s();
        f7632a = c3184s;
        t tVar = new t();
        f7633b = tVar;
        f7634c = new u[]{c3184s, tVar};
    }

    public u(String str, int i2) {
        super(str, i2);
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f7634c.clone();
    }

    public abstract AbstractC3171e a();
}
