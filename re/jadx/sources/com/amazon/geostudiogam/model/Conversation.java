package com.amazon.geostudiogam.model;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import aws.smithy.kotlin.runtime.time.Instant;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Conversation.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 .2\u00020\u0001:\u0002./B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\bR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00158\u0006¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019R\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010,\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00060"}, d2 = {"Lcom/amazon/geostudiogam/model/Conversation;", "", "Lcom/amazon/geostudiogam/model/Conversation$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/Conversation$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/Conversation;", "", "auditorIds", "Ljava/util/List;", "getAuditorIds", "()Ljava/util/List;", "conversationId", "Ljava/lang/String;", "getConversationId", "feedbackRequestId", "getFeedbackRequestId", "Laws/smithy/kotlin/runtime/time/Instant;", "lastUpdated", "Laws/smithy/kotlin/runtime/time/Instant;", "getLastUpdated", "()Laws/smithy/kotlin/runtime/time/Instant;", "Lcom/amazon/geostudiogam/model/Message;", "messages", "getMessages", "Lcom/amazon/geostudiogam/model/FeedbackStatus;", "status", "Lcom/amazon/geostudiogam/model/FeedbackStatus;", "getStatus", "()Lcom/amazon/geostudiogam/model/FeedbackStatus;", "transporterId", "getTransporterId", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Conversation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<String> auditorIds;
    private final String conversationId;
    private final String feedbackRequestId;
    private final Instant lastUpdated;
    private final List<Message> messages;
    private final FeedbackStatus status;
    private final String transporterId;

    /* JADX INFO: compiled from: Conversation.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010)\u001a\u00020\u0005H\u0001J\r\u0010*\u001a\u00020\u0000H\u0000¢\u0006\u0002\b+R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u0012¨\u0006,"}, d2 = {"Lcom/amazon/geostudiogam/model/Conversation$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/Conversation;", "(Lcom/amazon/geostudiogam/model/Conversation;)V", "auditorIds", "", "", "getAuditorIds", "()Ljava/util/List;", "setAuditorIds", "(Ljava/util/List;)V", "conversationId", "getConversationId", "()Ljava/lang/String;", "setConversationId", "(Ljava/lang/String;)V", "feedbackRequestId", "getFeedbackRequestId", "setFeedbackRequestId", "lastUpdated", "Laws/smithy/kotlin/runtime/time/Instant;", "getLastUpdated", "()Laws/smithy/kotlin/runtime/time/Instant;", "setLastUpdated", "(Laws/smithy/kotlin/runtime/time/Instant;)V", "messages", "Lcom/amazon/geostudiogam/model/Message;", "getMessages", "setMessages", "status", "Lcom/amazon/geostudiogam/model/FeedbackStatus;", "getStatus", "()Lcom/amazon/geostudiogam/model/FeedbackStatus;", "setStatus", "(Lcom/amazon/geostudiogam/model/FeedbackStatus;)V", "transporterId", "getTransporterId", "setTransporterId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<String> auditorIds;
        private String conversationId;
        private String feedbackRequestId;
        private Instant lastUpdated;
        private List<Message> messages;
        private FeedbackStatus status;
        private String transporterId;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Conversation x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.auditorIds = x2.getAuditorIds();
            this.conversationId = x2.getConversationId();
            this.feedbackRequestId = x2.getFeedbackRequestId();
            this.lastUpdated = x2.getLastUpdated();
            this.messages = x2.getMessages();
            this.status = x2.getStatus();
            this.transporterId = x2.getTransporterId();
        }

        public final Conversation build() {
            return new Conversation(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.auditorIds == null) {
                this.auditorIds = CollectionsKt__CollectionsKt.emptyList();
            }
            if (this.conversationId == null) {
                this.conversationId = "";
            }
            if (this.feedbackRequestId == null) {
                this.feedbackRequestId = "";
            }
            if (this.lastUpdated == null) {
                this.lastUpdated = Instant.Companion.fromEpochSeconds$default(Instant.Companion, 0L, 0, 2, null);
            }
            if (this.messages == null) {
                this.messages = CollectionsKt__CollectionsKt.emptyList();
            }
            if (this.status == null) {
                this.status = new FeedbackStatus.SdkUnknown("no value provided");
            }
            if (this.transporterId == null) {
                this.transporterId = "";
            }
            return this;
        }

        public final List<String> getAuditorIds() {
            return this.auditorIds;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getFeedbackRequestId() {
            return this.feedbackRequestId;
        }

        public final Instant getLastUpdated() {
            return this.lastUpdated;
        }

        public final List<Message> getMessages() {
            return this.messages;
        }

        public final FeedbackStatus getStatus() {
            return this.status;
        }

        public final String getTransporterId() {
            return this.transporterId;
        }

        public final void setAuditorIds(List<String> list) {
            this.auditorIds = list;
        }

        public final void setConversationId(String str) {
            this.conversationId = str;
        }

        public final void setFeedbackRequestId(String str) {
            this.feedbackRequestId = str;
        }

        public final void setLastUpdated(Instant instant) {
            this.lastUpdated = instant;
        }

        public final void setMessages(List<Message> list) {
            this.messages = list;
        }

        public final void setStatus(FeedbackStatus feedbackStatus) {
            this.status = feedbackStatus;
        }

        public final void setTransporterId(String str) {
            this.transporterId = str;
        }
    }

    /* JADX INFO: compiled from: Conversation.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/Conversation$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/Conversation$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/Conversation;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/Conversation;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Conversation invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private Conversation(Builder builder) {
        List<String> auditorIds = builder.getAuditorIds();
        if (auditorIds == null) {
            throw new IllegalArgumentException("A non-null value must be provided for auditorIds");
        }
        this.auditorIds = auditorIds;
        String conversationId = builder.getConversationId();
        if (conversationId == null) {
            throw new IllegalArgumentException("A non-null value must be provided for conversationId");
        }
        this.conversationId = conversationId;
        String feedbackRequestId = builder.getFeedbackRequestId();
        if (feedbackRequestId == null) {
            throw new IllegalArgumentException("A non-null value must be provided for feedbackRequestId");
        }
        this.feedbackRequestId = feedbackRequestId;
        Instant lastUpdated = builder.getLastUpdated();
        if (lastUpdated == null) {
            throw new IllegalArgumentException("A non-null value must be provided for lastUpdated");
        }
        this.lastUpdated = lastUpdated;
        List<Message> messages = builder.getMessages();
        if (messages == null) {
            throw new IllegalArgumentException("A non-null value must be provided for messages");
        }
        this.messages = messages;
        FeedbackStatus status = builder.getStatus();
        if (status == null) {
            throw new IllegalArgumentException("A non-null value must be provided for status");
        }
        this.status = status;
        String transporterId = builder.getTransporterId();
        if (transporterId == null) {
            throw new IllegalArgumentException("A non-null value must be provided for transporterId");
        }
        this.transporterId = transporterId;
    }

    public /* synthetic */ Conversation(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ Conversation copy$default(Conversation conversation, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.Conversation.copy.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Builder builder) {
                    invoke2(builder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(conversation);
        block.invoke(builder);
        return builder.build();
    }

    public final Conversation copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || Conversation.class != other.getClass()) {
            return false;
        }
        Conversation conversation = (Conversation) other;
        return Intrinsics.areEqual(this.auditorIds, conversation.auditorIds) && Intrinsics.areEqual(this.conversationId, conversation.conversationId) && Intrinsics.areEqual(this.feedbackRequestId, conversation.feedbackRequestId) && Intrinsics.areEqual(this.lastUpdated, conversation.lastUpdated) && Intrinsics.areEqual(this.messages, conversation.messages) && Intrinsics.areEqual(this.status, conversation.status) && Intrinsics.areEqual(this.transporterId, conversation.transporterId);
    }

    public final List<String> getAuditorIds() {
        return this.auditorIds;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getFeedbackRequestId() {
        return this.feedbackRequestId;
    }

    public final Instant getLastUpdated() {
        return this.lastUpdated;
    }

    public final List<Message> getMessages() {
        return this.messages;
    }

    public final FeedbackStatus getStatus() {
        return this.status;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        return this.transporterId.hashCode() + ((this.status.hashCode() + B$$ExternalSyntheticOutline0.m((this.lastUpdated.value.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.auditorIds.hashCode() * 31, 31, this.conversationId), 31, this.feedbackRequestId)) * 31, 31, this.messages)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Conversation(");
        AttributeData$$ExternalSyntheticOutline0.m("auditorIds=", ",", sb, this.auditorIds);
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "conversationId=", this.conversationId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "feedbackRequestId=", this.feedbackRequestId, ",");
        sb.append("lastUpdated=" + this.lastUpdated + ",");
        AttributeData$$ExternalSyntheticOutline0.m("messages=", ",", sb, this.messages);
        sb.append("status=" + this.status + ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "transporterId=", this.transporterId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
