package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RiseEvent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RiseEvent;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RiseEvent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RiseEvent$Builder;)V", "serverTimestamp", "Ljava/util/Date;", "getServerTimestamp", "()Ljava/util/Date;", "event", "Lcom/amazon/rabbit/instruction/client/kotlin/Event;", "getEvent", "()Lcom/amazon/rabbit/instruction/client/kotlin/Event;", "provider", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData;", "getProvider", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RiseEvent {
    private final Event event;
    private final ProviderData provider;
    private final Date serverTimestamp;

    /* JADX INFO: compiled from: RiseEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0019\u001a\u00020\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RiseEvent$Builder;", "", "<init>", "()V", "internalserverTimestamp", "Ljava/util/Date;", "getInternalserverTimestamp$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Date;", "setInternalserverTimestamp$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Date;)V", "internalevent", "Lcom/amazon/rabbit/instruction/client/kotlin/Event;", "getInternalevent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/Event;", "setInternalevent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/Event;)V", "internalprovider", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData;", "getInternalprovider$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData;", "setInternalprovider$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData;)V", "serverTimestamp", "event", "provider", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RiseEvent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Event internalevent;
        private ProviderData internalprovider;
        private Date internalserverTimestamp;

        public final RiseEvent build() {
            return new RiseEvent(this, null);
        }

        public final Builder event(Event event) {
            this.internalevent = event;
            return this;
        }

        /* JADX INFO: renamed from: getInternalevent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Event getInternalevent() {
            return this.internalevent;
        }

        /* JADX INFO: renamed from: getInternalprovider$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ProviderData getInternalprovider() {
            return this.internalprovider;
        }

        /* JADX INFO: renamed from: getInternalserverTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Date getInternalserverTimestamp() {
            return this.internalserverTimestamp;
        }

        public final Builder provider(ProviderData provider) {
            this.internalprovider = provider;
            return this;
        }

        public final Builder serverTimestamp(Date serverTimestamp) {
            this.internalserverTimestamp = serverTimestamp;
            return this;
        }

        public final void setInternalevent$RabbitInstructionServiceClient_Kotlin_release(Event event) {
            this.internalevent = event;
        }

        public final void setInternalprovider$RabbitInstructionServiceClient_Kotlin_release(ProviderData providerData) {
            this.internalprovider = providerData;
        }

        public final void setInternalserverTimestamp$RabbitInstructionServiceClient_Kotlin_release(Date date) {
            this.internalserverTimestamp = date;
        }
    }

    private RiseEvent(Builder builder) {
        this.serverTimestamp = builder.getInternalserverTimestamp();
        this.event = builder.getInternalevent();
        this.provider = builder.getInternalprovider();
    }

    public /* synthetic */ RiseEvent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RiseEvent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RiseEvent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RiseEvent) other).hashCode()));
    }

    public final Event getEvent() {
        return this.event;
    }

    public final ProviderData getProvider() {
        return this.provider;
    }

    public final Date getServerTimestamp() {
        return this.serverTimestamp;
    }

    public int hashCode() {
        Date date = this.serverTimestamp;
        String string = date != null ? date.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        Event event = this.event;
        String string2 = event != null ? event.toString() : null;
        int iHashCode2 = (iHashCode + (string2 != null ? string2.hashCode() : 0)) * 31;
        ProviderData providerData = this.provider;
        String string3 = providerData != null ? providerData.toString() : null;
        return iHashCode2 + (string3 != null ? string3.hashCode() : 0);
    }
}
