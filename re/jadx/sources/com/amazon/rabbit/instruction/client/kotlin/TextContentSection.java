package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextContentSection.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TextContentSection;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/TextContentSection$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/TextContentSection$Builder;)V", "isContextualInformation", "", "()Z", "title", "", "getTitle", "()Ljava/lang/String;", ExtendedNewsfeedRow.BODY, "getBody", "buttonContent", "Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent;", "getButtonContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent;", "equals", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TextContentSection {
    private final String body;
    private final ButtonContent buttonContent;
    private final boolean isContextualInformation;
    private final String title;

    /* JADX INFO: compiled from: TextContentSection.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eJ\u0015\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TextContentSection$Builder;", "", "<init>", "()V", "internaltitle", "", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalbody", "getInternalbody$RabbitInstructionServiceClient_Kotlin_release", "setInternalbody$RabbitInstructionServiceClient_Kotlin_release", "internalbuttonContent", "Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent;", "getInternalbuttonContent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent;", "setInternalbuttonContent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent;)V", "internalisContextualInformation", "", "getInternalisContextualInformation$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalisContextualInformation$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "title", ExtendedNewsfeedRow.BODY, "buttonContent", "isContextualInformation", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/TextContentSection$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/TextContentSection;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalbody;
        private ButtonContent internalbuttonContent;
        private Boolean internalisContextualInformation;
        private String internaltitle;

        public final Builder body(String body) {
            this.internalbody = body;
            return this;
        }

        public final TextContentSection build() {
            return new TextContentSection(this, null);
        }

        public final Builder buttonContent(ButtonContent buttonContent) {
            this.internalbuttonContent = buttonContent;
            return this;
        }

        /* JADX INFO: renamed from: getInternalbody$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalbody() {
            return this.internalbody;
        }

        /* JADX INFO: renamed from: getInternalbuttonContent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ButtonContent getInternalbuttonContent() {
            return this.internalbuttonContent;
        }

        /* JADX INFO: renamed from: getInternalisContextualInformation$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisContextualInformation() {
            return this.internalisContextualInformation;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        public final Builder isContextualInformation(Boolean isContextualInformation) {
            this.internalisContextualInformation = isContextualInformation;
            return this;
        }

        public final void setInternalbody$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalbody = str;
        }

        public final void setInternalbuttonContent$RabbitInstructionServiceClient_Kotlin_release(ButtonContent buttonContent) {
            this.internalbuttonContent = buttonContent;
        }

        public final void setInternalisContextualInformation$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisContextualInformation = bool;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }
    }

    private TextContentSection(Builder builder) {
        Boolean internalisContextualInformation = builder.getInternalisContextualInformation();
        Intrinsics.checkNotNull(internalisContextualInformation);
        this.isContextualInformation = internalisContextualInformation.booleanValue();
        this.title = builder.getInternaltitle();
        this.body = builder.getInternalbody();
        this.buttonContent = builder.getInternalbuttonContent();
    }

    public /* synthetic */ TextContentSection(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, TextContentSection.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.TextContentSection");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((TextContentSection) other).hashCode()));
    }

    public final String getBody() {
        return this.body;
    }

    public final ButtonContent getButtonContent() {
        return this.buttonContent;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.body;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ButtonContent buttonContent = this.buttonContent;
        String string = buttonContent != null ? buttonContent.toString() : null;
        return Boolean.hashCode(this.isContextualInformation) + ((iHashCode2 + (string != null ? string.hashCode() : 0)) * 31);
    }

    /* JADX INFO: renamed from: isContextualInformation, reason: from getter */
    public final boolean getIsContextualInformation() {
        return this.isContextualInformation;
    }
}
