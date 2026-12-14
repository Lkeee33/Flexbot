package com.amazon.rabbit.android.metrics;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnumMetricsUtil.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/metrics/EnumMetricsUtil;", "", "()V", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "getEventClient", "()Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "setEventClient", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "recordUnknownMetric", "", "enumClass", "", "value", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public final class EnumMetricsUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EnumMetricsUtil instance = new EnumMetricsUtil();

    @Inject
    public IRabbitEventClient eventClient;

    /* JADX INFO: compiled from: EnumMetricsUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/metrics/EnumMetricsUtil$Companion;", "", "()V", "instance", "Lcom/amazon/rabbit/android/metrics/EnumMetricsUtil;", "getInstance", "()Lcom/amazon/rabbit/android/metrics/EnumMetricsUtil;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumMetricsUtil getInstance() {
            return EnumMetricsUtil.instance;
        }
    }

    public EnumMetricsUtil() {
        DaggerAndroid.inject(this);
    }

    public final IRabbitEventClient getEventClient() {
        IRabbitEventClient iRabbitEventClient = this.eventClient;
        if (iRabbitEventClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventClient");
        }
        return iRabbitEventClient;
    }

    public final void recordUnknownMetric(String enumClass, String value) {
        Intrinsics.checkParameterIsNotNull(enumClass, "enumClass");
        Intrinsics.checkParameterIsNotNull(value, "value");
        IRabbitEventClient iRabbitEventClient = this.eventClient;
        if (iRabbitEventClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventClient");
        }
        IRabbitEventClient iRabbitEventClient2 = this.eventClient;
        if (iRabbitEventClient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventClient");
        }
        iRabbitEventClient.record(iRabbitEventClient2.create(EventNames.ENUM_DEFAULTED_TO_UNKNOWN).addAttribute(EventAttributes.DESCRIPTION, Camera2CameraImpl$$ExternalSyntheticOutline1.m("Received unknown enum value ", enumClass, ": ", value)));
    }

    public final void setEventClient(IRabbitEventClient iRabbitEventClient) {
        Intrinsics.checkParameterIsNotNull(iRabbitEventClient, "<set-?>");
        this.eventClient = iRabbitEventClient;
    }
}
