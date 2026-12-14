package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteFirst.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RouteFirst;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RouteFirst$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RouteFirst$Builder;)V", "type", "", "getType", "()Ljava/lang/String;", "displayString", "getDisplayString", "config", "", "", "getConfig", "()Ljava/util/Map;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteFirst {
    private final Map<String, Long> config;
    private final String displayString;
    private final String type;

    /* JADX INFO: compiled from: RouteFirst.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\u0016\u001a\u00020\u00002\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ\u0006\u0010\u0017\u001a\u00020\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RouteFirst$Builder;", "", "<init>", "()V", "internaltype", "", "getInternaltype$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltype$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaldisplayString", "getInternaldisplayString$RabbitInstructionServiceClient_Kotlin_release", "setInternaldisplayString$RabbitInstructionServiceClient_Kotlin_release", "internalconfig", "", "", "getInternalconfig$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternalconfig$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "type", "displayString", "config", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RouteFirst;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Map<String, Long> internalconfig;
        private String internaldisplayString;
        private String internaltype;

        public final RouteFirst build() {
            return new RouteFirst(this, null);
        }

        public final Builder config(Map<String, Long> config) {
            this.internalconfig = config;
            return this;
        }

        public final Builder displayString(String displayString) {
            this.internaldisplayString = displayString;
            return this;
        }

        public final Map<String, Long> getInternalconfig$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalconfig;
        }

        /* JADX INFO: renamed from: getInternaldisplayString$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldisplayString() {
            return this.internaldisplayString;
        }

        /* JADX INFO: renamed from: getInternaltype$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltype() {
            return this.internaltype;
        }

        public final void setInternalconfig$RabbitInstructionServiceClient_Kotlin_release(Map<String, Long> map) {
            this.internalconfig = map;
        }

        public final void setInternaldisplayString$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldisplayString = str;
        }

        public final void setInternaltype$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltype = str;
        }

        public final Builder type(String type) {
            this.internaltype = type;
            return this;
        }
    }

    private RouteFirst(Builder builder) {
        String internaltype = builder.getInternaltype();
        Intrinsics.checkNotNull(internaltype);
        this.type = internaltype;
        String internaldisplayString = builder.getInternaldisplayString();
        Intrinsics.checkNotNull(internaldisplayString);
        this.displayString = internaldisplayString;
        this.config = builder.getInternalconfig$RabbitInstructionServiceClient_Kotlin_release();
    }

    public /* synthetic */ RouteFirst(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RouteFirst.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RouteFirst");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RouteFirst) other).hashCode()));
    }

    public final Map<String, Long> getConfig() {
        return this.config;
    }

    public final String getDisplayString() {
        return this.displayString;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.displayString);
        Map<String, Long> map = this.config;
        return iM + (map != null ? map.hashCode() : 0);
    }
}
