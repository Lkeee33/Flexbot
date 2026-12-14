package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DocumentInfo.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DocumentInfo;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/DocumentInfo$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/DocumentInfo$Builder;)V", "documentId", "", "getDocumentId", "()Ljava/lang/String;", "documentETag", "getDocumentETag", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DocumentInfo {
    private final String documentETag;
    private final String documentId;

    /* JADX INFO: compiled from: DocumentInfo.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DocumentInfo$Builder;", "", "<init>", "()V", "internaldocumentId", "", "getInternaldocumentId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaldocumentId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaldocumentETag", "getInternaldocumentETag$RabbitInstructionServiceClient_Kotlin_release", "setInternaldocumentETag$RabbitInstructionServiceClient_Kotlin_release", "documentId", "documentETag", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/DocumentInfo;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaldocumentETag;
        private String internaldocumentId;

        public final DocumentInfo build() {
            return new DocumentInfo(this, null);
        }

        public final Builder documentETag(String documentETag) {
            this.internaldocumentETag = documentETag;
            return this;
        }

        public final Builder documentId(String documentId) {
            this.internaldocumentId = documentId;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldocumentETag$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldocumentETag() {
            return this.internaldocumentETag;
        }

        /* JADX INFO: renamed from: getInternaldocumentId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldocumentId() {
            return this.internaldocumentId;
        }

        public final void setInternaldocumentETag$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldocumentETag = str;
        }

        public final void setInternaldocumentId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldocumentId = str;
        }
    }

    private DocumentInfo(Builder builder) {
        String internaldocumentId = builder.getInternaldocumentId();
        Intrinsics.checkNotNull(internaldocumentId);
        this.documentId = internaldocumentId;
        String internaldocumentETag = builder.getInternaldocumentETag();
        Intrinsics.checkNotNull(internaldocumentETag);
        this.documentETag = internaldocumentETag;
    }

    public /* synthetic */ DocumentInfo(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, DocumentInfo.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.DocumentInfo");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((DocumentInfo) other).hashCode()));
    }

    public final String getDocumentETag() {
        return this.documentETag;
    }

    public final String getDocumentId() {
        return this.documentId;
    }

    public int hashCode() {
        return this.documentETag.hashCode() + (this.documentId.hashCode() * 31);
    }
}
