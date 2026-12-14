package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import android.text.TextUtils;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class v7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f2884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Long f2885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Double f2886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Boolean f2887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f2888j = "20251216N";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f2889k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f2890l;

    /* JADX INFO: compiled from: DCP */
    public static abstract class a<T extends v7> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f2891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f2892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f2893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f2894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f2895e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f2896f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Long f2897g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Double f2898h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Boolean f2899i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f2900j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        StringBuilder f2901k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        x7 f2902l;

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> a(x7 x7Var) {
            this.f2902l = x7Var;
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> a(Boolean bool) {
            this.f2899i = bool;
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> a(Double d2) {
            this.f2898h = d2;
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> a(Long l2) {
            this.f2897g = l2;
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> a(String str) {
            this.f2891a = str;
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> a(String str, Double d2) {
            StringBuilder sb = this.f2901k;
            if (sb == null) {
                StringBuilder sb2 = new StringBuilder(str);
                this.f2901k = sb2;
                sb2.append("=");
                sb2.append(d2);
                return this;
            }
            sb.append(",");
            sb.append(str);
            sb.append("=");
            sb.append(d2);
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final String a() {
            StringBuilder sb = this.f2901k;
            return sb == null ? "" : sb.toString();
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b b() {
            this.f2895e = "Device_Category";
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> b(String str) {
            this.f2893c = str;
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final T build() {
            return (T) c();
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> c(String str) {
            this.f2896f = str;
            return this;
        }

        public abstract T c();

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> d(String str) {
            StringBuilder sb = this.f2901k;
            if (sb == null) {
                this.f2901k = new StringBuilder(str);
                return this;
            }
            sb.append(",");
            sb.append(str);
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> e(String str) {
            this.f2894d = str;
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> f(String str) {
            this.f2892b = str;
            return this;
        }

        @Override // com.amazon.identity.auth.device.v7.b
        public final b<T> g(String str) {
            this.f2900j = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: DCP */
    public interface b<T extends v7> {
        b<T> a(x7 x7Var);

        b<T> a(Boolean bool);

        b<T> a(Double d2);

        b<T> a(Long l2);

        b<T> a(String str);

        b<T> a(String str, Double d2);

        String a();

        b b();

        b<T> b(String str);

        T build();

        b<T> c(String str);

        b<T> d(String str);

        b<T> e(String str);

        b<T> f(String str);

        b<T> g(String str);
    }

    public v7(String str, String str2, String str3, String str4, String str5, String str6, Long l2, Double d2, Boolean bool, String str7, String str8) {
        this.f2879a = str;
        this.f2880b = str2;
        this.f2881c = str3;
        this.f2882d = str4;
        this.f2883e = str5;
        this.f2884f = str6;
        this.f2885g = l2;
        this.f2886h = d2;
        this.f2887i = bool;
        this.f2890l = str8;
        this.f2889k = TextUtils.isEmpty(str7) ? o7.a() : str7;
    }

    public static aa.a b() {
        return new aa.a();
    }

    public static d7.a c() {
        return new d7.a();
    }

    public static p7.a d() {
        return new p7.a();
    }

    public final String a() {
        return this.f2889k;
    }

    public abstract void e();

    public final String toString() {
        StringBuilder sb = new StringBuilder("MinervaMetricEvent{eventName='");
        sb.append(this.f2879a);
        sb.append("', subEventName='");
        sb.append(this.f2880b);
        sb.append("', reasonCode='");
        sb.append(this.f2881c);
        sb.append("', url='");
        sb.append(this.f2882d);
        sb.append("', configKey='");
        sb.append(this.f2883e);
        sb.append("', configValue='");
        sb.append(this.f2884f);
        sb.append("', count=");
        sb.append(this.f2885g);
        sb.append(", durationMs=");
        sb.append(this.f2886h);
        sb.append(", success=");
        sb.append(this.f2887i);
        sb.append(", mapVersion='");
        sb.append(this.f2888j);
        sb.append("', clientIdentifier='");
        sb.append(this.f2889k);
        sb.append("', counters='");
        return G$$ExternalSyntheticOutline0.m(sb, this.f2890l, "'}");
    }
}
