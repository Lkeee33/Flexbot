package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent$Builder;)V", "type", "", "getType", "()Ljava/lang/String;", "mediaData", "Lcom/amazon/rabbit/instruction/client/kotlin/MediaData;", "getMediaData", "()Lcom/amazon/rabbit/instruction/client/kotlin/MediaData;", "map", "Lcom/amazon/rabbit/instruction/client/kotlin/MapData;", "getMap", "()Lcom/amazon/rabbit/instruction/client/kotlin/MapData;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MediaContent {
    private final MapData map;
    private final MediaData mediaData;
    private final String type;

    /* JADX INFO: compiled from: MediaContent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0019\u001a\u00020\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent$Builder;", "", "<init>", "()V", "internalmediaData", "Lcom/amazon/rabbit/instruction/client/kotlin/MediaData;", "getInternalmediaData$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/MediaData;", "setInternalmediaData$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/MediaData;)V", "internalmap", "Lcom/amazon/rabbit/instruction/client/kotlin/MapData;", "getInternalmap$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/MapData;", "setInternalmap$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/MapData;)V", "internaltype", "", "getInternaltype$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltype$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "mediaData", "map", "type", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private MapData internalmap;
        private MediaData internalmediaData;
        private String internaltype;

        public final MediaContent build() {
            return new MediaContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalmap$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final MapData getInternalmap() {
            return this.internalmap;
        }

        /* JADX INFO: renamed from: getInternalmediaData$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final MediaData getInternalmediaData() {
            return this.internalmediaData;
        }

        /* JADX INFO: renamed from: getInternaltype$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltype() {
            return this.internaltype;
        }

        public final Builder map(MapData map) {
            this.internalmap = map;
            return this;
        }

        public final Builder mediaData(MediaData mediaData) {
            this.internalmediaData = mediaData;
            return this;
        }

        public final void setInternalmap$RabbitInstructionServiceClient_Kotlin_release(MapData mapData) {
            this.internalmap = mapData;
        }

        public final void setInternalmediaData$RabbitInstructionServiceClient_Kotlin_release(MediaData mediaData) {
            this.internalmediaData = mediaData;
        }

        public final void setInternaltype$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltype = str;
        }

        public final Builder type(String type) {
            this.internaltype = type;
            return this;
        }
    }

    private MediaContent(Builder builder) {
        String internaltype = builder.getInternaltype();
        Intrinsics.checkNotNull(internaltype);
        this.type = internaltype;
        this.mediaData = builder.getInternalmediaData();
        this.map = builder.getInternalmap();
    }

    public /* synthetic */ MediaContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, MediaContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.MediaContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((MediaContent) other).hashCode()));
    }

    public final MapData getMap() {
        return this.map;
    }

    public final MediaData getMediaData() {
        return this.mediaData;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        MediaData mediaData = this.mediaData;
        String string = mediaData != null ? mediaData.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        MapData mapData = this.map;
        String string2 = mapData != null ? mapData.toString() : null;
        return this.type.hashCode() + ((iHashCode + (string2 != null ? string2.hashCode() : 0)) * 31);
    }
}
