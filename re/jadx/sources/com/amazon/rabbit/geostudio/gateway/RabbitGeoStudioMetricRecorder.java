package com.amazon.rabbit.geostudio.gateway;

import androidx.camera.core.impl.AutoValue_Config_Option$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.metrics.MapsClientInterceptor;
import com.amazon.geostudio.sdk.metrics.GeoStudioMetricRecorder;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.mapsmetrics.keys.EventNames;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselVideoHelperKt;
import com.amazon.rabbit.android.log.RLog;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: RabbitGeoStudioMetricRecorder.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B;\u00122\b\u0002\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ,\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fH\u0016J,\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fH\u0016J<\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fH\u0002R8\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/geostudio/gateway/RabbitGeoStudioMetricRecorder;", "Lcom/amazon/geostudio/sdk/metrics/GeoStudioMetricRecorder;", "emit", "Lkotlin/Function6;", "Lcom/amazon/mapsmetrics/keys/EventNames;", "", "", "Ljava/util/Date;", "", "<init>", "(Lkotlin/jvm/functions/Function6;)V", "recordCount", "name", "value", "dimensions", "", "recordTimer", "milliseconds", "emitEvent", "itemCount", "timeBeganMs", "", "timeEndedMs", "Companion", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitGeoStudioMetricRecorder implements GeoStudioMetricRecorder {
    public static final String DISCRIMINATOR = "geo_studio_web_metric";
    private final Function6<EventNames, String, String, Integer, Date, Date, Unit> emit;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EventNames EVENT_NAME = EventNames.SDK_TELEMETRY_METRICS;
    private static final Set<String> DROPPED_NAMES = SetsKt__SetsKt.setOf((Object[]) new String[]{"QueryInvocation", "QueryRetry"});
    private static final Set<Character> ALLOWED = StringsKt___StringsKt.toSet("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789.@_-");

    /* JADX INFO: compiled from: RabbitGeoStudioMetricRecorder.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\f\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0010J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0010J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/geostudio/gateway/RabbitGeoStudioMetricRecorder$Companion;", "", "<init>", "()V", "EVENT_NAME", "Lcom/amazon/mapsmetrics/keys/EventNames;", "getEVENT_NAME", "()Lcom/amazon/mapsmetrics/keys/EventNames;", "DISCRIMINATOR", "", "DROPPED_NAMES", "", "isFilteredOut", "", "name", "dimensions", "", "typeBlob", "sanitize", ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, "ALLOWED", "", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EventNames getEVENT_NAME() {
            return RabbitGeoStudioMetricRecorder.EVENT_NAME;
        }

        public final boolean isFilteredOut(String name, Map<String, String> dimensions) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(dimensions, "dimensions");
            if (RabbitGeoStudioMetricRecorder.DROPPED_NAMES.contains(name)) {
                return true;
            }
            return Intrinsics.areEqual(name, "Latency") && Intrinsics.areEqual(dimensions.get(MapsClientInterceptor.RESOURCE_SOURCE), "Bridge");
        }

        public final String sanitize(String raw) throws IOException {
            Intrinsics.checkNotNullParameter(raw, "raw");
            ArrayList arrayList = new ArrayList(raw.length());
            for (int i2 = 0; i2 < raw.length(); i2++) {
                char cCharAt = raw.charAt(i2);
                if (!RabbitGeoStudioMetricRecorder.ALLOWED.contains(Character.valueOf(cCharAt))) {
                    cCharAt = '_';
                }
                arrayList.add(Character.valueOf(cCharAt));
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
            return strJoinToString$default.length() == 0 ? "_" : strJoinToString$default;
        }

        public final String typeBlob(String name, Map<String, String> dimensions) throws IOException {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(dimensions, "dimensions");
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(RabbitGeoStudioMetricRecorder.DISCRIMINATOR, sanitize(name));
            Set<String> setKeySet = dimensions.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (!Intrinsics.areEqual((String) obj, "widget")) {
                    arrayList.add(obj);
                }
            }
            for (String str : CollectionsKt___CollectionsKt.sorted(arrayList)) {
                Companion companion = RabbitGeoStudioMetricRecorder.INSTANCE;
                listMutableListOf.add(companion.sanitize(str) + ":" + companion.sanitize((String) MapsKt__MapsKt.getValue(dimensions, str)));
            }
            return CollectionsKt___CollectionsKt.joinToString$default(listMutableListOf, "/", null, null, 0, null, null, 62, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RabbitGeoStudioMetricRecorder() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RabbitGeoStudioMetricRecorder(Function6<? super EventNames, ? super String, ? super String, ? super Integer, ? super Date, ? super Date, Unit> emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        this.emit = emit;
    }

    public /* synthetic */ RabbitGeoStudioMetricRecorder(Function6 function6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new RabbitGeoStudioMetricRecorder$$ExternalSyntheticLambda0() : function6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(EventNames name, String provider, String listener, int i2, Date began, Date ended) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(began, "began");
        Intrinsics.checkNotNullParameter(ended, "ended");
        MajixPlatformModule.INSTANCE.getMetricRecorder().recordAggregatedEventListener(name, provider, listener, i2, began, ended);
        return Unit.INSTANCE;
    }

    private final void emitEvent(String name, int itemCount, long timeBeganMs, long timeEndedMs, Map<String, String> dimensions) throws IOException {
        Companion companion = INSTANCE;
        if (companion.isFilteredOut(name, dimensions)) {
            return;
        }
        String strTypeBlob = companion.typeBlob(name, dimensions);
        String str = dimensions.get("widget");
        if (str == null) {
            str = "unknown";
        }
        String strSanitize = companion.sanitize(str);
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("geo_studio_web_metric: type=", strTypeBlob, " listener=", strSanitize, " itemCount=");
        sbM.append(itemCount);
        sbM.append(" timeBeganMs=");
        sbM.append(timeBeganMs);
        RLog.i("RabbitGeoStudioMetricRecorder", AutoValue_Config_Option$$ExternalSyntheticOutline0.m(timeEndedMs, " timeEndedMs=", sbM), (Throwable) null);
        this.emit.invoke(EVENT_NAME, strTypeBlob, strSanitize, Integer.valueOf(itemCount), new Date(timeBeganMs), new Date(timeEndedMs));
    }

    @Override // com.amazon.geostudio.sdk.metrics.GeoStudioMetricRecorder
    public void recordCount(String name, int value, Map<String, String> dimensions) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dimensions, "dimensions");
        emitEvent(name, value, 0L, 0L, dimensions);
    }

    @Override // com.amazon.geostudio.sdk.metrics.GeoStudioMetricRecorder
    public void recordTimer(String name, int milliseconds, Map<String, String> dimensions) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dimensions, "dimensions");
        emitEvent(name, 1, 0L, milliseconds, dimensions);
    }
}
