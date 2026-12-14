package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteNewsfeedItemIcon.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon$Builder;)V", ExtendedNewsfeedRow.IMAGE_URL, "", "getImageURL", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RemoteNewsfeedItemIcon {
    private final String imageURL;

    /* JADX INFO: compiled from: RemoteNewsfeedItemIcon.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon$Builder;", "", "<init>", "()V", "internalimageURL", "", "getInternalimageURL$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalimageURL$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", ExtendedNewsfeedRow.IMAGE_URL, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RemoteNewsfeedItemIcon;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalimageURL;

        public final RemoteNewsfeedItemIcon build() {
            return new RemoteNewsfeedItemIcon(this, null);
        }

        /* JADX INFO: renamed from: getInternalimageURL$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalimageURL() {
            return this.internalimageURL;
        }

        public final Builder imageURL(String imageURL) {
            this.internalimageURL = imageURL;
            return this;
        }

        public final void setInternalimageURL$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalimageURL = str;
        }
    }

    private RemoteNewsfeedItemIcon(Builder builder) {
        String internalimageURL = builder.getInternalimageURL();
        Intrinsics.checkNotNull(internalimageURL);
        this.imageURL = internalimageURL;
    }

    public /* synthetic */ RemoteNewsfeedItemIcon(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RemoteNewsfeedItemIcon.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RemoteNewsfeedItemIcon");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RemoteNewsfeedItemIcon) other).hashCode()));
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public int hashCode() {
        return this.imageURL.hashCode();
    }
}
