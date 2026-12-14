package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedItem.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001d\u001a\u00020\u000bH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItem;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItem$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItem$Builder;)V", "id", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;", "getId", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;", ExtendedNewsfeedRow.PRIORITY, "", "getPriority", "()I", "arrivalDateTime", "", "getArrivalDateTime", "()Ljava/lang/String;", "content", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent;", "getContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent;", "resourceIdentifier", "getResourceIdentifier", "processedDateTime", "getProcessedDateTime", "equals", "", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedItem {
    private final String arrivalDateTime;
    private final NewsfeedItemContent content;
    private final NewsfeedItemIdentifier id;
    private final int priority;
    private final String processedDateTime;
    private final String resourceIdentifier;

    /* JADX INFO: compiled from: NewsfeedItem.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0005J\u0015\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0012J\u0010\u0010'\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0012J\u0010\u0010(\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0012J\u0006\u0010*\u001a\u00020+R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItem$Builder;", "", "<init>", "()V", "internalid", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;", "getInternalid$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;", "setInternalid$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemIdentifier;)V", "internalpriority", "", "getInternalpriority$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalpriority$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internalarrivalDateTime", "", "getInternalarrivalDateTime$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalarrivalDateTime$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalprocessedDateTime", "getInternalprocessedDateTime$RabbitInstructionServiceClient_Kotlin_release", "setInternalprocessedDateTime$RabbitInstructionServiceClient_Kotlin_release", "internalcontent", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent;", "getInternalcontent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent;", "setInternalcontent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContent;)V", "internalresourceIdentifier", "getInternalresourceIdentifier$RabbitInstructionServiceClient_Kotlin_release", "setInternalresourceIdentifier$RabbitInstructionServiceClient_Kotlin_release", "id", ExtendedNewsfeedRow.PRIORITY, "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItem$Builder;", "arrivalDateTime", "processedDateTime", "content", "resourceIdentifier", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItem;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalarrivalDateTime;
        private NewsfeedItemContent internalcontent;
        private NewsfeedItemIdentifier internalid;
        private Integer internalpriority;
        private String internalprocessedDateTime;
        private String internalresourceIdentifier;

        public final Builder arrivalDateTime(String arrivalDateTime) {
            this.internalarrivalDateTime = arrivalDateTime;
            return this;
        }

        public final NewsfeedItem build() {
            return new NewsfeedItem(this, null);
        }

        public final Builder content(NewsfeedItemContent content) {
            this.internalcontent = content;
            return this;
        }

        /* JADX INFO: renamed from: getInternalarrivalDateTime$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalarrivalDateTime() {
            return this.internalarrivalDateTime;
        }

        /* JADX INFO: renamed from: getInternalcontent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final NewsfeedItemContent getInternalcontent() {
            return this.internalcontent;
        }

        /* JADX INFO: renamed from: getInternalid$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final NewsfeedItemIdentifier getInternalid() {
            return this.internalid;
        }

        /* JADX INFO: renamed from: getInternalpriority$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalpriority() {
            return this.internalpriority;
        }

        /* JADX INFO: renamed from: getInternalprocessedDateTime$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalprocessedDateTime() {
            return this.internalprocessedDateTime;
        }

        /* JADX INFO: renamed from: getInternalresourceIdentifier$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalresourceIdentifier() {
            return this.internalresourceIdentifier;
        }

        public final Builder id(NewsfeedItemIdentifier id) {
            this.internalid = id;
            return this;
        }

        public final Builder priority(Integer priority) {
            this.internalpriority = priority;
            return this;
        }

        public final Builder processedDateTime(String processedDateTime) {
            this.internalprocessedDateTime = processedDateTime;
            return this;
        }

        public final Builder resourceIdentifier(String resourceIdentifier) {
            this.internalresourceIdentifier = resourceIdentifier;
            return this;
        }

        public final void setInternalarrivalDateTime$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalarrivalDateTime = str;
        }

        public final void setInternalcontent$RabbitInstructionServiceClient_Kotlin_release(NewsfeedItemContent newsfeedItemContent) {
            this.internalcontent = newsfeedItemContent;
        }

        public final void setInternalid$RabbitInstructionServiceClient_Kotlin_release(NewsfeedItemIdentifier newsfeedItemIdentifier) {
            this.internalid = newsfeedItemIdentifier;
        }

        public final void setInternalpriority$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalpriority = num;
        }

        public final void setInternalprocessedDateTime$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalprocessedDateTime = str;
        }

        public final void setInternalresourceIdentifier$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalresourceIdentifier = str;
        }
    }

    private NewsfeedItem(Builder builder) {
        NewsfeedItemIdentifier internalid = builder.getInternalid();
        Intrinsics.checkNotNull(internalid);
        this.id = internalid;
        Integer internalpriority = builder.getInternalpriority();
        Intrinsics.checkNotNull(internalpriority);
        this.priority = internalpriority.intValue();
        String internalarrivalDateTime = builder.getInternalarrivalDateTime();
        Intrinsics.checkNotNull(internalarrivalDateTime);
        this.arrivalDateTime = internalarrivalDateTime;
        NewsfeedItemContent internalcontent = builder.getInternalcontent();
        Intrinsics.checkNotNull(internalcontent);
        this.content = internalcontent;
        String internalresourceIdentifier = builder.getInternalresourceIdentifier();
        Intrinsics.checkNotNull(internalresourceIdentifier);
        this.resourceIdentifier = internalresourceIdentifier;
        this.processedDateTime = builder.getInternalprocessedDateTime();
    }

    public /* synthetic */ NewsfeedItem(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NewsfeedItem.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NewsfeedItem");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NewsfeedItem) other).hashCode()));
    }

    public final String getArrivalDateTime() {
        return this.arrivalDateTime;
    }

    public final NewsfeedItemContent getContent() {
        return this.content;
    }

    public final NewsfeedItemIdentifier getId() {
        return this.id;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getProcessedDateTime() {
        return this.processedDateTime;
    }

    public final String getResourceIdentifier() {
        return this.resourceIdentifier;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.priority, this.id.toString().hashCode() * 31, 31), 31, this.arrivalDateTime);
        String str = this.processedDateTime;
        return this.resourceIdentifier.hashCode() + ((this.content.toString().hashCode() + ((iM + (str != null ? str.hashCode() : 0)) * 31)) * 31);
    }
}
