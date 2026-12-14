package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyFactorDetailIssueHistory.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u000bH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory$Builder;)V", "keyFactorDetailName", "", "getKeyFactorDetailName", "()Ljava/lang/String;", "issuesCount", "", "getIssuesCount", "()I", "descriptionKey", "getDescriptionKey", "issuesHistory", "", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssue;", "getIssuesHistory", "()Ljava/util/List;", "equals", "", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyFactorDetailIssueHistory {
    private final String descriptionKey;
    private final int issuesCount;
    private final List<KeyFactorDetailIssue> issuesHistory;
    private final String keyFactorDetailName;

    /* JADX INFO: compiled from: KeyFactorDetailIssueHistory.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u001f\u001a\u00020\u00002\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015J\u0006\u0010 \u001a\u00020!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory$Builder;", "", "<init>", "()V", "internalkeyFactorDetailName", "", "getInternalkeyFactorDetailName$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalkeyFactorDetailName$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalissuesCount", "", "getInternalissuesCount$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalissuesCount$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internaldescriptionKey", "getInternaldescriptionKey$RabbitInstructionServiceClient_Kotlin_release", "setInternaldescriptionKey$RabbitInstructionServiceClient_Kotlin_release", "internalissuesHistory", "", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssue;", "getInternalissuesHistory$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalissuesHistory$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "keyFactorDetailName", "issuesCount", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory$Builder;", "descriptionKey", "issuesHistory", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaldescriptionKey;
        private Integer internalissuesCount;
        private List<KeyFactorDetailIssue> internalissuesHistory;
        private String internalkeyFactorDetailName;

        public final KeyFactorDetailIssueHistory build() {
            return new KeyFactorDetailIssueHistory(this, null);
        }

        public final Builder descriptionKey(String descriptionKey) {
            this.internaldescriptionKey = descriptionKey;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldescriptionKey$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldescriptionKey() {
            return this.internaldescriptionKey;
        }

        /* JADX INFO: renamed from: getInternalissuesCount$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalissuesCount() {
            return this.internalissuesCount;
        }

        public final List<KeyFactorDetailIssue> getInternalissuesHistory$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalissuesHistory;
        }

        /* JADX INFO: renamed from: getInternalkeyFactorDetailName$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalkeyFactorDetailName() {
            return this.internalkeyFactorDetailName;
        }

        public final Builder issuesCount(Integer issuesCount) {
            this.internalissuesCount = issuesCount;
            return this;
        }

        public final Builder issuesHistory(List<KeyFactorDetailIssue> issuesHistory) {
            this.internalissuesHistory = issuesHistory;
            return this;
        }

        public final Builder keyFactorDetailName(String keyFactorDetailName) {
            this.internalkeyFactorDetailName = keyFactorDetailName;
            return this;
        }

        public final void setInternaldescriptionKey$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldescriptionKey = str;
        }

        public final void setInternalissuesCount$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalissuesCount = num;
        }

        public final void setInternalissuesHistory$RabbitInstructionServiceClient_Kotlin_release(List<KeyFactorDetailIssue> list) {
            this.internalissuesHistory = list;
        }

        public final void setInternalkeyFactorDetailName$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalkeyFactorDetailName = str;
        }
    }

    private KeyFactorDetailIssueHistory(Builder builder) {
        String internalkeyFactorDetailName = builder.getInternalkeyFactorDetailName();
        Intrinsics.checkNotNull(internalkeyFactorDetailName);
        this.keyFactorDetailName = internalkeyFactorDetailName;
        Integer internalissuesCount = builder.getInternalissuesCount();
        Intrinsics.checkNotNull(internalissuesCount);
        this.issuesCount = internalissuesCount.intValue();
        String internaldescriptionKey = builder.getInternaldescriptionKey();
        Intrinsics.checkNotNull(internaldescriptionKey);
        this.descriptionKey = internaldescriptionKey;
        List<KeyFactorDetailIssue> internalissuesHistory$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalissuesHistory$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalissuesHistory$RabbitInstructionServiceClient_Kotlin_release);
        this.issuesHistory = internalissuesHistory$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ KeyFactorDetailIssueHistory(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, KeyFactorDetailIssueHistory.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.KeyFactorDetailIssueHistory");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((KeyFactorDetailIssueHistory) other).hashCode()));
    }

    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final int getIssuesCount() {
        return this.issuesCount;
    }

    public final List<KeyFactorDetailIssue> getIssuesHistory() {
        return this.issuesHistory;
    }

    public final String getKeyFactorDetailName() {
        return this.keyFactorDetailName;
    }

    public int hashCode() {
        return this.issuesHistory.toString().hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.issuesCount, this.keyFactorDetailName.hashCode() * 31, 31), 31, this.descriptionKey);
    }
}
