package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline1;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedItemIdentifier.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier$Builder;)V", "id", "", "getId", "()Ljava/lang/String;", "version", "", "getVersion", "()J", ExtendedNewsfeedRow.REACTIONS, "", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedReaction;", "getReactions", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedItemIdentifier {
    private final String id;
    private final List<NewsfeedReaction> reactions;
    private final long version;

    /* JADX INFO: compiled from: NewsfeedItemIdentifier.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00002\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u0006\u0010\u001c\u001a\u00020\u001dR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier$Builder;", "", "<init>", "()V", "internalid", "", "getInternalid$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalid$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalversion", "", "getInternalversion$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalversion$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internalreactions", "", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedReaction;", "getInternalreactions$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalreactions$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "id", "version", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier$Builder;", ExtendedNewsfeedRow.REACTIONS, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalid;
        private List<NewsfeedReaction> internalreactions;
        private Long internalversion;

        public final NewsfeedItemIdentifier build() {
            return new NewsfeedItemIdentifier(this, null);
        }

        /* JADX INFO: renamed from: getInternalid$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalid() {
            return this.internalid;
        }

        public final List<NewsfeedReaction> getInternalreactions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalreactions;
        }

        /* JADX INFO: renamed from: getInternalversion$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalversion() {
            return this.internalversion;
        }

        public final Builder id(String id) {
            this.internalid = id;
            return this;
        }

        public final Builder reactions(List<NewsfeedReaction> reactions) {
            this.internalreactions = reactions;
            return this;
        }

        public final void setInternalid$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalid = str;
        }

        public final void setInternalreactions$RabbitInstructionServiceClient_Kotlin_release(List<NewsfeedReaction> list) {
            this.internalreactions = list;
        }

        public final void setInternalversion$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalversion = l2;
        }

        public final Builder version(Long version) {
            this.internalversion = version;
            return this;
        }
    }

    private NewsfeedItemIdentifier(Builder builder) {
        String internalid = builder.getInternalid();
        Intrinsics.checkNotNull(internalid);
        this.id = internalid;
        Long internalversion = builder.getInternalversion();
        Intrinsics.checkNotNull(internalversion);
        this.version = internalversion.longValue();
        this.reactions = builder.getInternalreactions$RabbitInstructionServiceClient_Kotlin_release();
    }

    public /* synthetic */ NewsfeedItemIdentifier(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NewsfeedItemIdentifier.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NewsfeedItemIdentifier");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NewsfeedItemIdentifier) other).hashCode()));
    }

    public final String getId() {
        return this.id;
    }

    public final List<NewsfeedReaction> getReactions() {
        return this.reactions;
    }

    public final long getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(this.id.hashCode() * 31, 31, this.version);
        List<NewsfeedReaction> list = this.reactions;
        String string = list != null ? list.toString() : null;
        return iM + (string != null ? string.hashCode() : 0);
    }
}
