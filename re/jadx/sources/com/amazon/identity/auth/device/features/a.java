package com.amazon.identity.auth.device.features;

import android.content.Context;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.r5;
import java.util.EnumMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class a extends r5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f1592c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r5 f1593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumMap<Feature, Boolean> f1594b = new EnumMap<>(Feature.class);

    private a(b bVar) {
        this.f1593a = bVar;
    }

    public static synchronized a a(b bVar) {
        try {
            if (f1592c == null) {
                f1592c = new a(bVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1592c;
    }

    public final synchronized void a(Feature feature, Context context) {
        boolean zFetchValue = feature.fetchValue(context);
        this.f1594b.put(feature, Boolean.valueOf(zFetchValue));
        o7.b("FeatureSetCache", String.format("Resetting feature cache %s as %s", feature, Boolean.valueOf(zFetchValue)));
    }

    @Override // com.amazon.identity.auth.device.r5
    public final synchronized boolean a(Feature feature) {
        Boolean bool = this.f1594b.get(feature);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zA = this.f1593a.a(feature);
        this.f1594b.put(feature, Boolean.valueOf(zA));
        o7.b("FeatureSetCache", "Caching feature " + feature.toString() + " as " + zA);
        return zA;
    }
}
