package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedItemContentBody.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody$Builder;)V", ExtendedNewsfeedRow.TEXT_ONLY_CONTENT, "Lcom/amazon/rabbit/instruction/client/kotlin/TextOnlyNewsfeedItemContentBody;", "getTextOnlyContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/TextOnlyNewsfeedItemContentBody;", ExtendedNewsfeedRow.TEXT_WITH_EXTERNAL_URL_CONTENT, "Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody;", "getTextWithExternalURLContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedItemContentBody {
    private final TextOnlyNewsfeedItemContentBody textOnlyContent;
    private final TextWithExternalURLNewsfeedItemContentBody textWithExternalURLContent;

    /* JADX INFO: compiled from: NewsfeedItemContentBody.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody$Builder;", "", "<init>", "()V", "internaltextOnlyContent", "Lcom/amazon/rabbit/instruction/client/kotlin/TextOnlyNewsfeedItemContentBody;", "getInternaltextOnlyContent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TextOnlyNewsfeedItemContentBody;", "setInternaltextOnlyContent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TextOnlyNewsfeedItemContentBody;)V", "internaltextWithExternalURLContent", "Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody;", "getInternaltextWithExternalURLContent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody;", "setInternaltextWithExternalURLContent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TextWithExternalURLNewsfeedItemContentBody;)V", ExtendedNewsfeedRow.TEXT_ONLY_CONTENT, ExtendedNewsfeedRow.TEXT_WITH_EXTERNAL_URL_CONTENT, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NewsfeedItemContentBody;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private TextOnlyNewsfeedItemContentBody internaltextOnlyContent;
        private TextWithExternalURLNewsfeedItemContentBody internaltextWithExternalURLContent;

        public final NewsfeedItemContentBody build() {
            return new NewsfeedItemContentBody(this, null);
        }

        /* JADX INFO: renamed from: getInternaltextOnlyContent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final TextOnlyNewsfeedItemContentBody getInternaltextOnlyContent() {
            return this.internaltextOnlyContent;
        }

        /* JADX INFO: renamed from: getInternaltextWithExternalURLContent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final TextWithExternalURLNewsfeedItemContentBody getInternaltextWithExternalURLContent() {
            return this.internaltextWithExternalURLContent;
        }

        public final void setInternaltextOnlyContent$RabbitInstructionServiceClient_Kotlin_release(TextOnlyNewsfeedItemContentBody textOnlyNewsfeedItemContentBody) {
            this.internaltextOnlyContent = textOnlyNewsfeedItemContentBody;
        }

        public final void setInternaltextWithExternalURLContent$RabbitInstructionServiceClient_Kotlin_release(TextWithExternalURLNewsfeedItemContentBody textWithExternalURLNewsfeedItemContentBody) {
            this.internaltextWithExternalURLContent = textWithExternalURLNewsfeedItemContentBody;
        }

        public final Builder textOnlyContent(TextOnlyNewsfeedItemContentBody textOnlyContent) {
            this.internaltextOnlyContent = textOnlyContent;
            return this;
        }

        public final Builder textWithExternalURLContent(TextWithExternalURLNewsfeedItemContentBody textWithExternalURLContent) {
            this.internaltextWithExternalURLContent = textWithExternalURLContent;
            return this;
        }
    }

    private NewsfeedItemContentBody(Builder builder) {
        this.textOnlyContent = builder.getInternaltextOnlyContent();
        this.textWithExternalURLContent = builder.getInternaltextWithExternalURLContent();
    }

    public /* synthetic */ NewsfeedItemContentBody(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NewsfeedItemContentBody.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NewsfeedItemContentBody");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NewsfeedItemContentBody) other).hashCode()));
    }

    public final TextOnlyNewsfeedItemContentBody getTextOnlyContent() {
        return this.textOnlyContent;
    }

    public final TextWithExternalURLNewsfeedItemContentBody getTextWithExternalURLContent() {
        return this.textWithExternalURLContent;
    }

    public int hashCode() {
        TextOnlyNewsfeedItemContentBody textOnlyNewsfeedItemContentBody = this.textOnlyContent;
        String string = textOnlyNewsfeedItemContentBody != null ? textOnlyNewsfeedItemContentBody.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        TextWithExternalURLNewsfeedItemContentBody textWithExternalURLNewsfeedItemContentBody = this.textWithExternalURLContent;
        String string2 = textWithExternalURLNewsfeedItemContentBody != null ? textWithExternalURLNewsfeedItemContentBody.toString() : null;
        return iHashCode + (string2 != null ? string2.hashCode() : 0);
    }
}
