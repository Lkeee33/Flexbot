package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverallProviderStanding.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding$Builder;)V", "overallStanding", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "getOverallStanding", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "strengths", "", "getStrengths", "()Ljava/util/List;", "weaknesses", "getWeaknesses", "keyFactors", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactor;", "getKeyFactors", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OverallProviderStanding {
    private final List<KeyFactor> keyFactors;
    private final ProviderStanding overallStanding;
    private final List<ProviderStanding> strengths;
    private final List<ProviderStanding> weaknesses;

    /* JADX INFO: compiled from: OverallProviderStanding.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0018\u001a\u00020\u00002\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bJ\u0016\u0010\u0019\u001a\u00020\u00002\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bJ\u0016\u0010\u001a\u001a\u00020\u00002\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000bJ\u0006\u0010\u001b\u001a\u00020\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding$Builder;", "", "<init>", "()V", "internaloverallStanding", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "getInternaloverallStanding$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "setInternaloverallStanding$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;)V", "internalstrengths", "", "getInternalstrengths$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalstrengths$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalweaknesses", "getInternalweaknesses$RabbitInstructionServiceClient_Kotlin_release", "setInternalweaknesses$RabbitInstructionServiceClient_Kotlin_release", "internalkeyFactors", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactor;", "getInternalkeyFactors$RabbitInstructionServiceClient_Kotlin_release", "setInternalkeyFactors$RabbitInstructionServiceClient_Kotlin_release", "overallStanding", "strengths", "weaknesses", "keyFactors", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<KeyFactor> internalkeyFactors;
        private ProviderStanding internaloverallStanding;
        private List<ProviderStanding> internalstrengths;
        private List<ProviderStanding> internalweaknesses;

        public final OverallProviderStanding build() {
            return new OverallProviderStanding(this, null);
        }

        public final List<KeyFactor> getInternalkeyFactors$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalkeyFactors;
        }

        /* JADX INFO: renamed from: getInternaloverallStanding$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ProviderStanding getInternaloverallStanding() {
            return this.internaloverallStanding;
        }

        public final List<ProviderStanding> getInternalstrengths$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalstrengths;
        }

        public final List<ProviderStanding> getInternalweaknesses$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalweaknesses;
        }

        public final Builder keyFactors(List<KeyFactor> keyFactors) {
            this.internalkeyFactors = keyFactors;
            return this;
        }

        public final Builder overallStanding(ProviderStanding overallStanding) {
            this.internaloverallStanding = overallStanding;
            return this;
        }

        public final void setInternalkeyFactors$RabbitInstructionServiceClient_Kotlin_release(List<KeyFactor> list) {
            this.internalkeyFactors = list;
        }

        public final void setInternaloverallStanding$RabbitInstructionServiceClient_Kotlin_release(ProviderStanding providerStanding) {
            this.internaloverallStanding = providerStanding;
        }

        public final void setInternalstrengths$RabbitInstructionServiceClient_Kotlin_release(List<ProviderStanding> list) {
            this.internalstrengths = list;
        }

        public final void setInternalweaknesses$RabbitInstructionServiceClient_Kotlin_release(List<ProviderStanding> list) {
            this.internalweaknesses = list;
        }

        public final Builder strengths(List<ProviderStanding> strengths) {
            this.internalstrengths = strengths;
            return this;
        }

        public final Builder weaknesses(List<ProviderStanding> weaknesses) {
            this.internalweaknesses = weaknesses;
            return this;
        }
    }

    private OverallProviderStanding(Builder builder) {
        ProviderStanding internaloverallStanding = builder.getInternaloverallStanding();
        Intrinsics.checkNotNull(internaloverallStanding);
        this.overallStanding = internaloverallStanding;
        this.strengths = builder.getInternalstrengths$RabbitInstructionServiceClient_Kotlin_release();
        this.weaknesses = builder.getInternalweaknesses$RabbitInstructionServiceClient_Kotlin_release();
        this.keyFactors = builder.getInternalkeyFactors$RabbitInstructionServiceClient_Kotlin_release();
    }

    public /* synthetic */ OverallProviderStanding(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, OverallProviderStanding.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.OverallProviderStanding");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((OverallProviderStanding) other).hashCode()));
    }

    public final List<KeyFactor> getKeyFactors() {
        return this.keyFactors;
    }

    public final ProviderStanding getOverallStanding() {
        return this.overallStanding;
    }

    public final List<ProviderStanding> getStrengths() {
        return this.strengths;
    }

    public final List<ProviderStanding> getWeaknesses() {
        return this.weaknesses;
    }

    public int hashCode() {
        int iHashCode = this.overallStanding.toString().hashCode() * 31;
        List<ProviderStanding> list = this.strengths;
        String string = list != null ? list.toString() : null;
        int iHashCode2 = (iHashCode + (string != null ? string.hashCode() : 0)) * 31;
        List<ProviderStanding> list2 = this.weaknesses;
        String string2 = list2 != null ? list2.toString() : null;
        int iHashCode3 = (iHashCode2 + (string2 != null ? string2.hashCode() : 0)) * 31;
        List<KeyFactor> list3 = this.keyFactors;
        String string3 = list3 != null ? list3.toString() : null;
        return iHashCode3 + (string3 != null ? string3.hashCode() : 0);
    }
}
