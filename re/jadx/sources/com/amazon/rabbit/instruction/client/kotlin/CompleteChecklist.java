package com.amazon.rabbit.instruction.client.kotlin;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompleteChecklist.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0082\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CompleteChecklist;", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CompleteChecklist$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CompleteChecklist$Builder;)V", "checklistTitle", "", "getChecklistTitle", "()Ljava/lang/String;", "checklistItems", "", "getChecklistItems", "()Ljava/util/List;", "checklistIcon", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getChecklistIcon", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "checklistSubtitle", "getChecklistSubtitle", "completeActionText", "getCompleteActionText", "acknowledgementText", "getAcknowledgementText", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CompleteChecklist extends InstructionTypeData {
    private final String acknowledgementText;
    private final ImageReference checklistIcon;
    private final List<String> checklistItems;
    private final String checklistSubtitle;
    private final String checklistTitle;
    private final String completeActionText;

    /* JADX INFO: compiled from: CompleteChecklist.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u000bJ\u0010\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\"\u001a\u00020\u00002\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014J\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010%\u001a\u00020&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000f¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CompleteChecklist$Builder;", "", "<init>", "()V", "internalchecklistIcon", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getInternalchecklistIcon$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "setInternalchecklistIcon$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;)V", "internalchecklistTitle", "", "getInternalchecklistTitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalchecklistTitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalchecklistSubtitle", "getInternalchecklistSubtitle$RabbitInstructionServiceClient_Kotlin_release", "setInternalchecklistSubtitle$RabbitInstructionServiceClient_Kotlin_release", "internalchecklistItems", "", "getInternalchecklistItems$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalchecklistItems$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalcompleteActionText", "getInternalcompleteActionText$RabbitInstructionServiceClient_Kotlin_release", "setInternalcompleteActionText$RabbitInstructionServiceClient_Kotlin_release", "internalacknowledgementText", "getInternalacknowledgementText$RabbitInstructionServiceClient_Kotlin_release", "setInternalacknowledgementText$RabbitInstructionServiceClient_Kotlin_release", "checklistIcon", "checklistTitle", "checklistSubtitle", "checklistItems", "completeActionText", "acknowledgementText", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CompleteChecklist;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalacknowledgementText;
        private ImageReference internalchecklistIcon;
        private List<String> internalchecklistItems;
        private String internalchecklistSubtitle;
        private String internalchecklistTitle;
        private String internalcompleteActionText;

        public final Builder acknowledgementText(String acknowledgementText) {
            this.internalacknowledgementText = acknowledgementText;
            return this;
        }

        public final CompleteChecklist build() {
            return new CompleteChecklist(this, null);
        }

        public final Builder checklistIcon(ImageReference checklistIcon) {
            this.internalchecklistIcon = checklistIcon;
            return this;
        }

        public final Builder checklistItems(List<String> checklistItems) {
            this.internalchecklistItems = checklistItems;
            return this;
        }

        public final Builder checklistSubtitle(String checklistSubtitle) {
            this.internalchecklistSubtitle = checklistSubtitle;
            return this;
        }

        public final Builder checklistTitle(String checklistTitle) {
            this.internalchecklistTitle = checklistTitle;
            return this;
        }

        public final Builder completeActionText(String completeActionText) {
            this.internalcompleteActionText = completeActionText;
            return this;
        }

        /* JADX INFO: renamed from: getInternalacknowledgementText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalacknowledgementText() {
            return this.internalacknowledgementText;
        }

        /* JADX INFO: renamed from: getInternalchecklistIcon$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ImageReference getInternalchecklistIcon() {
            return this.internalchecklistIcon;
        }

        public final List<String> getInternalchecklistItems$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalchecklistItems;
        }

        /* JADX INFO: renamed from: getInternalchecklistSubtitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalchecklistSubtitle() {
            return this.internalchecklistSubtitle;
        }

        /* JADX INFO: renamed from: getInternalchecklistTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalchecklistTitle() {
            return this.internalchecklistTitle;
        }

        /* JADX INFO: renamed from: getInternalcompleteActionText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcompleteActionText() {
            return this.internalcompleteActionText;
        }

        public final void setInternalacknowledgementText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalacknowledgementText = str;
        }

        public final void setInternalchecklistIcon$RabbitInstructionServiceClient_Kotlin_release(ImageReference imageReference) {
            this.internalchecklistIcon = imageReference;
        }

        public final void setInternalchecklistItems$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalchecklistItems = list;
        }

        public final void setInternalchecklistSubtitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalchecklistSubtitle = str;
        }

        public final void setInternalchecklistTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalchecklistTitle = str;
        }

        public final void setInternalcompleteActionText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcompleteActionText = str;
        }
    }

    private CompleteChecklist(Builder builder) {
        String internalchecklistTitle = builder.getInternalchecklistTitle();
        Intrinsics.checkNotNull(internalchecklistTitle);
        this.checklistTitle = internalchecklistTitle;
        List<String> internalchecklistItems$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalchecklistItems$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalchecklistItems$RabbitInstructionServiceClient_Kotlin_release);
        this.checklistItems = internalchecklistItems$RabbitInstructionServiceClient_Kotlin_release;
        this.checklistIcon = builder.getInternalchecklistIcon();
        this.checklistSubtitle = builder.getInternalchecklistSubtitle();
        this.completeActionText = builder.getInternalcompleteActionText();
        this.acknowledgementText = builder.getInternalacknowledgementText();
    }

    public /* synthetic */ CompleteChecklist(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CompleteChecklist.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CompleteChecklist");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CompleteChecklist) other).hashCode()));
    }

    public final String getAcknowledgementText() {
        return this.acknowledgementText;
    }

    public final ImageReference getChecklistIcon() {
        return this.checklistIcon;
    }

    public final List<String> getChecklistItems() {
        return this.checklistItems;
    }

    public final String getChecklistSubtitle() {
        return this.checklistSubtitle;
    }

    public final String getChecklistTitle() {
        return this.checklistTitle;
    }

    public final String getCompleteActionText() {
        return this.completeActionText;
    }

    public int hashCode() {
        ImageReference imageReference = this.checklistIcon;
        String string = imageReference != null ? imageReference.toString() : null;
        int iM = c$$ExternalSyntheticOutline0.m((string != null ? string.hashCode() : 0) * 31, 31, this.checklistTitle);
        String str = this.checklistSubtitle;
        int iM2 = B$$ExternalSyntheticOutline0.m((iM + (str != null ? str.hashCode() : 0)) * 31, 31, this.checklistItems);
        String str2 = this.completeActionText;
        int iHashCode = (iM2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.acknowledgementText;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }
}
