package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentMessage.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/PresentMessage;", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/PresentMessage$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/PresentMessage$Builder;)V", "message", "Lcom/amazon/rabbit/instruction/client/kotlin/PlainTextMessage;", "getMessage", "()Lcom/amazon/rabbit/instruction/client/kotlin/PlainTextMessage;", "dismissText", "", "getDismissText", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PresentMessage extends InstructionTypeData {
    private final String dismissText;
    private final PlainTextMessage message;

    /* JADX INFO: compiled from: PresentMessage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/PresentMessage$Builder;", "", "<init>", "()V", "internalmessage", "Lcom/amazon/rabbit/instruction/client/kotlin/PlainTextMessage;", "getInternalmessage$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/PlainTextMessage;", "setInternalmessage$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/PlainTextMessage;)V", "internaldismissText", "", "getInternaldismissText$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaldismissText$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "message", "dismissText", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/PresentMessage;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaldismissText;
        private PlainTextMessage internalmessage;

        public final PresentMessage build() {
            return new PresentMessage(this, null);
        }

        public final Builder dismissText(String dismissText) {
            this.internaldismissText = dismissText;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldismissText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldismissText() {
            return this.internaldismissText;
        }

        /* JADX INFO: renamed from: getInternalmessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final PlainTextMessage getInternalmessage() {
            return this.internalmessage;
        }

        public final Builder message(PlainTextMessage message) {
            this.internalmessage = message;
            return this;
        }

        public final void setInternaldismissText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldismissText = str;
        }

        public final void setInternalmessage$RabbitInstructionServiceClient_Kotlin_release(PlainTextMessage plainTextMessage) {
            this.internalmessage = plainTextMessage;
        }
    }

    private PresentMessage(Builder builder) {
        this.message = builder.getInternalmessage();
        this.dismissText = builder.getInternaldismissText();
    }

    public /* synthetic */ PresentMessage(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, PresentMessage.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.PresentMessage");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((PresentMessage) other).hashCode()));
    }

    public final String getDismissText() {
        return this.dismissText;
    }

    public final PlainTextMessage getMessage() {
        return this.message;
    }

    public int hashCode() {
        PlainTextMessage plainTextMessage = this.message;
        String string = plainTextMessage != null ? plainTextMessage.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        String str = this.dismissText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
