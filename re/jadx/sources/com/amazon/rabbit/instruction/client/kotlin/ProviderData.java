package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData$Builder;)V", "providerId", "", "getProviderId", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProviderData {
    private final String providerId;

    /* JADX INFO: compiled from: ProviderData.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData$Builder;", "", "<init>", "()V", "internalproviderId", "", "getInternalproviderId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalproviderId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "providerId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderData;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalproviderId;

        public final ProviderData build() {
            return new ProviderData(this, null);
        }

        /* JADX INFO: renamed from: getInternalproviderId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalproviderId() {
            return this.internalproviderId;
        }

        public final Builder providerId(String providerId) {
            this.internalproviderId = providerId;
            return this;
        }

        public final void setInternalproviderId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalproviderId = str;
        }
    }

    private ProviderData(Builder builder) {
        this.providerId = builder.getInternalproviderId();
    }

    public /* synthetic */ ProviderData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ProviderData.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ProviderData");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ProviderData) other).hashCode()));
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public int hashCode() {
        String str = this.providerId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
