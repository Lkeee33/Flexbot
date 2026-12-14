package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyFactor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactor;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactor$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactor$Builder;)V", "standing", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "getStanding", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "keyFactorDetails", "", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetail;", "getKeyFactorDetails", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyFactor {
    private final List<KeyFactorDetail> keyFactorDetails;
    private final ProviderStanding standing;

    /* JADX INFO: compiled from: KeyFactor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0012\u001a\u00020\u00002\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u0006\u0010\u0013\u001a\u00020\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactor$Builder;", "", "<init>", "()V", "internalstanding", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "getInternalstanding$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "setInternalstanding$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;)V", "internalkeyFactorDetails", "", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetail;", "getInternalkeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalkeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "standing", "keyFactorDetails", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactor;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<KeyFactorDetail> internalkeyFactorDetails;
        private ProviderStanding internalstanding;

        public final KeyFactor build() {
            return new KeyFactor(this, null);
        }

        public final List<KeyFactorDetail> getInternalkeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalkeyFactorDetails;
        }

        /* JADX INFO: renamed from: getInternalstanding$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ProviderStanding getInternalstanding() {
            return this.internalstanding;
        }

        public final Builder keyFactorDetails(List<KeyFactorDetail> keyFactorDetails) {
            this.internalkeyFactorDetails = keyFactorDetails;
            return this;
        }

        public final void setInternalkeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release(List<KeyFactorDetail> list) {
            this.internalkeyFactorDetails = list;
        }

        public final void setInternalstanding$RabbitInstructionServiceClient_Kotlin_release(ProviderStanding providerStanding) {
            this.internalstanding = providerStanding;
        }

        public final Builder standing(ProviderStanding standing) {
            this.internalstanding = standing;
            return this;
        }
    }

    private KeyFactor(Builder builder) {
        ProviderStanding internalstanding = builder.getInternalstanding();
        Intrinsics.checkNotNull(internalstanding);
        this.standing = internalstanding;
        this.keyFactorDetails = builder.getInternalkeyFactorDetails$RabbitInstructionServiceClient_Kotlin_release();
    }

    public /* synthetic */ KeyFactor(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, KeyFactor.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.KeyFactor");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((KeyFactor) other).hashCode()));
    }

    public final List<KeyFactorDetail> getKeyFactorDetails() {
        return this.keyFactorDetails;
    }

    public final ProviderStanding getStanding() {
        return this.standing;
    }

    public int hashCode() {
        int iHashCode = this.standing.toString().hashCode() * 31;
        List<KeyFactorDetail> list = this.keyFactorDetails;
        String string = list != null ? list.toString() : null;
        return iHashCode + (string != null ? string.hashCode() : 0);
    }
}
