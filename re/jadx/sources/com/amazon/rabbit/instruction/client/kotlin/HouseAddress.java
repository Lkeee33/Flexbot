package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HouseAddress.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress$Builder;)V", "houseNumber", "", "getHouseNumber", "()Ljava/lang/String;", "streetName", "getStreetName", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HouseAddress {
    private final String houseNumber;
    private final String streetName;

    /* JADX INFO: compiled from: HouseAddress.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress$Builder;", "", "<init>", "()V", "internalhouseNumber", "", "getInternalhouseNumber$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalhouseNumber$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalstreetName", "getInternalstreetName$RabbitInstructionServiceClient_Kotlin_release", "setInternalstreetName$RabbitInstructionServiceClient_Kotlin_release", "houseNumber", "streetName", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/HouseAddress;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalhouseNumber;
        private String internalstreetName;

        public final HouseAddress build() {
            return new HouseAddress(this, null);
        }

        /* JADX INFO: renamed from: getInternalhouseNumber$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalhouseNumber() {
            return this.internalhouseNumber;
        }

        /* JADX INFO: renamed from: getInternalstreetName$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstreetName() {
            return this.internalstreetName;
        }

        public final Builder houseNumber(String houseNumber) {
            this.internalhouseNumber = houseNumber;
            return this;
        }

        public final void setInternalhouseNumber$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalhouseNumber = str;
        }

        public final void setInternalstreetName$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstreetName = str;
        }

        public final Builder streetName(String streetName) {
            this.internalstreetName = streetName;
            return this;
        }
    }

    private HouseAddress(Builder builder) {
        String internalhouseNumber = builder.getInternalhouseNumber();
        Intrinsics.checkNotNull(internalhouseNumber);
        this.houseNumber = internalhouseNumber;
        String internalstreetName = builder.getInternalstreetName();
        Intrinsics.checkNotNull(internalstreetName);
        this.streetName = internalstreetName;
    }

    public /* synthetic */ HouseAddress(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, HouseAddress.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.HouseAddress");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((HouseAddress) other).hashCode()));
    }

    public final String getHouseNumber() {
        return this.houseNumber;
    }

    public final String getStreetName() {
        return this.streetName;
    }

    public int hashCode() {
        return this.streetName.hashCode() + (this.houseNumber.hashCode() * 31);
    }
}
