package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeWindow.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow$Builder;)V", "end", "", "getEnd", "()J", "start", "getStart", "()Ljava/lang/Long;", "Ljava/lang/Long;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeWindow {
    private final long end;
    private final Long start;

    /* JADX INFO: compiled from: TimeWindow.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow$Builder;", "", "<init>", "()V", "internalstart", "", "getInternalstart$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalstart$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internalend", "getInternalend$RabbitInstructionServiceClient_Kotlin_release", "setInternalend$RabbitInstructionServiceClient_Kotlin_release", "start", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow$Builder;", "end", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/TimeWindow;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Long internalend;
        private Long internalstart;

        public final TimeWindow build() {
            return new TimeWindow(this, null);
        }

        public final Builder end(Long end) {
            this.internalend = end;
            return this;
        }

        /* JADX INFO: renamed from: getInternalend$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalend() {
            return this.internalend;
        }

        /* JADX INFO: renamed from: getInternalstart$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalstart() {
            return this.internalstart;
        }

        public final void setInternalend$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalend = l2;
        }

        public final void setInternalstart$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalstart = l2;
        }

        public final Builder start(Long start) {
            this.internalstart = start;
            return this;
        }
    }

    private TimeWindow(Builder builder) {
        Long internalend = builder.getInternalend();
        Intrinsics.checkNotNull(internalend);
        this.end = internalend.longValue();
        this.start = builder.getInternalstart();
    }

    public /* synthetic */ TimeWindow(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, TimeWindow.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.TimeWindow");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((TimeWindow) other).hashCode()));
    }

    public final long getEnd() {
        return this.end;
    }

    public final Long getStart() {
        return this.start;
    }

    public int hashCode() {
        Long l2 = this.start;
        return Long.hashCode(this.end) + ((l2 != null ? Long.hashCode(l2.longValue()) : 0) * 31);
    }
}
