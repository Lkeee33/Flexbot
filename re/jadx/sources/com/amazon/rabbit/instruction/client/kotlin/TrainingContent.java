package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrainingContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent$Builder;)V", "header", "", "getHeader", "()Ljava/lang/String;", "subHeader", "getSubHeader", "items", "", "getItems", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrainingContent {
    private final String header;
    private final List<String> items;
    private final String subHeader;

    /* JADX INFO: compiled from: TrainingContent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0015\u001a\u00020\u00002\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eJ\u0006\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent$Builder;", "", "<init>", "()V", "internalheader", "", "getInternalheader$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalheader$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalsubHeader", "getInternalsubHeader$RabbitInstructionServiceClient_Kotlin_release", "setInternalsubHeader$RabbitInstructionServiceClient_Kotlin_release", "internalitems", "", "getInternalitems$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalitems$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "header", "subHeader", "items", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalheader;
        private List<String> internalitems;
        private String internalsubHeader;

        public final TrainingContent build() {
            return new TrainingContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalheader$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalheader() {
            return this.internalheader;
        }

        public final List<String> getInternalitems$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalitems;
        }

        /* JADX INFO: renamed from: getInternalsubHeader$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalsubHeader() {
            return this.internalsubHeader;
        }

        public final Builder header(String header) {
            this.internalheader = header;
            return this;
        }

        public final Builder items(List<String> items) {
            this.internalitems = items;
            return this;
        }

        public final void setInternalheader$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalheader = str;
        }

        public final void setInternalitems$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalitems = list;
        }

        public final void setInternalsubHeader$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalsubHeader = str;
        }

        public final Builder subHeader(String subHeader) {
            this.internalsubHeader = subHeader;
            return this;
        }
    }

    private TrainingContent(Builder builder) {
        String internalheader = builder.getInternalheader();
        Intrinsics.checkNotNull(internalheader);
        this.header = internalheader;
        String internalsubHeader = builder.getInternalsubHeader();
        Intrinsics.checkNotNull(internalsubHeader);
        this.subHeader = internalsubHeader;
        List<String> internalitems$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalitems$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalitems$RabbitInstructionServiceClient_Kotlin_release);
        this.items = internalitems$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ TrainingContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, TrainingContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.TrainingContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((TrainingContent) other).hashCode()));
    }

    public final String getHeader() {
        return this.header;
    }

    public final List<String> getItems() {
        return this.items;
    }

    public final String getSubHeader() {
        return this.subHeader;
    }

    public int hashCode() {
        return this.items.hashCode() + c$$ExternalSyntheticOutline0.m(this.header.hashCode() * 31, 31, this.subHeader);
    }
}
