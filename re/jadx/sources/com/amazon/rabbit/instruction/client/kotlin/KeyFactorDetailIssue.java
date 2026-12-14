package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyFactorDetailIssue.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssue;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssue$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssue$Builder;)V", "issueTimestampInLocalTimeMillis", "", "getIssueTimestampInLocalTimeMillis", "()J", "issueTimestampInUTCMillis", "getIssueTimestampInUTCMillis", "issueDescriptionKey", "", "getIssueDescriptionKey", "()Ljava/lang/String;", "issueDescriptionPlaceholderValues", "", "getIssueDescriptionPlaceholderValues", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyFactorDetailIssue {
    private final String issueDescriptionKey;
    private final List<String> issueDescriptionPlaceholderValues;
    private final long issueTimestampInLocalTimeMillis;
    private final long issueTimestampInUTCMillis;

    /* JADX INFO: compiled from: KeyFactorDetailIssue.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u001e\u001a\u00020\u00002\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0015J\u0006\u0010\u001f\u001a\u00020 R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssue$Builder;", "", "<init>", "()V", "internalissueTimestampInLocalTimeMillis", "", "getInternalissueTimestampInLocalTimeMillis$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalissueTimestampInLocalTimeMillis$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internalissueTimestampInUTCMillis", "getInternalissueTimestampInUTCMillis$RabbitInstructionServiceClient_Kotlin_release", "setInternalissueTimestampInUTCMillis$RabbitInstructionServiceClient_Kotlin_release", "internalissueDescriptionKey", "", "getInternalissueDescriptionKey$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalissueDescriptionKey$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalissueDescriptionPlaceholderValues", "", "getInternalissueDescriptionPlaceholderValues$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalissueDescriptionPlaceholderValues$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "issueTimestampInLocalTimeMillis", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssue$Builder;", "issueTimestampInUTCMillis", "issueDescriptionKey", "issueDescriptionPlaceholderValues", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssue;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalissueDescriptionKey;
        private List<String> internalissueDescriptionPlaceholderValues;
        private Long internalissueTimestampInLocalTimeMillis;
        private Long internalissueTimestampInUTCMillis;

        public final KeyFactorDetailIssue build() {
            return new KeyFactorDetailIssue(this, null);
        }

        /* JADX INFO: renamed from: getInternalissueDescriptionKey$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalissueDescriptionKey() {
            return this.internalissueDescriptionKey;
        }

        public final List<String> getInternalissueDescriptionPlaceholderValues$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalissueDescriptionPlaceholderValues;
        }

        /* JADX INFO: renamed from: getInternalissueTimestampInLocalTimeMillis$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalissueTimestampInLocalTimeMillis() {
            return this.internalissueTimestampInLocalTimeMillis;
        }

        /* JADX INFO: renamed from: getInternalissueTimestampInUTCMillis$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalissueTimestampInUTCMillis() {
            return this.internalissueTimestampInUTCMillis;
        }

        public final Builder issueDescriptionKey(String issueDescriptionKey) {
            this.internalissueDescriptionKey = issueDescriptionKey;
            return this;
        }

        public final Builder issueDescriptionPlaceholderValues(List<String> issueDescriptionPlaceholderValues) {
            this.internalissueDescriptionPlaceholderValues = issueDescriptionPlaceholderValues;
            return this;
        }

        public final Builder issueTimestampInLocalTimeMillis(Long issueTimestampInLocalTimeMillis) {
            this.internalissueTimestampInLocalTimeMillis = issueTimestampInLocalTimeMillis;
            return this;
        }

        public final Builder issueTimestampInUTCMillis(Long issueTimestampInUTCMillis) {
            this.internalissueTimestampInUTCMillis = issueTimestampInUTCMillis;
            return this;
        }

        public final void setInternalissueDescriptionKey$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalissueDescriptionKey = str;
        }

        public final void setInternalissueDescriptionPlaceholderValues$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalissueDescriptionPlaceholderValues = list;
        }

        public final void setInternalissueTimestampInLocalTimeMillis$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalissueTimestampInLocalTimeMillis = l2;
        }

        public final void setInternalissueTimestampInUTCMillis$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalissueTimestampInUTCMillis = l2;
        }
    }

    private KeyFactorDetailIssue(Builder builder) {
        Long internalissueTimestampInLocalTimeMillis = builder.getInternalissueTimestampInLocalTimeMillis();
        Intrinsics.checkNotNull(internalissueTimestampInLocalTimeMillis);
        this.issueTimestampInLocalTimeMillis = internalissueTimestampInLocalTimeMillis.longValue();
        Long internalissueTimestampInUTCMillis = builder.getInternalissueTimestampInUTCMillis();
        Intrinsics.checkNotNull(internalissueTimestampInUTCMillis);
        this.issueTimestampInUTCMillis = internalissueTimestampInUTCMillis.longValue();
        String internalissueDescriptionKey = builder.getInternalissueDescriptionKey();
        Intrinsics.checkNotNull(internalissueDescriptionKey);
        this.issueDescriptionKey = internalissueDescriptionKey;
        List<String> internalissueDescriptionPlaceholderValues$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalissueDescriptionPlaceholderValues$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalissueDescriptionPlaceholderValues$RabbitInstructionServiceClient_Kotlin_release);
        this.issueDescriptionPlaceholderValues = internalissueDescriptionPlaceholderValues$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ KeyFactorDetailIssue(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, KeyFactorDetailIssue.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.KeyFactorDetailIssue");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((KeyFactorDetailIssue) other).hashCode()));
    }

    public final String getIssueDescriptionKey() {
        return this.issueDescriptionKey;
    }

    public final List<String> getIssueDescriptionPlaceholderValues() {
        return this.issueDescriptionPlaceholderValues;
    }

    public final long getIssueTimestampInLocalTimeMillis() {
        return this.issueTimestampInLocalTimeMillis;
    }

    public final long getIssueTimestampInUTCMillis() {
        return this.issueTimestampInUTCMillis;
    }

    public int hashCode() {
        return this.issueDescriptionPlaceholderValues.hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(Long.hashCode(this.issueTimestampInLocalTimeMillis) * 31, 31, this.issueTimestampInUTCMillis), 31, this.issueDescriptionKey);
    }
}
