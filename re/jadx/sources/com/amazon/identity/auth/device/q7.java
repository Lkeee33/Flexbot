package com.amazon.identity.auth.device;

import android.content.Context;
import com.amazon.identity.auth.device.actor.ActorManagerCommunication;
import com.amazon.identity.mobi.common.utils.SystemWrapper;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class q7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final long f2261d = qc.a(1440, TimeUnit.MILLISECONDS);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f2262e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f2263f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y6 f2264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SystemWrapper f2266c = new SystemWrapper();

    public q7(Context context) {
        this.f2264a = y6.a(context, "map_version_cache");
        this.f2265b = context;
    }

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_version", "20251216N");
            jSONObject.put(ActorManagerCommunication.SwitchActorAction.KEY_PACAKGE_NAME, this.f2265b.getPackageName());
            jSONObject.put("platform", "Android");
            jSONObject.put("client_metrics_integrated", t7.b(this.f2265b) || t7.c());
            synchronized (q7.class) {
                try {
                    String strD = this.f2264a.d("map_version_recorded_server");
                    if ("20251216N".equals(strD)) {
                        f2262e = false;
                    } else {
                        jSONObject.put("previous_version", strD);
                        f2262e = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void b() {
        synchronized (q7.class) {
            try {
                if (f2262e) {
                    this.f2264a.a("map_version_recorded_server", "20251216N");
                    f2262e = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        if (e()) {
            t7.a().a("Daily_Version_Distribution").a(qb.f2277a).build().e();
        }
        if (d()) {
            t7.a().a("Bump_Version_Statistics").a(qb.f2277a).build().e();
        }
    }

    public final boolean d() {
        boolean z2;
        synchronized (q7.class) {
            try {
                boolean zEquals = "20251216N".equals(this.f2264a.d("map_version_recorded_client"));
                z2 = !zEquals;
                if (!zEquals) {
                    this.f2264a.a("map_version_recorded_client", "20251216N");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public final boolean e() {
        boolean z2;
        synchronized (q7.class) {
            try {
                z2 = this.f2264a.c("last_time_report_version") + f2261d <= this.f2266c.currentTimeMillis();
                if (z2) {
                    this.f2264a.a("last_time_report_version", this.f2266c.currentTimeMillis());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }
}
