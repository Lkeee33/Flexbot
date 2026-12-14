package com.amazon.lastmile.incidentreport.analytics;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.analytics.Event;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.gateway.DsisMediaUploader;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000201B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\fHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0016¨\u00062"}, d2 = {"Lcom/amazon/lastmile/incidentreport/analytics/IncidentReportMetric;", "", ExecutionEventDaoConstants.COLUMN_EVENT_ID, "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", "eventMetadata", BaseTexMexInfoProvider.TRANSPORTER_TYPE, DsisMediaUploader.KEY_INCIDENT_ID, "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEventId$annotations", "()V", "getEventId", "()J", "getEventType$annotations", "getEventType", "()Ljava/lang/String;", "getEventMetadata$annotations", "getEventMetadata", "getTransporterType$annotations", "getTransporterType", "getIncidentId$annotations", "getIncidentId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$incident_report_impl_rabbit_release", "Companion", "$serializer", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IncidentReportMetric {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String NONE = "NONE";

    @Deprecated
    public static final String UNKNOWN = "UNKNOWN";
    private final long eventId;
    private final String eventMetadata;
    private final String eventType;
    private final String incidentId;
    private final String transporterType;

    /* JADX INFO: compiled from: MetricComponent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/incidentreport/analytics/IncidentReportMetric$Companion;", "", "<init>", "()V", "NONE", "", "UNKNOWN", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/incidentreport/analytics/IncidentReportMetric;", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<IncidentReportMetric> serializer() {
            return IncidentReportMetric$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ IncidentReportMetric(int i2, long j2, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (11 != (i2 & 11)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 11, IncidentReportMetric$$serializer.INSTANCE.getDescriptor());
        }
        this.eventId = j2;
        this.eventType = str;
        if ((i2 & 4) == 0) {
            this.eventMetadata = "NONE";
        } else {
            this.eventMetadata = str2;
        }
        this.transporterType = str3;
        if ((i2 & 16) == 0) {
            this.incidentId = "UNKNOWN";
        } else {
            this.incidentId = str4;
        }
    }

    public IncidentReportMetric(long j2, String eventType, String eventMetadata, String transporterType, String incidentId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(incidentId, "incidentId");
        this.eventId = j2;
        this.eventType = eventType;
        this.eventMetadata = eventMetadata;
        this.transporterType = transporterType;
        this.incidentId = incidentId;
    }

    public /* synthetic */ IncidentReportMetric(long j2, String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, str, (i2 & 4) != 0 ? "NONE" : str2, str3, (i2 & 16) != 0 ? "UNKNOWN" : str4);
    }

    public static /* synthetic */ IncidentReportMetric copy$default(IncidentReportMetric incidentReportMetric, long j2, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = incidentReportMetric.eventId;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            str = incidentReportMetric.eventType;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = incidentReportMetric.eventMetadata;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = incidentReportMetric.transporterType;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = incidentReportMetric.incidentId;
        }
        return incidentReportMetric.copy(j3, str5, str6, str7, str4);
    }

    public static /* synthetic */ void getEventId$annotations() {
    }

    public static /* synthetic */ void getEventMetadata$annotations() {
    }

    public static /* synthetic */ void getEventType$annotations() {
    }

    public static /* synthetic */ void getIncidentId$annotations() {
    }

    public static /* synthetic */ void getTransporterType$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$incident_report_impl_rabbit_release(IncidentReportMetric self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.eventId);
        output.encodeStringElement(serialDesc, 1, self.eventType);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.eventMetadata, "NONE")) {
            output.encodeStringElement(serialDesc, 2, self.eventMetadata);
        }
        output.encodeStringElement(serialDesc, 3, self.transporterType);
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.incidentId, "UNKNOWN")) {
            return;
        }
        output.encodeStringElement(serialDesc, 4, self.incidentId);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIncidentId() {
        return this.incidentId;
    }

    public final IncidentReportMetric copy(long eventId, String eventType, String eventMetadata, String transporterType, String incidentId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(incidentId, "incidentId");
        return new IncidentReportMetric(eventId, eventType, eventMetadata, transporterType, incidentId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncidentReportMetric)) {
            return false;
        }
        IncidentReportMetric incidentReportMetric = (IncidentReportMetric) other;
        return this.eventId == incidentReportMetric.eventId && Intrinsics.areEqual(this.eventType, incidentReportMetric.eventType) && Intrinsics.areEqual(this.eventMetadata, incidentReportMetric.eventMetadata) && Intrinsics.areEqual(this.transporterType, incidentReportMetric.transporterType) && Intrinsics.areEqual(this.incidentId, incidentReportMetric.incidentId);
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

    public final String getIncidentId() {
        return this.incidentId;
    }

    public final String getTransporterType() {
        return this.transporterType;
    }

    public int hashCode() {
        return this.incidentId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Long.hashCode(this.eventId) * 31, 31, this.eventType), 31, this.eventMetadata), 31, this.transporterType);
    }

    public String toString() {
        long j2 = this.eventId;
        String str = this.eventType;
        String str2 = this.eventMetadata;
        String str3 = this.transporterType;
        String str4 = this.incidentId;
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(j2, "IncidentReportMetric(eventId=", ", eventType=", str);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", eventMetadata=", str2, ", transporterType=", str3);
        return MetricSchema$$ExternalSyntheticOutline1.m(sbM, ", incidentId=", str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
