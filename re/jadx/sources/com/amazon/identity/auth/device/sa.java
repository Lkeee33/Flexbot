package com.amazon.identity.auth.device;

import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f2379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f2380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f2381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f2382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ra f2383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i2 f2384m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f2385n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f2386o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f2387p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f2388q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f2389r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map<String, String> f2390s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList f2391t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private JSONArray f2392u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f2393v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HashMap f2394w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f2395x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2396y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MAPAgeClassificationManager.AgeClassification f2397z;

    public sa(i2 i2Var, ra raVar) {
        this(null, null, null, 0, null, null, null, null, null, null, i2Var, raVar);
    }

    public sa(ra raVar) {
        this(null, null, null, 0, null, null, null, null, null, null, null, raVar);
    }

    public sa(String str) {
        this.f2392u = new JSONArray();
        this.f2395x = str;
    }

    public sa(String str, String str2, String str3, int i2, String str4, String str5, ra raVar) {
        this(str, str2, str3, i2, null, str4, null, null, null, str5, null, raVar);
    }

    private sa(String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, i2 i2Var, ra raVar) {
        this.f2392u = new JSONArray();
        this.f2372a = str;
        this.f2373b = str2;
        this.f2374c = str3;
        this.f2375d = i2;
        this.f2376e = str4;
        this.f2377f = str5;
        this.f2378g = str6;
        this.f2379h = str7;
        this.f2391t = new ArrayList();
        this.f2394w = new HashMap();
        this.f2380i = str8;
        this.f2382k = str9;
        this.f2390s = null;
        this.f2384m = i2Var;
        this.f2383l = raVar;
    }

    public sa(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, null, null, 0, str2, str3, str4, str5, str6, null, null, null);
    }

    public final String a() {
        return this.f2374c;
    }

    public final void a(int i2) {
        this.f2375d = i2;
    }

    public final void a(long j2) {
        this.f2393v = j2;
    }

    public final void a(MAPAgeClassificationManager.AgeClassification ageClassification) {
        this.f2397z = ageClassification;
    }

    public final void a(String str) {
        this.f2374c = str;
    }

    public final void a(ArrayList arrayList) {
        this.f2391t.addAll(arrayList);
    }

    public final void a(HashMap map) {
        this.f2394w.clear();
        this.f2394w.putAll(map);
    }

    public final void a(JSONArray jSONArray) {
        this.f2392u = jSONArray;
    }

    public final void a(boolean z2) {
        this.f2396y = z2;
    }

    public final int b() {
        return this.f2375d;
    }

    public final void b(String str) {
        this.f2385n = str;
    }

    public final void b(HashMap map) {
        this.f2390s = map;
    }

    public final String c() {
        return this.f2385n;
    }

    public final void c(String str) {
        this.f2386o = str;
    }

    public final String d() {
        return this.f2372a;
    }

    public final void d(String str) {
        this.f2389r = str;
    }

    public final MAPAgeClassificationManager.AgeClassification e() {
        return this.f2397z;
    }

    public final void e(String str) {
        this.f2376e = str;
    }

    public final i2 f() {
        return this.f2384m;
    }

    public final void f(String str) {
        this.f2382k = str;
    }

    public final List<r3> g() {
        return Collections.unmodifiableList(this.f2391t);
    }

    public final void g(String str) {
        this.f2380i = str;
    }

    public final JSONArray h() {
        return this.f2392u;
    }

    public final void h(String str) {
        this.f2388q = str;
    }

    public final long i() {
        return this.f2393v;
    }

    public final void i(String str) {
        this.f2373b = str;
    }

    public final String j() {
        return this.f2386o;
    }

    public final void j(String str) {
        this.f2387p = str;
    }

    public final HashMap k() {
        HashMap map = new HashMap();
        map.putAll(this.f2394w);
        return map;
    }

    public final void k(String str) {
        this.f2381j = str;
    }

    public final String l() {
        return this.f2389r;
    }

    public final void l(String str) {
        this.f2379h = str;
    }

    public final Map<String, String> m() {
        return this.f2390s;
    }

    public final void m(String str) {
        this.f2378g = str;
    }

    public final String n() {
        return this.f2376e;
    }

    public final String o() {
        return this.f2382k;
    }

    public final String p() {
        return this.f2380i;
    }

    public final ra q() {
        return this.f2383l;
    }

    public final boolean r() {
        return this.f2396y;
    }

    public final String s() {
        return this.f2388q;
    }

    public final String t() {
        return this.f2377f;
    }

    public final String u() {
        return this.f2373b;
    }

    public final String v() {
        return this.f2395x;
    }

    public final String w() {
        return this.f2387p;
    }

    public final String x() {
        return this.f2381j;
    }

    public final String y() {
        return this.f2379h;
    }

    public final String z() {
        return this.f2378g;
    }
}
