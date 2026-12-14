package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.communication.homescreen.brics.newsfeed.utils.NewsfeedEventUtils;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedEventContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0082\u0004J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Builder;)V", "action", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Action;", "getAction", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Action;", "newsfeedItemIds", "", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;", "getNewsfeedItemIds", "()Ljava/util/List;", "availableReactionsKey", "", "getAvailableReactionsKey", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", JsonDocumentFields.ACTION, "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedEventContent extends EventContent {
    private final Action action;
    private final String availableReactionsKey;
    private final List<NewsfeedItemIdentifier> newsfeedItemIds;

    /* JADX INFO: compiled from: NewsfeedEventContent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Action;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", NewsfeedEventUtils.EVENT_ACTION_PROCESSED, NewsfeedEventUtils.EVENT_ACTION_DISPLAYED, "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Action {
        PROCESSED(NewsfeedEventUtils.EVENT_ACTION_PROCESSED),
        DISPLAYED(NewsfeedEventUtils.EVENT_ACTION_DISPLAYED);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        Action(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: NewsfeedEventContent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0018\u001a\u00020\u00002\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u001a\u001a\u00020\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Builder;", "", "<init>", "()V", "internalaction", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Action;", "getInternalaction$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Action;", "setInternalaction$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent$Action;)V", "internalnewsfeedItemIds", "", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;", "getInternalnewsfeedItemIds$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalnewsfeedItemIds$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalavailableReactionsKey", "", "getInternalavailableReactionsKey$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalavailableReactionsKey$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "action", "newsfeedItemIds", "availableReactionsKey", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedEventContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Action internalaction;
        private String internalavailableReactionsKey;
        private List<NewsfeedItemIdentifier> internalnewsfeedItemIds;

        public final Builder action(Action action) {
            this.internalaction = action;
            return this;
        }

        public final Builder availableReactionsKey(String availableReactionsKey) {
            this.internalavailableReactionsKey = availableReactionsKey;
            return this;
        }

        public final NewsfeedEventContent build() {
            return new NewsfeedEventContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalaction$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Action getInternalaction() {
            return this.internalaction;
        }

        /* JADX INFO: renamed from: getInternalavailableReactionsKey$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalavailableReactionsKey() {
            return this.internalavailableReactionsKey;
        }

        public final List<NewsfeedItemIdentifier> getInternalnewsfeedItemIds$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalnewsfeedItemIds;
        }

        public final Builder newsfeedItemIds(List<NewsfeedItemIdentifier> newsfeedItemIds) {
            this.internalnewsfeedItemIds = newsfeedItemIds;
            return this;
        }

        public final void setInternalaction$RabbitInstructionServiceClient_Kotlin_release(Action action) {
            this.internalaction = action;
        }

        public final void setInternalavailableReactionsKey$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalavailableReactionsKey = str;
        }

        public final void setInternalnewsfeedItemIds$RabbitInstructionServiceClient_Kotlin_release(List<NewsfeedItemIdentifier> list) {
            this.internalnewsfeedItemIds = list;
        }
    }

    private NewsfeedEventContent(Builder builder) {
        Action internalaction = builder.getInternalaction();
        Intrinsics.checkNotNull(internalaction);
        this.action = internalaction;
        List<NewsfeedItemIdentifier> internalnewsfeedItemIds$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalnewsfeedItemIds$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalnewsfeedItemIds$RabbitInstructionServiceClient_Kotlin_release);
        this.newsfeedItemIds = internalnewsfeedItemIds$RabbitInstructionServiceClient_Kotlin_release;
        this.availableReactionsKey = builder.getInternalavailableReactionsKey();
    }

    public /* synthetic */ NewsfeedEventContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NewsfeedEventContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NewsfeedEventContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NewsfeedEventContent) other).hashCode()));
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getAvailableReactionsKey() {
        return this.availableReactionsKey;
    }

    public final List<NewsfeedItemIdentifier> getNewsfeedItemIds() {
        return this.newsfeedItemIds;
    }

    public int hashCode() {
        int iHashCode = (this.newsfeedItemIds.toString().hashCode() + (this.action.hashCode() * 31)) * 31;
        String str = this.availableReactionsKey;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
