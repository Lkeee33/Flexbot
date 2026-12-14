package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline1;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingsV2.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2$Builder;)V", "lastUpdatedTimestampInLocalTimeMillis", "", "getLastUpdatedTimestampInLocalTimeMillis", "()J", "lastUpdatedTimestampInUTCMillis", "getLastUpdatedTimestampInUTCMillis", "positiveKeyFactorDetails", "", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailV2;", "getPositiveKeyFactorDetails", "()Ljava/util/List;", "negativeKeyFactorDetails", "getNegativeKeyFactorDetails", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StandingsV2 {
    private final long lastUpdatedTimestampInLocalTimeMillis;
    private final long lastUpdatedTimestampInUTCMillis;
    private final List<KeyFactorDetailV2> negativeKeyFactorDetails;
    private final List<KeyFactorDetailV2> positiveKeyFactorDetails;

    /* JADX INFO: compiled from: StandingsV2.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001b\u001a\u00020\u00002\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fJ\u0016\u0010\u001c\u001a\u00020\u00002\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fJ\u0006\u0010\u001d\u001a\u00020\u001eR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2$Builder;", "", "<init>", "()V", "internallastUpdatedTimestampInLocalTimeMillis", "", "getInternallastUpdatedTimestampInLocalTimeMillis$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternallastUpdatedTimestampInLocalTimeMillis$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internallastUpdatedTimestampInUTCMillis", "getInternallastUpdatedTimestampInUTCMillis$RabbitInstructionServiceClient_Kotlin_release", "setInternallastUpdatedTimestampInUTCMillis$RabbitInstructionServiceClient_Kotlin_release", "internalpositiveKeyFactorDetails", "", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailV2;", "getInternalpositiveKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalpositiveKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalnegativeKeyFactorDetails", "getInternalnegativeKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release", "setInternalnegativeKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release", "lastUpdatedTimestampInLocalTimeMillis", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2$Builder;", "lastUpdatedTimestampInUTCMillis", "positiveKeyFactorDetails", "negativeKeyFactorDetails", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Long internallastUpdatedTimestampInLocalTimeMillis;
        private Long internallastUpdatedTimestampInUTCMillis;
        private List<KeyFactorDetailV2> internalnegativeKeyFactorDetails;
        private List<KeyFactorDetailV2> internalpositiveKeyFactorDetails;

        public final StandingsV2 build() {
            return new StandingsV2(this, null);
        }

        /* JADX INFO: renamed from: getInternallastUpdatedTimestampInLocalTimeMillis$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternallastUpdatedTimestampInLocalTimeMillis() {
            return this.internallastUpdatedTimestampInLocalTimeMillis;
        }

        /* JADX INFO: renamed from: getInternallastUpdatedTimestampInUTCMillis$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternallastUpdatedTimestampInUTCMillis() {
            return this.internallastUpdatedTimestampInUTCMillis;
        }

        public final List<KeyFactorDetailV2> getInternalnegativeKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalnegativeKeyFactorDetails;
        }

        public final List<KeyFactorDetailV2> getInternalpositiveKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalpositiveKeyFactorDetails;
        }

        public final Builder lastUpdatedTimestampInLocalTimeMillis(Long lastUpdatedTimestampInLocalTimeMillis) {
            this.internallastUpdatedTimestampInLocalTimeMillis = lastUpdatedTimestampInLocalTimeMillis;
            return this;
        }

        public final Builder lastUpdatedTimestampInUTCMillis(Long lastUpdatedTimestampInUTCMillis) {
            this.internallastUpdatedTimestampInUTCMillis = lastUpdatedTimestampInUTCMillis;
            return this;
        }

        public final Builder negativeKeyFactorDetails(List<KeyFactorDetailV2> negativeKeyFactorDetails) {
            this.internalnegativeKeyFactorDetails = negativeKeyFactorDetails;
            return this;
        }

        public final Builder positiveKeyFactorDetails(List<KeyFactorDetailV2> positiveKeyFactorDetails) {
            this.internalpositiveKeyFactorDetails = positiveKeyFactorDetails;
            return this;
        }

        public final void setInternallastUpdatedTimestampInLocalTimeMillis$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internallastUpdatedTimestampInLocalTimeMillis = l2;
        }

        public final void setInternallastUpdatedTimestampInUTCMillis$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internallastUpdatedTimestampInUTCMillis = l2;
        }

        public final void setInternalnegativeKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release(List<KeyFactorDetailV2> list) {
            this.internalnegativeKeyFactorDetails = list;
        }

        public final void setInternalpositiveKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release(List<KeyFactorDetailV2> list) {
            this.internalpositiveKeyFactorDetails = list;
        }
    }

    private StandingsV2(Builder builder) {
        Long internallastUpdatedTimestampInLocalTimeMillis = builder.getInternallastUpdatedTimestampInLocalTimeMillis();
        Intrinsics.checkNotNull(internallastUpdatedTimestampInLocalTimeMillis);
        this.lastUpdatedTimestampInLocalTimeMillis = internallastUpdatedTimestampInLocalTimeMillis.longValue();
        Long internallastUpdatedTimestampInUTCMillis = builder.getInternallastUpdatedTimestampInUTCMillis();
        Intrinsics.checkNotNull(internallastUpdatedTimestampInUTCMillis);
        this.lastUpdatedTimestampInUTCMillis = internallastUpdatedTimestampInUTCMillis.longValue();
        List<KeyFactorDetailV2> internalpositiveKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalpositiveKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalpositiveKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release);
        this.positiveKeyFactorDetails = internalpositiveKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release;
        List<KeyFactorDetailV2> internalnegativeKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalnegativeKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalnegativeKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release);
        this.negativeKeyFactorDetails = internalnegativeKeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ StandingsV2(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, StandingsV2.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.StandingsV2");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((StandingsV2) other).hashCode()));
    }

    public final long getLastUpdatedTimestampInLocalTimeMillis() {
        return this.lastUpdatedTimestampInLocalTimeMillis;
    }

    public final long getLastUpdatedTimestampInUTCMillis() {
        return this.lastUpdatedTimestampInUTCMillis;
    }

    public final List<KeyFactorDetailV2> getNegativeKeyFactorDetails() {
        return this.negativeKeyFactorDetails;
    }

    public final List<KeyFactorDetailV2> getPositiveKeyFactorDetails() {
        return this.positiveKeyFactorDetails;
    }

    public int hashCode() {
        return this.negativeKeyFactorDetails.toString().hashCode() + ((this.positiveKeyFactorDetails.toString().hashCode() + F$$ExternalSyntheticOutline1.m(Long.hashCode(this.lastUpdatedTimestampInLocalTimeMillis) * 31, 31, this.lastUpdatedTimestampInUTCMillis)) * 31);
    }
}
