package com.amazon.eva.core.reporting.metrics;

import a.F$$ExternalSyntheticOutline1;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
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

/* JADX INFO: compiled from: EvaCoreEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Event
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011¨\u0006*"}, d2 = {"Lcom/amazon/eva/core/reporting/metrics/EvaCoreEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "eventValue", "", "anonymizedVin", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEventName$annotations", "()V", "getEventName", "()Ljava/lang/String;", "getEventValue$annotations", "getEventValue", "()J", "getAnonymizedVin$annotations", "getAnonymizedVin", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$eva_core_impl_release", "$serializer", "Companion", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvaCoreEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String anonymizedVin;
    private final String eventName;
    private final long eventValue;

    /* JADX INFO: compiled from: EvaCoreEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/eva/core/reporting/metrics/EvaCoreEvent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/eva/core/reporting/metrics/EvaCoreEvent;", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<EvaCoreEvent> serializer() {
            return EvaCoreEvent$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EvaCoreEvent(int i2, String str, long j2, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, EvaCoreEvent$$serializer.INSTANCE.getDescriptor());
        }
        this.eventName = str;
        this.eventValue = j2;
        this.anonymizedVin = str2;
    }

    public EvaCoreEvent(String eventName, long j2, String anonymizedVin) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(anonymizedVin, "anonymizedVin");
        this.eventName = eventName;
        this.eventValue = j2;
        this.anonymizedVin = anonymizedVin;
    }

    public static /* synthetic */ EvaCoreEvent copy$default(EvaCoreEvent evaCoreEvent, String str, long j2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = evaCoreEvent.eventName;
        }
        if ((i2 & 2) != 0) {
            j2 = evaCoreEvent.eventValue;
        }
        if ((i2 & 4) != 0) {
            str2 = evaCoreEvent.anonymizedVin;
        }
        return evaCoreEvent.copy(str, j2, str2);
    }

    public static /* synthetic */ void getAnonymizedVin$annotations() {
    }

    public static /* synthetic */ void getEventName$annotations() {
    }

    public static /* synthetic */ void getEventValue$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$eva_core_impl_release(EvaCoreEvent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.eventName);
        output.encodeLongElement(serialDesc, 1, self.eventValue);
        output.encodeStringElement(serialDesc, 2, self.anonymizedVin);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEventValue() {
        return this.eventValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnonymizedVin() {
        return this.anonymizedVin;
    }

    public final EvaCoreEvent copy(String eventName, long eventValue, String anonymizedVin) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(anonymizedVin, "anonymizedVin");
        return new EvaCoreEvent(eventName, eventValue, anonymizedVin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaCoreEvent)) {
            return false;
        }
        EvaCoreEvent evaCoreEvent = (EvaCoreEvent) other;
        return Intrinsics.areEqual(this.eventName, evaCoreEvent.eventName) && this.eventValue == evaCoreEvent.eventValue && Intrinsics.areEqual(this.anonymizedVin, evaCoreEvent.anonymizedVin);
    }

    public final String getAnonymizedVin() {
        return this.anonymizedVin;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final long getEventValue() {
        return this.eventValue;
    }

    public int hashCode() {
        return this.anonymizedVin.hashCode() + F$$ExternalSyntheticOutline1.m(this.eventName.hashCode() * 31, 31, this.eventValue);
    }

    public String toString() {
        String str = this.eventName;
        long j2 = this.eventValue;
        return MetricSchema$$ExternalSyntheticOutline1.m(DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "EvaCoreEvent(eventName=", str, ", eventValue="), ", anonymizedVin=", this.anonymizedVin, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
