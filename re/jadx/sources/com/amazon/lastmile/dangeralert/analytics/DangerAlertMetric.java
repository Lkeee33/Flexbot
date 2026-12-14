package com.amazon.lastmile.dangeralert.analytics;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.analytics.Event;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: MetricComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Event
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002()B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0014¨\u0006*"}, d2 = {"Lcom/amazon/lastmile/dangeralert/analytics/DangerAlertMetric;", "", ExecutionEventDaoConstants.COLUMN_EVENT_ID, "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", "eventMetadata", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEventId$annotations", "()V", "getEventId", "()J", "getEventType$annotations", "getEventType", "()Ljava/lang/String;", "getEventMetadata$annotations", "getEventMetadata", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$danger_alert_impl_rabbit_release", "Companion", "$serializer", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DangerAlertMetric {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String NONE = "NONE";
    private final long eventId;
    private final String eventMetadata;
    private final String eventType;

    /* JADX INFO: compiled from: MetricComponent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/lastmile/dangeralert/analytics/DangerAlertMetric$Companion;", "", "<init>", "()V", "NONE", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/dangeralert/analytics/DangerAlertMetric;", "danger-alert-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<DangerAlertMetric> serializer() {
            return DangerAlertMetric$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DangerAlertMetric(int i2, long j2, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, DangerAlertMetric$$serializer.INSTANCE.getDescriptor());
        }
        this.eventId = j2;
        this.eventType = str;
        if ((i2 & 4) == 0) {
            this.eventMetadata = "NONE";
        } else {
            this.eventMetadata = str2;
        }
    }

    public DangerAlertMetric(long j2, String eventType, String eventMetadata) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        this.eventId = j2;
        this.eventType = eventType;
        this.eventMetadata = eventMetadata;
    }

    public /* synthetic */ DangerAlertMetric(long j2, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, str, (i2 & 4) != 0 ? "NONE" : str2);
    }

    public static /* synthetic */ DangerAlertMetric copy$default(DangerAlertMetric dangerAlertMetric, long j2, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = dangerAlertMetric.eventId;
        }
        if ((i2 & 2) != 0) {
            str = dangerAlertMetric.eventType;
        }
        if ((i2 & 4) != 0) {
            str2 = dangerAlertMetric.eventMetadata;
        }
        return dangerAlertMetric.copy(j2, str, str2);
    }

    public static /* synthetic */ void getEventId$annotations() {
    }

    public static /* synthetic */ void getEventMetadata$annotations() {
    }

    public static /* synthetic */ void getEventType$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$danger_alert_impl_rabbit_release(DangerAlertMetric self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.eventId);
        output.encodeStringElement(serialDesc, 1, self.eventType);
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.eventMetadata, "NONE")) {
            return;
        }
        output.encodeStringElement(serialDesc, 2, self.eventMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventMetadata() {
        return this.eventMetadata;
    }

    public final DangerAlertMetric copy(long eventId, String eventType, String eventMetadata) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        return new DangerAlertMetric(eventId, eventType, eventMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DangerAlertMetric)) {
            return false;
        }
        DangerAlertMetric dangerAlertMetric = (DangerAlertMetric) other;
        return this.eventId == dangerAlertMetric.eventId && Intrinsics.areEqual(this.eventType, dangerAlertMetric.eventType) && Intrinsics.areEqual(this.eventMetadata, dangerAlertMetric.eventMetadata);
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final String getEventMetadata() {
        return this.eventMetadata;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public int hashCode() {
        return this.eventMetadata.hashCode() + c$$ExternalSyntheticOutline0.m(Long.hashCode(this.eventId) * 31, 31, this.eventType);
    }

    public String toString() {
        long j2 = this.eventId;
        String str = this.eventType;
        return MetricSchema$$ExternalSyntheticOutline1.m(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "DangerAlertMetric(eventId=", ", eventType=", str), ", eventMetadata=", this.eventMetadata, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
