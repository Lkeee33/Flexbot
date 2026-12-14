package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetriggerOtpEventData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0082\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RetriggerOtpEventData;", "Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RetriggerOtpEventData$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RetriggerOtpEventData$Builder;)V", "customerAddressId", "", "getCustomerAddressId", "()Ljava/lang/String;", "useCase", "getUseCase", "marketplaceId", "getMarketplaceId", "directedCustomerId", "getDirectedCustomerId", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RetriggerOtpEventData extends TypeSpecificEventData {
    private final String customerAddressId;
    private final String directedCustomerId;
    private final String marketplaceId;
    private final String useCase;

    /* JADX INFO: compiled from: RetriggerOtpEventData.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0017\u001a\u00020\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RetriggerOtpEventData$Builder;", "", "<init>", "()V", "internaldirectedCustomerId", "", "getInternaldirectedCustomerId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaldirectedCustomerId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalcustomerAddressId", "getInternalcustomerAddressId$RabbitInstructionServiceClient_Kotlin_release", "setInternalcustomerAddressId$RabbitInstructionServiceClient_Kotlin_release", "internaluseCase", "getInternaluseCase$RabbitInstructionServiceClient_Kotlin_release", "setInternaluseCase$RabbitInstructionServiceClient_Kotlin_release", "internalmarketplaceId", "getInternalmarketplaceId$RabbitInstructionServiceClient_Kotlin_release", "setInternalmarketplaceId$RabbitInstructionServiceClient_Kotlin_release", "directedCustomerId", "customerAddressId", "useCase", "marketplaceId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RetriggerOtpEventData;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalcustomerAddressId;
        private String internaldirectedCustomerId;
        private String internalmarketplaceId;
        private String internaluseCase;

        public final RetriggerOtpEventData build() {
            return new RetriggerOtpEventData(this, null);
        }

        public final Builder customerAddressId(String customerAddressId) {
            this.internalcustomerAddressId = customerAddressId;
            return this;
        }

        public final Builder directedCustomerId(String directedCustomerId) {
            this.internaldirectedCustomerId = directedCustomerId;
            return this;
        }

        /* JADX INFO: renamed from: getInternalcustomerAddressId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcustomerAddressId() {
            return this.internalcustomerAddressId;
        }

        /* JADX INFO: renamed from: getInternaldirectedCustomerId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldirectedCustomerId() {
            return this.internaldirectedCustomerId;
        }

        /* JADX INFO: renamed from: getInternalmarketplaceId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalmarketplaceId() {
            return this.internalmarketplaceId;
        }

        /* JADX INFO: renamed from: getInternaluseCase$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaluseCase() {
            return this.internaluseCase;
        }

        public final Builder marketplaceId(String marketplaceId) {
            this.internalmarketplaceId = marketplaceId;
            return this;
        }

        public final void setInternalcustomerAddressId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcustomerAddressId = str;
        }

        public final void setInternaldirectedCustomerId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldirectedCustomerId = str;
        }

        public final void setInternalmarketplaceId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalmarketplaceId = str;
        }

        public final void setInternaluseCase$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaluseCase = str;
        }

        public final Builder useCase(String useCase) {
            this.internaluseCase = useCase;
            return this;
        }
    }

    private RetriggerOtpEventData(Builder builder) {
        String internalcustomerAddressId = builder.getInternalcustomerAddressId();
        Intrinsics.checkNotNull(internalcustomerAddressId);
        this.customerAddressId = internalcustomerAddressId;
        String internaluseCase = builder.getInternaluseCase();
        Intrinsics.checkNotNull(internaluseCase);
        this.useCase = internaluseCase;
        String internalmarketplaceId = builder.getInternalmarketplaceId();
        Intrinsics.checkNotNull(internalmarketplaceId);
        this.marketplaceId = internalmarketplaceId;
        this.directedCustomerId = builder.getInternaldirectedCustomerId();
    }

    public /* synthetic */ RetriggerOtpEventData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RetriggerOtpEventData.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RetriggerOtpEventData");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RetriggerOtpEventData) other).hashCode()));
    }

    public final String getCustomerAddressId() {
        return this.customerAddressId;
    }

    public final String getDirectedCustomerId() {
        return this.directedCustomerId;
    }

    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    public final String getUseCase() {
        return this.useCase;
    }

    public int hashCode() {
        String str = this.directedCustomerId;
        return this.marketplaceId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((str != null ? str.hashCode() : 0) * 31, 31, this.customerAddressId), 31, this.useCase);
    }
}
