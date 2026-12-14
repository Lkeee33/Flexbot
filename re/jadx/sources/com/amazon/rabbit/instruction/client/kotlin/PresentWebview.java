package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazonaws.services.s3.internal.Constants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentWebview.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0082\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/PresentWebview;", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/PresentWebview$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/PresentWebview$Builder;)V", "title", "", "getTitle", "()Ljava/lang/String;", MetricsConstants.DESCRIPTION, "getDescription", Constants.URL_ENCODING, "getUrl", "deadline", "getDeadline", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PresentWebview extends InstructionTypeData {
    private final String deadline;
    private final String description;
    private final String title;
    private final String url;

    /* JADX INFO: compiled from: PresentWebview.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0017\u001a\u00020\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/PresentWebview$Builder;", "", "<init>", "()V", "internaltitle", "", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaldescription", "getInternaldescription$RabbitInstructionServiceClient_Kotlin_release", "setInternaldescription$RabbitInstructionServiceClient_Kotlin_release", "internalurl", "getInternalurl$RabbitInstructionServiceClient_Kotlin_release", "setInternalurl$RabbitInstructionServiceClient_Kotlin_release", "internaldeadline", "getInternaldeadline$RabbitInstructionServiceClient_Kotlin_release", "setInternaldeadline$RabbitInstructionServiceClient_Kotlin_release", "title", MetricsConstants.DESCRIPTION, Constants.URL_ENCODING, "deadline", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/PresentWebview;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaldeadline;
        private String internaldescription;
        private String internaltitle;
        private String internalurl;

        public final PresentWebview build() {
            return new PresentWebview(this, null);
        }

        public final Builder deadline(String deadline) {
            this.internaldeadline = deadline;
            return this;
        }

        public final Builder description(String description) {
            this.internaldescription = description;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldeadline$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldeadline() {
            return this.internaldeadline;
        }

        /* JADX INFO: renamed from: getInternaldescription$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldescription() {
            return this.internaldescription;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        /* JADX INFO: renamed from: getInternalurl$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalurl() {
            return this.internalurl;
        }

        public final void setInternaldeadline$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldeadline = str;
        }

        public final void setInternaldescription$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldescription = str;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final void setInternalurl$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalurl = str;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }

        public final Builder url(String url) {
            this.internalurl = url;
            return this;
        }
    }

    private PresentWebview(Builder builder) {
        String internaltitle = builder.getInternaltitle();
        Intrinsics.checkNotNull(internaltitle);
        this.title = internaltitle;
        String internaldescription = builder.getInternaldescription();
        Intrinsics.checkNotNull(internaldescription);
        this.description = internaldescription;
        String internalurl = builder.getInternalurl();
        Intrinsics.checkNotNull(internalurl);
        this.url = internalurl;
        this.deadline = builder.getInternaldeadline();
    }

    public /* synthetic */ PresentWebview(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, PresentWebview.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.PresentWebview");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((PresentWebview) other).hashCode()));
    }

    public final String getDeadline() {
        return this.deadline;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.description), 31, this.url);
        String str = this.deadline;
        return iM + (str != null ? str.hashCode() : 0);
    }
}
