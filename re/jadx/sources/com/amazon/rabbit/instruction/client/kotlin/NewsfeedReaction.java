package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedReaction.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedReaction;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedReaction$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedReaction$Builder;)V", "reactionKey", "", "getReactionKey", "()Ljava/lang/String;", "value", "", "getValue", "()Z", "equals", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedReaction {
    private final String reactionKey;
    private final boolean value;

    /* JADX INFO: compiled from: NewsfeedReaction.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedReaction$Builder;", "", "<init>", "()V", "internalreactionKey", "", "getInternalreactionKey$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalreactionKey$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalvalue", "", "getInternalvalue$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalvalue$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "reactionKey", "value", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedReaction$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedReaction;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalreactionKey;
        private Boolean internalvalue;

        public final NewsfeedReaction build() {
            return new NewsfeedReaction(this, null);
        }

        /* JADX INFO: renamed from: getInternalreactionKey$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalreactionKey() {
            return this.internalreactionKey;
        }

        /* JADX INFO: renamed from: getInternalvalue$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalvalue() {
            return this.internalvalue;
        }

        public final Builder reactionKey(String reactionKey) {
            this.internalreactionKey = reactionKey;
            return this;
        }

        public final void setInternalreactionKey$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalreactionKey = str;
        }

        public final void setInternalvalue$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalvalue = bool;
        }

        public final Builder value(Boolean value) {
            this.internalvalue = value;
            return this;
        }
    }

    private NewsfeedReaction(Builder builder) {
        String internalreactionKey = builder.getInternalreactionKey();
        Intrinsics.checkNotNull(internalreactionKey);
        this.reactionKey = internalreactionKey;
        Boolean internalvalue = builder.getInternalvalue();
        Intrinsics.checkNotNull(internalvalue);
        this.value = internalvalue.booleanValue();
    }

    public /* synthetic */ NewsfeedReaction(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NewsfeedReaction.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NewsfeedReaction");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NewsfeedReaction) other).hashCode()));
    }

    public final String getReactionKey() {
        return this.reactionKey;
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return Boolean.hashCode(this.value) + (this.reactionKey.hashCode() * 31);
    }
}
