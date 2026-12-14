package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedContent$Builder;)V", "newsfeed", "", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItem;", "getNewsfeed", "()Ljava/util/List;", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedContent extends Content {
    private final List<NewsfeedItem> newsfeed;

    /* JADX INFO: compiled from: NewsfeedContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\u00002\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0006\u0010\f\u001a\u00020\rR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedContent$Builder;", "", "<init>", "()V", "internalnewsfeed", "", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItem;", "getInternalnewsfeed$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalnewsfeed$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "newsfeed", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<NewsfeedItem> internalnewsfeed;

        public final NewsfeedContent build() {
            return new NewsfeedContent(this, null);
        }

        public final List<NewsfeedItem> getInternalnewsfeed$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalnewsfeed;
        }

        public final Builder newsfeed(List<NewsfeedItem> newsfeed) {
            this.internalnewsfeed = newsfeed;
            return this;
        }

        public final void setInternalnewsfeed$RabbitInstructionServiceClient_Kotlin_release(List<NewsfeedItem> list) {
            this.internalnewsfeed = list;
        }
    }

    private NewsfeedContent(Builder builder) {
        List<NewsfeedItem> internalnewsfeed$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalnewsfeed$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalnewsfeed$RabbitInstructionServiceClient_Kotlin_release);
        this.newsfeed = internalnewsfeed$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ NewsfeedContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NewsfeedContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NewsfeedContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NewsfeedContent) other).hashCode()));
    }

    public final List<NewsfeedItem> getNewsfeed() {
        return this.newsfeed;
    }

    public int hashCode() {
        return this.newsfeed.toString().hashCode();
    }
}
