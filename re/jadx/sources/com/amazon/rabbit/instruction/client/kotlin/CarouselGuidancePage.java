package com.amazon.rabbit.instruction.client.kotlin;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselGuidancePage.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001#B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\"H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage$Builder;)V", "primaryButtonText", "", "getPrimaryButtonText", "()Ljava/lang/String;", "hasExitButton", "", "getHasExitButton", "()Z", "textContentSections", "", "Lcom/amazon/rabbit/instruction/client/kotlin/TextContentSection;", "getTextContentSections", "()Ljava/util/List;", "mediaContent", "Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent;", "getMediaContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent;", "header", "getHeader", "acknowledgeDescription", "getAcknowledgeDescription", "bulletListContent", "Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent;", "getBulletListContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent;", "equals", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CarouselGuidancePage {
    private final String acknowledgeDescription;
    private final BulletListContent bulletListContent;
    private final boolean hasExitButton;
    private final String header;
    private final MediaContent mediaContent;
    private final String primaryButtonText;
    private final List<TextContentSection> textContentSections;

    /* JADX INFO: compiled from: CarouselGuidancePage.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u0005J\u0010\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0015\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010-J\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0005J\u0016\u0010/\u001a\u00020\u00002\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u001fJ\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010%J\u0006\u00102\u001a\u000203R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00064"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage$Builder;", "", "<init>", "()V", "internalheader", "", "getInternalheader$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalheader$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalprimaryButtonText", "getInternalprimaryButtonText$RabbitInstructionServiceClient_Kotlin_release", "setInternalprimaryButtonText$RabbitInstructionServiceClient_Kotlin_release", "internalhasExitButton", "", "getInternalhasExitButton$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalhasExitButton$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalacknowledgeDescription", "getInternalacknowledgeDescription$RabbitInstructionServiceClient_Kotlin_release", "setInternalacknowledgeDescription$RabbitInstructionServiceClient_Kotlin_release", "internaltextContentSections", "", "Lcom/amazon/rabbit/instruction/client/kotlin/TextContentSection;", "getInternaltextContentSections$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternaltextContentSections$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalmediaContent", "Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent;", "getInternalmediaContent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent;", "setInternalmediaContent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/MediaContent;)V", "internalbulletListContent", "Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent;", "getInternalbulletListContent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent;", "setInternalbulletListContent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent;)V", "header", "primaryButtonText", "hasExitButton", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage$Builder;", "acknowledgeDescription", "textContentSections", "mediaContent", "bulletListContent", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalacknowledgeDescription;
        private BulletListContent internalbulletListContent;
        private Boolean internalhasExitButton;
        private String internalheader;
        private MediaContent internalmediaContent;
        private String internalprimaryButtonText;
        private List<TextContentSection> internaltextContentSections;

        public final Builder acknowledgeDescription(String acknowledgeDescription) {
            this.internalacknowledgeDescription = acknowledgeDescription;
            return this;
        }

        public final CarouselGuidancePage build() {
            return new CarouselGuidancePage(this, null);
        }

        public final Builder bulletListContent(BulletListContent bulletListContent) {
            this.internalbulletListContent = bulletListContent;
            return this;
        }

        /* JADX INFO: renamed from: getInternalacknowledgeDescription$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalacknowledgeDescription() {
            return this.internalacknowledgeDescription;
        }

        /* JADX INFO: renamed from: getInternalbulletListContent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final BulletListContent getInternalbulletListContent() {
            return this.internalbulletListContent;
        }

        /* JADX INFO: renamed from: getInternalhasExitButton$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalhasExitButton() {
            return this.internalhasExitButton;
        }

        /* JADX INFO: renamed from: getInternalheader$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalheader() {
            return this.internalheader;
        }

        /* JADX INFO: renamed from: getInternalmediaContent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final MediaContent getInternalmediaContent() {
            return this.internalmediaContent;
        }

        /* JADX INFO: renamed from: getInternalprimaryButtonText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalprimaryButtonText() {
            return this.internalprimaryButtonText;
        }

        public final List<TextContentSection> getInternaltextContentSections$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaltextContentSections;
        }

        public final Builder hasExitButton(Boolean hasExitButton) {
            this.internalhasExitButton = hasExitButton;
            return this;
        }

        public final Builder header(String header) {
            this.internalheader = header;
            return this;
        }

        public final Builder mediaContent(MediaContent mediaContent) {
            this.internalmediaContent = mediaContent;
            return this;
        }

        public final Builder primaryButtonText(String primaryButtonText) {
            this.internalprimaryButtonText = primaryButtonText;
            return this;
        }

        public final void setInternalacknowledgeDescription$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalacknowledgeDescription = str;
        }

        public final void setInternalbulletListContent$RabbitInstructionServiceClient_Kotlin_release(BulletListContent bulletListContent) {
            this.internalbulletListContent = bulletListContent;
        }

        public final void setInternalhasExitButton$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalhasExitButton = bool;
        }

        public final void setInternalheader$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalheader = str;
        }

        public final void setInternalmediaContent$RabbitInstructionServiceClient_Kotlin_release(MediaContent mediaContent) {
            this.internalmediaContent = mediaContent;
        }

        public final void setInternalprimaryButtonText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalprimaryButtonText = str;
        }

        public final void setInternaltextContentSections$RabbitInstructionServiceClient_Kotlin_release(List<TextContentSection> list) {
            this.internaltextContentSections = list;
        }

        public final Builder textContentSections(List<TextContentSection> textContentSections) {
            this.internaltextContentSections = textContentSections;
            return this;
        }
    }

    private CarouselGuidancePage(Builder builder) {
        String internalprimaryButtonText = builder.getInternalprimaryButtonText();
        Intrinsics.checkNotNull(internalprimaryButtonText);
        this.primaryButtonText = internalprimaryButtonText;
        Boolean internalhasExitButton = builder.getInternalhasExitButton();
        Intrinsics.checkNotNull(internalhasExitButton);
        this.hasExitButton = internalhasExitButton.booleanValue();
        List<TextContentSection> internaltextContentSections$RabbitInstructionServiceClient_Kotlin_release = builder.getInternaltextContentSections$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internaltextContentSections$RabbitInstructionServiceClient_Kotlin_release);
        this.textContentSections = internaltextContentSections$RabbitInstructionServiceClient_Kotlin_release;
        MediaContent internalmediaContent = builder.getInternalmediaContent();
        Intrinsics.checkNotNull(internalmediaContent);
        this.mediaContent = internalmediaContent;
        this.header = builder.getInternalheader();
        this.acknowledgeDescription = builder.getInternalacknowledgeDescription();
        this.bulletListContent = builder.getInternalbulletListContent();
    }

    public /* synthetic */ CarouselGuidancePage(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CarouselGuidancePage.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CarouselGuidancePage");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CarouselGuidancePage) other).hashCode()));
    }

    public final String getAcknowledgeDescription() {
        return this.acknowledgeDescription;
    }

    public final BulletListContent getBulletListContent() {
        return this.bulletListContent;
    }

    public final boolean getHasExitButton() {
        return this.hasExitButton;
    }

    public final String getHeader() {
        return this.header;
    }

    public final MediaContent getMediaContent() {
        return this.mediaContent;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final List<TextContentSection> getTextContentSections() {
        return this.textContentSections;
    }

    public int hashCode() {
        String str = this.header;
        int iM = J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((str != null ? str.hashCode() : 0) * 31, 31, this.primaryButtonText), 31, this.hasExitButton);
        String str2 = this.acknowledgeDescription;
        int iHashCode = (this.mediaContent.toString().hashCode() + ((this.textContentSections.toString().hashCode() + ((iM + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31;
        BulletListContent bulletListContent = this.bulletListContent;
        String string = bulletListContent != null ? bulletListContent.toString() : null;
        return iHashCode + (string != null ? string.hashCode() : 0);
    }
}
