package com.amazon.lastmile.itinerary.metrics;

import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline2;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.lastmile.mobile.analytics.Event;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ItinerarySyncEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Event
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:BA\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rBA\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u000e\u0012\u0006\u0010\u0007\u001a\u00020\u000e\u0012\u0006\u0010\b\u001a\u00020\u000f\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010BY\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\f\u0010\u0015J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003JO\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0014\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0012HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019R\u001c\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0017\u001a\u0004\b\u000b\u0010\u001d¨\u0006;"}, d2 = {"Lcom/amazon/lastmile/itinerary/metrics/ItinerarySyncEvent;", "", "consumerItineraryId", "", "providerItineraryId", "success", "", "fullSync", "duration", "", "exceptionName", "isItineraryProvider", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJDLjava/lang/String;J)V", "", "Lkotlin/time/Duration;", "(Ljava/lang/String;Ljava/lang/String;ZZJLjava/lang/String;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JJDLjava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getConsumerItineraryId$annotations", "()V", "getConsumerItineraryId", "()Ljava/lang/String;", "getProviderItineraryId$annotations", "getProviderItineraryId", "getSuccess", "()J", "getFullSync$annotations", "getFullSync", "getDuration", "()D", "getExceptionName$annotations", "getExceptionName", "isItineraryProvider$annotations", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$itinerary_metrics_public_release", "$serializer", "Companion", "itinerary-metrics-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItinerarySyncEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String consumerItineraryId;
    private final double duration;
    private final String exceptionName;
    private final long fullSync;
    private final long isItineraryProvider;
    private final String providerItineraryId;
    private final long success;

    /* JADX INFO: compiled from: ItinerarySyncEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/metrics/ItinerarySyncEvent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/metrics/ItinerarySyncEvent;", "itinerary-metrics-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ItinerarySyncEvent> serializer() {
            return ItinerarySyncEvent$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ItinerarySyncEvent(int i2, String str, String str2, long j2, long j3, double d2, String str3, long j4, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i2 & 127)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 127, ItinerarySyncEvent$$serializer.INSTANCE.getDescriptor());
        }
        this.consumerItineraryId = str;
        this.providerItineraryId = str2;
        this.success = j2;
        this.fullSync = j3;
        this.duration = d2;
        this.exceptionName = str3;
        this.isItineraryProvider = j4;
    }

    private ItinerarySyncEvent(String str, String str2, long j2, long j3, double d2, String str3, long j4) {
        this.consumerItineraryId = str;
        this.providerItineraryId = str2;
        this.success = j2;
        this.fullSync = j3;
        this.duration = d2;
        this.exceptionName = str3;
        this.isItineraryProvider = j4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ItinerarySyncEvent(String consumerItineraryId, String providerItineraryId, boolean z2, boolean z3, long j2, String exceptionName, boolean z4) {
        double d2;
        long j3;
        Intrinsics.checkNotNullParameter(consumerItineraryId, "consumerItineraryId");
        Intrinsics.checkNotNullParameter(providerItineraryId, "providerItineraryId");
        Intrinsics.checkNotNullParameter(exceptionName, "exceptionName");
        long j4 = 1;
        long j5 = z2 ? 1L : 0L;
        j4 = z3 ? j4 : 0L;
        double dM22788getInWholeMillisecondsimpl = Duration.m22788getInWholeMillisecondsimpl(j2);
        if (z4) {
            j3 = 1;
            d2 = dM22788getInWholeMillisecondsimpl;
        } else {
            d2 = dM22788getInWholeMillisecondsimpl;
            j3 = 0;
        }
        this(consumerItineraryId, providerItineraryId, j5, j4, d2, exceptionName, j3);
    }

    public /* synthetic */ ItinerarySyncEvent(String str, String str2, boolean z2, boolean z3, long j2, String str3, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z2, z3, j2, str3, z4);
    }

    public static /* synthetic */ ItinerarySyncEvent copy$default(ItinerarySyncEvent itinerarySyncEvent, String str, String str2, long j2, long j3, double d2, String str3, long j4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = itinerarySyncEvent.consumerItineraryId;
        }
        if ((i2 & 2) != 0) {
            str2 = itinerarySyncEvent.providerItineraryId;
        }
        if ((i2 & 4) != 0) {
            j2 = itinerarySyncEvent.success;
        }
        if ((i2 & 8) != 0) {
            j3 = itinerarySyncEvent.fullSync;
        }
        if ((i2 & 16) != 0) {
            d2 = itinerarySyncEvent.duration;
        }
        if ((i2 & 32) != 0) {
            str3 = itinerarySyncEvent.exceptionName;
        }
        if ((i2 & 64) != 0) {
            j4 = itinerarySyncEvent.isItineraryProvider;
        }
        String str4 = str3;
        double d3 = d2;
        long j5 = j3;
        long j6 = j2;
        return itinerarySyncEvent.copy(str, str2, j6, j5, d3, str4, j4);
    }

    public static /* synthetic */ void getConsumerItineraryId$annotations() {
    }

    public static /* synthetic */ void getExceptionName$annotations() {
    }

    public static /* synthetic */ void getFullSync$annotations() {
    }

    public static /* synthetic */ void getProviderItineraryId$annotations() {
    }

    public static /* synthetic */ void isItineraryProvider$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$itinerary_metrics_public_release(ItinerarySyncEvent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.consumerItineraryId);
        output.encodeStringElement(serialDesc, 1, self.providerItineraryId);
        output.encodeLongElement(serialDesc, 2, self.success);
        output.encodeLongElement(serialDesc, 3, self.fullSync);
        output.encodeDoubleElement(serialDesc, 4, self.duration);
        output.encodeStringElement(serialDesc, 5, self.exceptionName);
        output.encodeLongElement(serialDesc, 6, self.isItineraryProvider);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConsumerItineraryId() {
        return this.consumerItineraryId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProviderItineraryId() {
        return this.providerItineraryId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getFullSync() {
        return this.fullSync;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExceptionName() {
        return this.exceptionName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getIsItineraryProvider() {
        return this.isItineraryProvider;
    }

    public final ItinerarySyncEvent copy(String consumerItineraryId, String providerItineraryId, long success, long fullSync, double duration, String exceptionName, long isItineraryProvider) {
        Intrinsics.checkNotNullParameter(consumerItineraryId, "consumerItineraryId");
        Intrinsics.checkNotNullParameter(providerItineraryId, "providerItineraryId");
        Intrinsics.checkNotNullParameter(exceptionName, "exceptionName");
        return new ItinerarySyncEvent(consumerItineraryId, providerItineraryId, success, fullSync, duration, exceptionName, isItineraryProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinerarySyncEvent)) {
            return false;
        }
        ItinerarySyncEvent itinerarySyncEvent = (ItinerarySyncEvent) other;
        return Intrinsics.areEqual(this.consumerItineraryId, itinerarySyncEvent.consumerItineraryId) && Intrinsics.areEqual(this.providerItineraryId, itinerarySyncEvent.providerItineraryId) && this.success == itinerarySyncEvent.success && this.fullSync == itinerarySyncEvent.fullSync && Double.compare(this.duration, itinerarySyncEvent.duration) == 0 && Intrinsics.areEqual(this.exceptionName, itinerarySyncEvent.exceptionName) && this.isItineraryProvider == itinerarySyncEvent.isItineraryProvider;
    }

    public final String getConsumerItineraryId() {
        return this.consumerItineraryId;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final String getExceptionName() {
        return this.exceptionName;
    }

    public final long getFullSync() {
        return this.fullSync;
    }

    public final String getProviderItineraryId() {
        return this.providerItineraryId;
    }

    public final long getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return Long.hashCode(this.isItineraryProvider) + c$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.duration, F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(this.consumerItineraryId.hashCode() * 31, 31, this.providerItineraryId), 31, this.success), 31, this.fullSync), 31), 31, this.exceptionName);
    }

    public final long isItineraryProvider() {
        return this.isItineraryProvider;
    }

    public String toString() {
        String str = this.consumerItineraryId;
        String str2 = this.providerItineraryId;
        long j2 = this.success;
        long j3 = this.fullSync;
        double d2 = this.duration;
        String str3 = this.exceptionName;
        long j4 = this.isItineraryProvider;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ItinerarySyncEvent(consumerItineraryId=", str, ", providerItineraryId=", str2, ", success=");
        sbM.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", fullSync=", ", duration=", sbM);
        ExitToAppKt$$ExternalSyntheticOutline0.m(d2, ", exceptionName=", str3, sbM);
        return F$$ExternalSyntheticOutline2.m(j4, ", isItineraryProvider=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
