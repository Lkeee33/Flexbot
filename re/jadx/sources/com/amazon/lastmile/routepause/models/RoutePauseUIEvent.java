package com.amazon.lastmile.routepause.models;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.analytics.Event;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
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

/* JADX INFO: compiled from: RoutePauseUIEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Event
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JE\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\rHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0017R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014¨\u00066"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseUIEvent;", "", "enforcementId", "", ExecutionEventDaoConstants.COLUMN_EVENT_ID, "", Extras.INSTANT_OFFER_START_TIME, "endTime", "enforcementType", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "<init>", "(Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEnforcementId$annotations", "()V", "getEnforcementId", "()Ljava/lang/String;", "getEventId$annotations", "getEventId", "()J", "getStartTime$annotations", "getStartTime", "getEndTime$annotations", "getEndTime", "getEnforcementType$annotations", "getEnforcementType", "getEventType$annotations", "getEventType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$route_pause_business_public_release", "$serializer", "Companion", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoutePauseUIEvent {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long endTime;
    private final String enforcementId;
    private final String enforcementType;
    private final long eventId;
    private final String eventType;
    private final long startTime;

    /* JADX INFO: compiled from: RoutePauseUIEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseUIEvent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/routepause/models/RoutePauseUIEvent;", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<RoutePauseUIEvent> serializer() {
            return RoutePauseUIEvent$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RoutePauseUIEvent(int i2, String str, long j2, long j3, long j4, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i2 & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 63, RoutePauseUIEvent$$serializer.INSTANCE.getDescriptor());
        }
        this.enforcementId = str;
        this.eventId = j2;
        this.startTime = j3;
        this.endTime = j4;
        this.enforcementType = str2;
        this.eventType = str3;
    }

    public RoutePauseUIEvent(String enforcementId, long j2, long j3, long j4, String enforcementType, String eventType) {
        Intrinsics.checkNotNullParameter(enforcementId, "enforcementId");
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.enforcementId = enforcementId;
        this.eventId = j2;
        this.startTime = j3;
        this.endTime = j4;
        this.enforcementType = enforcementType;
        this.eventType = eventType;
    }

    public static /* synthetic */ RoutePauseUIEvent copy$default(RoutePauseUIEvent routePauseUIEvent, String str, long j2, long j3, long j4, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routePauseUIEvent.enforcementId;
        }
        if ((i2 & 2) != 0) {
            j2 = routePauseUIEvent.eventId;
        }
        if ((i2 & 4) != 0) {
            j3 = routePauseUIEvent.startTime;
        }
        if ((i2 & 8) != 0) {
            j4 = routePauseUIEvent.endTime;
        }
        if ((i2 & 16) != 0) {
            str2 = routePauseUIEvent.enforcementType;
        }
        if ((i2 & 32) != 0) {
            str3 = routePauseUIEvent.eventType;
        }
        long j5 = j4;
        long j6 = j3;
        return routePauseUIEvent.copy(str, j2, j6, j5, str2, str3);
    }

    public static /* synthetic */ void getEndTime$annotations() {
    }

    public static /* synthetic */ void getEnforcementId$annotations() {
    }

    public static /* synthetic */ void getEnforcementType$annotations() {
    }

    public static /* synthetic */ void getEventId$annotations() {
    }

    public static /* synthetic */ void getEventType$annotations() {
    }

    public static /* synthetic */ void getStartTime$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$route_pause_business_public_release(RoutePauseUIEvent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.enforcementId);
        output.encodeLongElement(serialDesc, 1, self.eventId);
        output.encodeLongElement(serialDesc, 2, self.startTime);
        output.encodeLongElement(serialDesc, 3, self.endTime);
        output.encodeStringElement(serialDesc, 4, self.enforcementType);
        output.encodeStringElement(serialDesc, 5, self.eventType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnforcementId() {
        return this.enforcementId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEnforcementType() {
        return this.enforcementType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    public final RoutePauseUIEvent copy(String enforcementId, long eventId, long startTime, long endTime, String enforcementType, String eventType) {
        Intrinsics.checkNotNullParameter(enforcementId, "enforcementId");
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new RoutePauseUIEvent(enforcementId, eventId, startTime, endTime, enforcementType, eventType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutePauseUIEvent)) {
            return false;
        }
        RoutePauseUIEvent routePauseUIEvent = (RoutePauseUIEvent) other;
        return Intrinsics.areEqual(this.enforcementId, routePauseUIEvent.enforcementId) && this.eventId == routePauseUIEvent.eventId && this.startTime == routePauseUIEvent.startTime && this.endTime == routePauseUIEvent.endTime && Intrinsics.areEqual(this.enforcementType, routePauseUIEvent.enforcementType) && Intrinsics.areEqual(this.eventType, routePauseUIEvent.eventType);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getEnforcementId() {
        return this.enforcementId;
    }

    public final String getEnforcementType() {
        return this.enforcementType;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return this.eventType.hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(this.enforcementId.hashCode() * 31, 31, this.eventId), 31, this.startTime), 31, this.endTime), 31, this.enforcementType);
    }

    public String toString() {
        String str = this.enforcementId;
        long j2 = this.eventId;
        long j3 = this.startTime;
        long j4 = this.endTime;
        String str2 = this.enforcementType;
        String str3 = this.eventType;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "RoutePauseUIEvent(enforcementId=", str, ", eventId=");
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", startTime=", ", endTime=", sbM);
        CLElement$$ExternalSyntheticOutline0.m(j4, ", enforcementType=", str2, sbM);
        return MetricSchema$$ExternalSyntheticOutline1.m(sbM, ", eventType=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
