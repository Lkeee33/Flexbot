package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaitScreen.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/WaitScreen;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/WaitScreen$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/WaitScreen$Builder;)V", "title", "", "getTitle", "()Ljava/lang/String;", "headerImage", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getHeaderImage", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "waitMessage", "getWaitMessage", "maxWaitTimeInSeconds", "", "getMaxWaitTimeInSeconds", "()J", "waitSubMessage", "getWaitSubMessage", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WaitScreen {
    private final ImageReference headerImage;
    private final long maxWaitTimeInSeconds;
    private final String title;
    private final String waitMessage;
    private final String waitSubMessage;

    /* JADX INFO: compiled from: WaitScreen.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0015\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020$R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/WaitScreen$Builder;", "", "<init>", "()V", "internaltitle", "", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalheaderImage", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "setInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;)V", "internalwaitMessage", "getInternalwaitMessage$RabbitInstructionServiceClient_Kotlin_release", "setInternalwaitMessage$RabbitInstructionServiceClient_Kotlin_release", "internalwaitSubMessage", "getInternalwaitSubMessage$RabbitInstructionServiceClient_Kotlin_release", "setInternalwaitSubMessage$RabbitInstructionServiceClient_Kotlin_release", "internalmaxWaitTimeInSeconds", "", "getInternalmaxWaitTimeInSeconds$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalmaxWaitTimeInSeconds$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "title", "headerImage", "waitMessage", "waitSubMessage", "maxWaitTimeInSeconds", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/WaitScreen$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/WaitScreen;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private ImageReference internalheaderImage;
        private Long internalmaxWaitTimeInSeconds;
        private String internaltitle;
        private String internalwaitMessage;
        private String internalwaitSubMessage;

        public final WaitScreen build() {
            return new WaitScreen(this, null);
        }

        /* JADX INFO: renamed from: getInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ImageReference getInternalheaderImage() {
            return this.internalheaderImage;
        }

        /* JADX INFO: renamed from: getInternalmaxWaitTimeInSeconds$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalmaxWaitTimeInSeconds() {
            return this.internalmaxWaitTimeInSeconds;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        /* JADX INFO: renamed from: getInternalwaitMessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalwaitMessage() {
            return this.internalwaitMessage;
        }

        /* JADX INFO: renamed from: getInternalwaitSubMessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalwaitSubMessage() {
            return this.internalwaitSubMessage;
        }

        public final Builder headerImage(ImageReference headerImage) {
            this.internalheaderImage = headerImage;
            return this;
        }

        public final Builder maxWaitTimeInSeconds(Long maxWaitTimeInSeconds) {
            this.internalmaxWaitTimeInSeconds = maxWaitTimeInSeconds;
            return this;
        }

        public final void setInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release(ImageReference imageReference) {
            this.internalheaderImage = imageReference;
        }

        public final void setInternalmaxWaitTimeInSeconds$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalmaxWaitTimeInSeconds = l2;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final void setInternalwaitMessage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalwaitMessage = str;
        }

        public final void setInternalwaitSubMessage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalwaitSubMessage = str;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }

        public final Builder waitMessage(String waitMessage) {
            this.internalwaitMessage = waitMessage;
            return this;
        }

        public final Builder waitSubMessage(String waitSubMessage) {
            this.internalwaitSubMessage = waitSubMessage;
            return this;
        }
    }

    private WaitScreen(Builder builder) {
        String internaltitle = builder.getInternaltitle();
        Intrinsics.checkNotNull(internaltitle);
        this.title = internaltitle;
        ImageReference internalheaderImage = builder.getInternalheaderImage();
        Intrinsics.checkNotNull(internalheaderImage);
        this.headerImage = internalheaderImage;
        String internalwaitMessage = builder.getInternalwaitMessage();
        Intrinsics.checkNotNull(internalwaitMessage);
        this.waitMessage = internalwaitMessage;
        Long internalmaxWaitTimeInSeconds = builder.getInternalmaxWaitTimeInSeconds();
        Intrinsics.checkNotNull(internalmaxWaitTimeInSeconds);
        this.maxWaitTimeInSeconds = internalmaxWaitTimeInSeconds.longValue();
        this.waitSubMessage = builder.getInternalwaitSubMessage();
    }

    public /* synthetic */ WaitScreen(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, WaitScreen.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.WaitScreen");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((WaitScreen) other).hashCode()));
    }

    public final ImageReference getHeaderImage() {
        return this.headerImage;
    }

    public final long getMaxWaitTimeInSeconds() {
        return this.maxWaitTimeInSeconds;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWaitMessage() {
        return this.waitMessage;
    }

    public final String getWaitSubMessage() {
        return this.waitSubMessage;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.headerImage.toString().hashCode() + (this.title.hashCode() * 31)) * 31, 31, this.waitMessage);
        String str = this.waitSubMessage;
        return Long.hashCode(this.maxWaitTimeInSeconds) + ((iM + (str != null ? str.hashCode() : 0)) * 31);
    }
}
