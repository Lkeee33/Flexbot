package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ButtonContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent$Builder;)V", "action", "", "getAction", "()Ljava/lang/String;", "title", "getTitle", ExtendedNewsfeedRow.ICON, "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getIcon", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ButtonContent {
    private final String action;
    private final ImageReference icon;
    private final String title;

    /* JADX INFO: compiled from: ButtonContent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent$Builder;", "", "<init>", "()V", "internaltitle", "", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalicon", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getInternalicon$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "setInternalicon$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;)V", "internalaction", "getInternalaction$RabbitInstructionServiceClient_Kotlin_release", "setInternalaction$RabbitInstructionServiceClient_Kotlin_release", "title", ExtendedNewsfeedRow.ICON, "action", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ButtonContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalaction;
        private ImageReference internalicon;
        private String internaltitle;

        public final Builder action(String action) {
            this.internalaction = action;
            return this;
        }

        public final ButtonContent build() {
            return new ButtonContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalaction$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalaction() {
            return this.internalaction;
        }

        /* JADX INFO: renamed from: getInternalicon$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ImageReference getInternalicon() {
            return this.internalicon;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        public final Builder icon(ImageReference icon) {
            this.internalicon = icon;
            return this;
        }

        public final void setInternalaction$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalaction = str;
        }

        public final void setInternalicon$RabbitInstructionServiceClient_Kotlin_release(ImageReference imageReference) {
            this.internalicon = imageReference;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }
    }

    private ButtonContent(Builder builder) {
        String internalaction = builder.getInternalaction();
        Intrinsics.checkNotNull(internalaction);
        this.action = internalaction;
        this.title = builder.getInternaltitle();
        this.icon = builder.getInternalicon();
    }

    public /* synthetic */ ButtonContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ButtonContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ButtonContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ButtonContent) other).hashCode()));
    }

    public final String getAction() {
        return this.action;
    }

    public final ImageReference getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ImageReference imageReference = this.icon;
        String string = imageReference != null ? imageReference.toString() : null;
        return this.action.hashCode() + ((iHashCode + (string != null ? string.hashCode() : 0)) * 31);
    }
}
