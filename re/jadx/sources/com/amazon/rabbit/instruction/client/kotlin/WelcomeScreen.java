package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WelcomeScreen.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/WelcomeScreen;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/WelcomeScreen$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/WelcomeScreen$Builder;)V", "title", "", "getTitle", "()Ljava/lang/String;", "headerImage", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getHeaderImage", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "message", "getMessage", "trainingContent", "Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent;", "getTrainingContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent;", "primaryButtonTitle", "getPrimaryButtonTitle", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WelcomeScreen {
    private final ImageReference headerImage;
    private final String message;
    private final String primaryButtonTitle;
    private final String title;
    private final TrainingContent trainingContent;

    /* JADX INFO: compiled from: WelcomeScreen.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0006\u0010!\u001a\u00020\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/WelcomeScreen$Builder;", "", "<init>", "()V", "internaltitle", "", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalheaderImage", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "setInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;)V", "internalmessage", "getInternalmessage$RabbitInstructionServiceClient_Kotlin_release", "setInternalmessage$RabbitInstructionServiceClient_Kotlin_release", "internaltrainingContent", "Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent;", "getInternaltrainingContent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent;", "setInternaltrainingContent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TrainingContent;)V", "internalprimaryButtonTitle", "getInternalprimaryButtonTitle$RabbitInstructionServiceClient_Kotlin_release", "setInternalprimaryButtonTitle$RabbitInstructionServiceClient_Kotlin_release", "title", "headerImage", "message", "trainingContent", "primaryButtonTitle", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/WelcomeScreen;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private ImageReference internalheaderImage;
        private String internalmessage;
        private String internalprimaryButtonTitle;
        private String internaltitle;
        private TrainingContent internaltrainingContent;

        public final WelcomeScreen build() {
            return new WelcomeScreen(this, null);
        }

        /* JADX INFO: renamed from: getInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ImageReference getInternalheaderImage() {
            return this.internalheaderImage;
        }

        /* JADX INFO: renamed from: getInternalmessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalmessage() {
            return this.internalmessage;
        }

        /* JADX INFO: renamed from: getInternalprimaryButtonTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalprimaryButtonTitle() {
            return this.internalprimaryButtonTitle;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        /* JADX INFO: renamed from: getInternaltrainingContent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final TrainingContent getInternaltrainingContent() {
            return this.internaltrainingContent;
        }

        public final Builder headerImage(ImageReference headerImage) {
            this.internalheaderImage = headerImage;
            return this;
        }

        public final Builder message(String message) {
            this.internalmessage = message;
            return this;
        }

        public final Builder primaryButtonTitle(String primaryButtonTitle) {
            this.internalprimaryButtonTitle = primaryButtonTitle;
            return this;
        }

        public final void setInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release(ImageReference imageReference) {
            this.internalheaderImage = imageReference;
        }

        public final void setInternalmessage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalmessage = str;
        }

        public final void setInternalprimaryButtonTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalprimaryButtonTitle = str;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final void setInternaltrainingContent$RabbitInstructionServiceClient_Kotlin_release(TrainingContent trainingContent) {
            this.internaltrainingContent = trainingContent;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }

        public final Builder trainingContent(TrainingContent trainingContent) {
            this.internaltrainingContent = trainingContent;
            return this;
        }
    }

    private WelcomeScreen(Builder builder) {
        String internaltitle = builder.getInternaltitle();
        Intrinsics.checkNotNull(internaltitle);
        this.title = internaltitle;
        ImageReference internalheaderImage = builder.getInternalheaderImage();
        Intrinsics.checkNotNull(internalheaderImage);
        this.headerImage = internalheaderImage;
        String internalmessage = builder.getInternalmessage();
        Intrinsics.checkNotNull(internalmessage);
        this.message = internalmessage;
        TrainingContent internaltrainingContent = builder.getInternaltrainingContent();
        Intrinsics.checkNotNull(internaltrainingContent);
        this.trainingContent = internaltrainingContent;
        String internalprimaryButtonTitle = builder.getInternalprimaryButtonTitle();
        Intrinsics.checkNotNull(internalprimaryButtonTitle);
        this.primaryButtonTitle = internalprimaryButtonTitle;
    }

    public /* synthetic */ WelcomeScreen(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, WelcomeScreen.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.WelcomeScreen");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((WelcomeScreen) other).hashCode()));
    }

    public final ImageReference getHeaderImage() {
        return this.headerImage;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TrainingContent getTrainingContent() {
        return this.trainingContent;
    }

    public int hashCode() {
        return this.primaryButtonTitle.hashCode() + ((this.trainingContent.toString().hashCode() + c$$ExternalSyntheticOutline0.m((this.headerImage.toString().hashCode() + (this.title.hashCode() * 31)) * 31, 31, this.message)) * 31);
    }
}
