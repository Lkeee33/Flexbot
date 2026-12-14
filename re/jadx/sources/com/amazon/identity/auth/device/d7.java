package com.amazon.identity.auth.device;

import android.text.TextUtils;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.minerva.client.api.MetricEvent;
import com.amazon.minerva.client.api.Predefined;
import com.amazonaws.services.s3.internal.Constants;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class d7 extends v7 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final MetricEvent f1455m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final x7 f1456n;

    /* JADX INFO: compiled from: DCP */
    public static class a extends v7.a<d7> {
        @Override // com.amazon.identity.auth.device.v7.a
        public final v7 c() {
            String str = this.f2891a;
            String str2 = this.f2892b;
            String str3 = this.f2893c;
            String str4 = this.f2894d;
            String str5 = this.f2895e;
            String str6 = this.f2896f;
            Long l2 = this.f2897g;
            Double d2 = this.f2898h;
            Boolean bool = this.f2899i;
            String str7 = this.f2900j;
            StringBuilder sb = this.f2901k;
            return new d7(str, str2, str3, str4, str5, str6, l2, d2, bool, str7, sb == null ? "" : sb.toString(), this.f2902l, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d7(String str, String str2, String str3, String str4, String str5, String str6, Long l2, Double d2, Boolean bool, String str7, String str8, x7 x7Var) {
        super(str, str2, str3, str4, str5, str6, l2, d2, bool, str7, str8);
        int i2 = q7.f2263f;
        if (x7Var == null) {
            this.f1456n = qb.f2277a;
        } else {
            this.f1456n = x7Var;
        }
        MetricEvent metricEvent = new MetricEvent(this.f1456n.getGroupId(), this.f1456n.c());
        this.f1455m = metricEvent;
        metricEvent.addPredefined(Predefined.PLATFORM);
        metricEvent.addPredefined(Predefined.BUILD_TYPE);
        metricEvent.addPredefined(Predefined.SOFTWARE_VERSION);
        metricEvent.addPredefined(Predefined.MODEL);
        metricEvent.addPredefined(Predefined.HARDWARE);
        metricEvent.addPredefined(Predefined.DEVICE_TYPE);
        metricEvent.addPredefined(Predefined.TIME_ZONE);
        metricEvent.addPredefined(Predefined.MARKETPLACE_ID);
        metricEvent.addPredefined(Predefined.COUNTRY_OF_RESIDENCE);
        metricEvent.addPredefined(Predefined.DEVICE_LANGUAGE);
        metricEvent.addString("map_version", "20251216N");
        metricEvent.addString("client_identifier", a());
        metricEvent.addLong("occurrence", 1L);
        if (!hc.e(str)) {
            metricEvent.addString("event_name", str);
        }
        if (!hc.e(str2)) {
            metricEvent.addString("subevent_name", str2);
        }
        if (bool != null) {
            metricEvent.addString("success", bool.toString());
        }
        if (l2 != null) {
            metricEvent.addLong("count", l2.longValue());
        }
        if (d2 != null) {
            metricEvent.addDouble("duration_ms", d2.doubleValue());
        }
        if (!hc.e(str3)) {
            metricEvent.addString("reason_code", str3);
        }
        if (!hc.e(str4)) {
            metricEvent.addString(Constants.URL_ENCODING, str4);
        }
        if (!hc.e(str5)) {
            metricEvent.addString(MetricsConstants.ATTR_CONFIG_KEY, str5);
        }
        if (!hc.e(str6)) {
            metricEvent.addString(MetricsConstants.ATTR_CONFIG_VALUE, str6);
        }
        if (TextUtils.isEmpty(str8) || !this.f1456n.b()) {
            return;
        }
        metricEvent.addString("counters", str8);
    }

    public /* synthetic */ d7(String str, String str2, String str3, String str4, String str5, String str6, Long l2, Double d2, Boolean bool, String str7, String str8, x7 x7Var, int i2) {
        this(str, str2, str3, str4, str5, str6, l2, d2, bool, str7, str8, x7Var);
    }

    @Override // com.amazon.identity.auth.device.v7
    public final void e() {
        if (s5.a() != null) {
            s5.a().record(this.f1455m);
        }
    }
}
