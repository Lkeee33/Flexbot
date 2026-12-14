package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/MediaData;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/MediaData$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/MediaData$Builder;)V", "image", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getImage", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "video", "Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference;", "getVideo", "()Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MediaData {
    private final ImageReference image;
    private final VideoReference video;

    /* JADX INFO: compiled from: MediaData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/MediaData$Builder;", "", "<init>", "()V", "internalimage", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getInternalimage$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "setInternalimage$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;)V", "internalvideo", "Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference;", "getInternalvideo$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference;", "setInternalvideo$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference;)V", "image", "video", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/MediaData;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private ImageReference internalimage;
        private VideoReference internalvideo;

        public final MediaData build() {
            return new MediaData(this, null);
        }

        /* JADX INFO: renamed from: getInternalimage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ImageReference getInternalimage() {
            return this.internalimage;
        }

        /* JADX INFO: renamed from: getInternalvideo$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final VideoReference getInternalvideo() {
            return this.internalvideo;
        }

        public final Builder image(ImageReference image) {
            this.internalimage = image;
            return this;
        }

        public final void setInternalimage$RabbitInstructionServiceClient_Kotlin_release(ImageReference imageReference) {
            this.internalimage = imageReference;
        }

        public final void setInternalvideo$RabbitInstructionServiceClient_Kotlin_release(VideoReference videoReference) {
            this.internalvideo = videoReference;
        }

        public final Builder video(VideoReference video) {
            this.internalvideo = video;
            return this;
        }
    }

    private MediaData(Builder builder) {
        this.image = builder.getInternalimage();
        this.video = builder.getInternalvideo();
    }

    public /* synthetic */ MediaData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, MediaData.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.MediaData");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((MediaData) other).hashCode()));
    }

    public final ImageReference getImage() {
        return this.image;
    }

    public final VideoReference getVideo() {
        return this.video;
    }

    public int hashCode() {
        ImageReference imageReference = this.image;
        String string = imageReference != null ? imageReference.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        VideoReference videoReference = this.video;
        String string2 = videoReference != null ? videoReference.toString() : null;
        return iHashCode + (string2 != null ? string2.hashCode() : 0);
    }
}
