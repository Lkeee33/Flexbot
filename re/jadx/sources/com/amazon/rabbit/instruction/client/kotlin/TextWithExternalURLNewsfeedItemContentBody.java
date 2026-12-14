package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextWithExternalURLNewsfeedItemContentBody.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody$Builder;)V", "text", "", "getText", "()Ljava/lang/String;", ExtendedNewsfeedRow.EXTERNAL_URL, "getExternalURL", ExtendedNewsfeedRow.EXTERNAL_URL_DISPLAY_NAME, "getExternalURLDisplayName", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TextWithExternalURLNewsfeedItemContentBody {
    private final String externalURL;
    private final String externalURLDisplayName;
    private final String text;

    /* JADX INFO: compiled from: TextWithExternalURLNewsfeedItemContentBody.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody$Builder;", "", "<init>", "()V", "internaltext", "", "getInternaltext$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltext$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalexternalURL", "getInternalexternalURL$RabbitInstructionServiceClient_Kotlin_release", "setInternalexternalURL$RabbitInstructionServiceClient_Kotlin_release", "internalexternalURLDisplayName", "getInternalexternalURLDisplayName$RabbitInstructionServiceClient_Kotlin_release", "setInternalexternalURLDisplayName$RabbitInstructionServiceClient_Kotlin_release", "text", ExtendedNewsfeedRow.EXTERNAL_URL, ExtendedNewsfeedRow.EXTERNAL_URL_DISPLAY_NAME, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalexternalURL;
        private String internalexternalURLDisplayName;
        private String internaltext;

        public final TextWithExternalURLNewsfeedItemContentBody build() {
            return new TextWithExternalURLNewsfeedItemContentBody(this, null);
        }

        public final Builder externalURL(String externalURL) {
            this.internalexternalURL = externalURL;
            return this;
        }

        public final Builder externalURLDisplayName(String externalURLDisplayName) {
            this.internalexternalURLDisplayName = externalURLDisplayName;
            return this;
        }

        /* JADX INFO: renamed from: getInternalexternalURL$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexternalURL() {
            return this.internalexternalURL;
        }

        /* JADX INFO: renamed from: getInternalexternalURLDisplayName$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexternalURLDisplayName() {
            return this.internalexternalURLDisplayName;
        }

        /* JADX INFO: renamed from: getInternaltext$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltext() {
            return this.internaltext;
        }

        public final void setInternalexternalURL$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexternalURL = str;
        }

        public final void setInternalexternalURLDisplayName$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexternalURLDisplayName = str;
        }

        public final void setInternaltext$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltext = str;
        }

        public final Builder text(String text) {
            this.internaltext = text;
            return this;
        }
    }

    private TextWithExternalURLNewsfeedItemContentBody(Builder builder) {
        String internaltext = builder.getInternaltext();
        Intrinsics.checkNotNull(internaltext);
        this.text = internaltext;
        String internalexternalURL = builder.getInternalexternalURL();
        Intrinsics.checkNotNull(internalexternalURL);
        this.externalURL = internalexternalURL;
        String internalexternalURLDisplayName = builder.getInternalexternalURLDisplayName();
        Intrinsics.checkNotNull(internalexternalURLDisplayName);
        this.externalURLDisplayName = internalexternalURLDisplayName;
    }

    public /* synthetic */ TextWithExternalURLNewsfeedItemContentBody(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, TextWithExternalURLNewsfeedItemContentBody.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.TextWithExternalURLNewsfeedItemContentBody");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((TextWithExternalURLNewsfeedItemContentBody) other).hashCode()));
    }

    public final String getExternalURL() {
        return this.externalURL;
    }

    public final String getExternalURLDisplayName() {
        return this.externalURLDisplayName;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.externalURLDisplayName.hashCode() + c$$ExternalSyntheticOutline0.m(this.text.hashCode() * 31, 31, this.externalURL);
    }
}
