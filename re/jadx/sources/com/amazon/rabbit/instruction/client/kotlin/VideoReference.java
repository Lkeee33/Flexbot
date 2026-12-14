package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoReference.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference$Builder;)V", "type", "", "getType", "()Ljava/lang/String;", "resourceId", "getResourceId", "thumbnail", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getThumbnail", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "loadingMessage", "getLoadingMessage", "alternativeVideoResourceId", "getAlternativeVideoResourceId", "errorMessage", "getErrorMessage", "errorIconResourceId", "getErrorIconResourceId", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VideoReference {
    private final String alternativeVideoResourceId;
    private final String errorIconResourceId;
    private final String errorMessage;
    private final String loadingMessage;
    private final String resourceId;
    private final ImageReference thumbnail;
    private final String type;

    /* JADX INFO: compiled from: VideoReference.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0010\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\"\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0005J\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0005J\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0005J\u0010\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0005J\u0006\u0010&\u001a\u00020'R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006("}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference$Builder;", "", "<init>", "()V", "internaltype", "", "getInternaltype$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltype$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalresourceId", "getInternalresourceId$RabbitInstructionServiceClient_Kotlin_release", "setInternalresourceId$RabbitInstructionServiceClient_Kotlin_release", "internalthumbnail", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getInternalthumbnail$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "setInternalthumbnail$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;)V", "internalloadingMessage", "getInternalloadingMessage$RabbitInstructionServiceClient_Kotlin_release", "setInternalloadingMessage$RabbitInstructionServiceClient_Kotlin_release", "internalalternativeVideoResourceId", "getInternalalternativeVideoResourceId$RabbitInstructionServiceClient_Kotlin_release", "setInternalalternativeVideoResourceId$RabbitInstructionServiceClient_Kotlin_release", "internalerrorMessage", "getInternalerrorMessage$RabbitInstructionServiceClient_Kotlin_release", "setInternalerrorMessage$RabbitInstructionServiceClient_Kotlin_release", "internalerrorIconResourceId", "getInternalerrorIconResourceId$RabbitInstructionServiceClient_Kotlin_release", "setInternalerrorIconResourceId$RabbitInstructionServiceClient_Kotlin_release", "type", "resourceId", "thumbnail", "loadingMessage", "alternativeVideoResourceId", "errorMessage", "errorIconResourceId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalalternativeVideoResourceId;
        private String internalerrorIconResourceId;
        private String internalerrorMessage;
        private String internalloadingMessage;
        private String internalresourceId;
        private ImageReference internalthumbnail;
        private String internaltype;

        public final Builder alternativeVideoResourceId(String alternativeVideoResourceId) {
            this.internalalternativeVideoResourceId = alternativeVideoResourceId;
            return this;
        }

        public final VideoReference build() {
            return new VideoReference(this, null);
        }

        public final Builder errorIconResourceId(String errorIconResourceId) {
            this.internalerrorIconResourceId = errorIconResourceId;
            return this;
        }

        public final Builder errorMessage(String errorMessage) {
            this.internalerrorMessage = errorMessage;
            return this;
        }

        /* JADX INFO: renamed from: getInternalalternativeVideoResourceId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalalternativeVideoResourceId() {
            return this.internalalternativeVideoResourceId;
        }

        /* JADX INFO: renamed from: getInternalerrorIconResourceId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalerrorIconResourceId() {
            return this.internalerrorIconResourceId;
        }

        /* JADX INFO: renamed from: getInternalerrorMessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalerrorMessage() {
            return this.internalerrorMessage;
        }

        /* JADX INFO: renamed from: getInternalloadingMessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalloadingMessage() {
            return this.internalloadingMessage;
        }

        /* JADX INFO: renamed from: getInternalresourceId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalresourceId() {
            return this.internalresourceId;
        }

        /* JADX INFO: renamed from: getInternalthumbnail$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ImageReference getInternalthumbnail() {
            return this.internalthumbnail;
        }

        /* JADX INFO: renamed from: getInternaltype$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltype() {
            return this.internaltype;
        }

        public final Builder loadingMessage(String loadingMessage) {
            this.internalloadingMessage = loadingMessage;
            return this;
        }

        public final Builder resourceId(String resourceId) {
            this.internalresourceId = resourceId;
            return this;
        }

        public final void setInternalalternativeVideoResourceId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalalternativeVideoResourceId = str;
        }

        public final void setInternalerrorIconResourceId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalerrorIconResourceId = str;
        }

        public final void setInternalerrorMessage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalerrorMessage = str;
        }

        public final void setInternalloadingMessage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalloadingMessage = str;
        }

        public final void setInternalresourceId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalresourceId = str;
        }

        public final void setInternalthumbnail$RabbitInstructionServiceClient_Kotlin_release(ImageReference imageReference) {
            this.internalthumbnail = imageReference;
        }

        public final void setInternaltype$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltype = str;
        }

        public final Builder thumbnail(ImageReference thumbnail) {
            this.internalthumbnail = thumbnail;
            return this;
        }

        public final Builder type(String type) {
            this.internaltype = type;
            return this;
        }
    }

    private VideoReference(Builder builder) {
        String internaltype = builder.getInternaltype();
        Intrinsics.checkNotNull(internaltype);
        this.type = internaltype;
        String internalresourceId = builder.getInternalresourceId();
        Intrinsics.checkNotNull(internalresourceId);
        this.resourceId = internalresourceId;
        this.thumbnail = builder.getInternalthumbnail();
        this.loadingMessage = builder.getInternalloadingMessage();
        this.alternativeVideoResourceId = builder.getInternalalternativeVideoResourceId();
        this.errorMessage = builder.getInternalerrorMessage();
        this.errorIconResourceId = builder.getInternalerrorIconResourceId();
    }

    public /* synthetic */ VideoReference(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, VideoReference.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.VideoReference");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((VideoReference) other).hashCode()));
    }

    public final String getAlternativeVideoResourceId() {
        return this.alternativeVideoResourceId;
    }

    public final String getErrorIconResourceId() {
        return this.errorIconResourceId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getLoadingMessage() {
        return this.loadingMessage;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final ImageReference getThumbnail() {
        return this.thumbnail;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.resourceId);
        ImageReference imageReference = this.thumbnail;
        String string = imageReference != null ? imageReference.toString() : null;
        int iHashCode = (iM + (string != null ? string.hashCode() : 0)) * 31;
        String str = this.loadingMessage;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.alternativeVideoResourceId;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.errorMessage;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.errorIconResourceId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
