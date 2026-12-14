package com.amazon.rabbit.geostudio.gateway;

import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentAbandonmentMetric.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/geostudio/gateway/IncidentAbandonmentMetric;", "", "<init>", "()V", "NAME", "", "WIDGET", "REASON_DISMISSED", "REASON_APP_KILL", "dimensions", "", "closeReason", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IncidentAbandonmentMetric {
    public static final IncidentAbandonmentMetric INSTANCE = new IncidentAbandonmentMetric();
    public static final String NAME = "IncidentAbandoned";
    public static final String REASON_APP_KILL = "APP_KILL";
    public static final String REASON_DISMISSED = "DISMISSED";
    public static final String WIDGET = "INCIDENT_REPORTING";

    private IncidentAbandonmentMetric() {
    }

    public final Map<String, String> dimensions(String closeReason) {
        Intrinsics.checkNotNullParameter(closeReason, "closeReason");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("widget", WIDGET), TuplesKt.to(SandboxScenarioBroadcastReceiver.EXTRA_LAYER, "WEB"), TuplesKt.to("closeReason", closeReason), TuplesKt.to("platform", "Android"));
    }
}
