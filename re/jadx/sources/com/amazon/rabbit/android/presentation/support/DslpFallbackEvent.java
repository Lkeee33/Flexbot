package com.amazon.rabbit.android.presentation.support;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.analytics.Event;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: DslpFallbackEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Event
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBU\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003JL\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\rHÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001c\u0012\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u0014¨\u00069"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/DslpFallbackEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "fallbackReason", "timeoutMs", "", "elapsedMs", "platform", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEventType$annotations", "()V", "getEventType", "()Ljava/lang/String;", "getIngressPoint$annotations", "getIngressPoint", "getFallbackReason$annotations", "getFallbackReason", "getTimeoutMs$annotations", "getTimeoutMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getElapsedMs$annotations", "getElapsedMs", "()J", "getPlatform$annotations", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/String;)Lcom/amazon/rabbit/android/presentation/support/DslpFallbackEvent;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_StandaloneDefaultPermProdRelease", "$serializer", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
public final /* data */ class DslpFallbackEvent {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long elapsedMs;
    private final String eventType;
    private final String fallbackReason;
    private final String ingressPoint;
    private final String platform;
    private final Long timeoutMs;

    /* JADX INFO: compiled from: DslpFallbackEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/DslpFallbackEvent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/android/presentation/support/DslpFallbackEvent;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<DslpFallbackEvent> serializer() {
            return DslpFallbackEvent$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DslpFallbackEvent(int i2, String str, String str2, String str3, Long l2, long j2, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (19 != (i2 & 19)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 19, DslpFallbackEvent$$serializer.INSTANCE.getDescriptor());
        }
        this.eventType = str;
        this.ingressPoint = str2;
        if ((i2 & 4) == 0) {
            this.fallbackReason = FallbackReason.NONE.getWireValue();
        } else {
            this.fallbackReason = str3;
        }
        if ((i2 & 8) == 0) {
            this.timeoutMs = null;
        } else {
            this.timeoutMs = l2;
        }
        this.elapsedMs = j2;
        if ((i2 & 32) == 0) {
            this.platform = "android";
        } else {
            this.platform = str4;
        }
    }

    public DslpFallbackEvent(String eventType, String ingressPoint, String fallbackReason, Long l2, long j2, String platform) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Intrinsics.checkNotNullParameter(fallbackReason, "fallbackReason");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.eventType = eventType;
        this.ingressPoint = ingressPoint;
        this.fallbackReason = fallbackReason;
        this.timeoutMs = l2;
        this.elapsedMs = j2;
        this.platform = platform;
    }

    public /* synthetic */ DslpFallbackEvent(String str, String str2, String str3, Long l2, long j2, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? FallbackReason.NONE.getWireValue() : str3, (i2 & 8) != 0 ? null : l2, j2, (i2 & 32) != 0 ? "android" : str4);
    }

    public static /* synthetic */ DslpFallbackEvent copy$default(DslpFallbackEvent dslpFallbackEvent, String str, String str2, String str3, Long l2, long j2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dslpFallbackEvent.eventType;
        }
        if ((i2 & 2) != 0) {
            str2 = dslpFallbackEvent.ingressPoint;
        }
        if ((i2 & 4) != 0) {
            str3 = dslpFallbackEvent.fallbackReason;
        }
        if ((i2 & 8) != 0) {
            l2 = dslpFallbackEvent.timeoutMs;
        }
        if ((i2 & 16) != 0) {
            j2 = dslpFallbackEvent.elapsedMs;
        }
        if ((i2 & 32) != 0) {
            str4 = dslpFallbackEvent.platform;
        }
        String str5 = str4;
        long j3 = j2;
        return dslpFallbackEvent.copy(str, str2, str3, l2, j3, str5);
    }

    public static /* synthetic */ void getElapsedMs$annotations() {
    }

    public static /* synthetic */ void getEventType$annotations() {
    }

    public static /* synthetic */ void getFallbackReason$annotations() {
    }

    public static /* synthetic */ void getIngressPoint$annotations() {
    }

    public static /* synthetic */ void getPlatform$annotations() {
    }

    public static /* synthetic */ void getTimeoutMs$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_StandaloneDefaultPermProdRelease(DslpFallbackEvent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.eventType);
        output.encodeStringElement(serialDesc, 1, self.ingressPoint);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.fallbackReason, FallbackReason.NONE.getWireValue())) {
            output.encodeStringElement(serialDesc, 2, self.fallbackReason);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.timeoutMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.timeoutMs);
        }
        output.encodeLongElement(serialDesc, 4, self.elapsedMs);
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && Intrinsics.areEqual(self.platform, "android")) {
            return;
        }
        output.encodeStringElement(serialDesc, 5, self.platform);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIngressPoint() {
        return this.ingressPoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFallbackReason() {
        return this.fallbackReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final DslpFallbackEvent copy(String eventType, String ingressPoint, String fallbackReason, Long timeoutMs, long elapsedMs, String platform) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Intrinsics.checkNotNullParameter(fallbackReason, "fallbackReason");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new DslpFallbackEvent(eventType, ingressPoint, fallbackReason, timeoutMs, elapsedMs, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DslpFallbackEvent)) {
            return false;
        }
        DslpFallbackEvent dslpFallbackEvent = (DslpFallbackEvent) other;
        return Intrinsics.areEqual(this.eventType, dslpFallbackEvent.eventType) && Intrinsics.areEqual(this.ingressPoint, dslpFallbackEvent.ingressPoint) && Intrinsics.areEqual(this.fallbackReason, dslpFallbackEvent.fallbackReason) && Intrinsics.areEqual(this.timeoutMs, dslpFallbackEvent.timeoutMs) && this.elapsedMs == dslpFallbackEvent.elapsedMs && Intrinsics.areEqual(this.platform, dslpFallbackEvent.platform);
    }

    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getFallbackReason() {
        return this.fallbackReason;
    }

    public final String getIngressPoint() {
        return this.ingressPoint;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.eventType.hashCode() * 31, 31, this.ingressPoint), 31, this.fallbackReason);
        Long l2 = this.timeoutMs;
        return this.platform.hashCode() + F$$ExternalSyntheticOutline1.m((iM + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.elapsedMs);
    }

    public String toString() {
        String str = this.eventType;
        String str2 = this.ingressPoint;
        String str3 = this.fallbackReason;
        Long l2 = this.timeoutMs;
        long j2 = this.elapsedMs;
        String str4 = this.platform;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DslpFallbackEvent(eventType=", str, ", ingressPoint=", str2, ", fallbackReason=");
        sbM.append(str3);
        sbM.append(", timeoutMs=");
        sbM.append(l2);
        sbM.append(", elapsedMs=");
        CLElement$$ExternalSyntheticOutline0.m(j2, ", platform=", str4, sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
