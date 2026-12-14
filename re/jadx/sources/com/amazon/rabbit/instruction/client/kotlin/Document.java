package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.cms.CMSAttributeTableGenerator;

/* JADX INFO: compiled from: Document.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001d\u001a\u00020\u0007H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0019\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Document;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/Document$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Document$Builder;)V", "contentVersion", "", "getContentVersion", "()I", CMSAttributeTableGenerator.CONTENT_TYPE, "", "getContentType", "()Ljava/lang/String;", "content", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "getContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "ttlSeconds", "getTtlSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "syncIntervalSeconds", "getSyncIntervalSeconds", "contentRevision", "getContentRevision", "equals", "", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Document {
    private final Content content;
    private final Integer contentRevision;
    private final String contentType;
    private final int contentVersion;
    private final Integer syncIntervalSeconds;
    private final Integer ttlSeconds;

    /* JADX INFO: compiled from: Document.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010!J\u0015\u0010\"\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010!J\u0015\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010!J\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0012J\u0010\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0018J\u0015\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010!J\u0006\u0010'\u001a\u00020(R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\t¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Document$Builder;", "", "<init>", "()V", "internalttlSeconds", "", "getInternalttlSeconds$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalttlSeconds$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internalsyncIntervalSeconds", "getInternalsyncIntervalSeconds$RabbitInstructionServiceClient_Kotlin_release", "setInternalsyncIntervalSeconds$RabbitInstructionServiceClient_Kotlin_release", "internalcontentVersion", "getInternalcontentVersion$RabbitInstructionServiceClient_Kotlin_release", "setInternalcontentVersion$RabbitInstructionServiceClient_Kotlin_release", "internalcontentType", "", "getInternalcontentType$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalcontentType$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalcontent", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "getInternalcontent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "setInternalcontent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/Content;)V", "internalcontentRevision", "getInternalcontentRevision$RabbitInstructionServiceClient_Kotlin_release", "setInternalcontentRevision$RabbitInstructionServiceClient_Kotlin_release", "ttlSeconds", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/Document$Builder;", "syncIntervalSeconds", "contentVersion", CMSAttributeTableGenerator.CONTENT_TYPE, "content", "contentRevision", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/Document;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Content internalcontent;
        private Integer internalcontentRevision;
        private String internalcontentType;
        private Integer internalcontentVersion;
        private Integer internalsyncIntervalSeconds;
        private Integer internalttlSeconds;

        public final Document build() {
            return new Document(this, null);
        }

        public final Builder content(Content content) {
            this.internalcontent = content;
            return this;
        }

        public final Builder contentRevision(Integer contentRevision) {
            this.internalcontentRevision = contentRevision;
            return this;
        }

        public final Builder contentType(String contentType) {
            this.internalcontentType = contentType;
            return this;
        }

        public final Builder contentVersion(Integer contentVersion) {
            this.internalcontentVersion = contentVersion;
            return this;
        }

        /* JADX INFO: renamed from: getInternalcontent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Content getInternalcontent() {
            return this.internalcontent;
        }

        /* JADX INFO: renamed from: getInternalcontentRevision$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalcontentRevision() {
            return this.internalcontentRevision;
        }

        /* JADX INFO: renamed from: getInternalcontentType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcontentType() {
            return this.internalcontentType;
        }

        /* JADX INFO: renamed from: getInternalcontentVersion$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalcontentVersion() {
            return this.internalcontentVersion;
        }

        /* JADX INFO: renamed from: getInternalsyncIntervalSeconds$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalsyncIntervalSeconds() {
            return this.internalsyncIntervalSeconds;
        }

        /* JADX INFO: renamed from: getInternalttlSeconds$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalttlSeconds() {
            return this.internalttlSeconds;
        }

        public final void setInternalcontent$RabbitInstructionServiceClient_Kotlin_release(Content content) {
            this.internalcontent = content;
        }

        public final void setInternalcontentRevision$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalcontentRevision = num;
        }

        public final void setInternalcontentType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcontentType = str;
        }

        public final void setInternalcontentVersion$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalcontentVersion = num;
        }

        public final void setInternalsyncIntervalSeconds$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalsyncIntervalSeconds = num;
        }

        public final void setInternalttlSeconds$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalttlSeconds = num;
        }

        public final Builder syncIntervalSeconds(Integer syncIntervalSeconds) {
            this.internalsyncIntervalSeconds = syncIntervalSeconds;
            return this;
        }

        public final Builder ttlSeconds(Integer ttlSeconds) {
            this.internalttlSeconds = ttlSeconds;
            return this;
        }
    }

    private Document(Builder builder) {
        Integer internalcontentVersion = builder.getInternalcontentVersion();
        Intrinsics.checkNotNull(internalcontentVersion);
        this.contentVersion = internalcontentVersion.intValue();
        String internalcontentType = builder.getInternalcontentType();
        Intrinsics.checkNotNull(internalcontentType);
        this.contentType = internalcontentType;
        Content internalcontent = builder.getInternalcontent();
        Intrinsics.checkNotNull(internalcontent);
        this.content = internalcontent;
        this.ttlSeconds = builder.getInternalttlSeconds();
        this.syncIntervalSeconds = builder.getInternalsyncIntervalSeconds();
        this.contentRevision = builder.getInternalcontentRevision();
    }

    public /* synthetic */ Document(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Document.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.Document");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((Document) other).hashCode()));
    }

    public final Content getContent() {
        return this.content;
    }

    public final Integer getContentRevision() {
        return this.contentRevision;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final int getContentVersion() {
        return this.contentVersion;
    }

    public final Integer getSyncIntervalSeconds() {
        return this.syncIntervalSeconds;
    }

    public final Integer getTtlSeconds() {
        return this.ttlSeconds;
    }

    public int hashCode() {
        Integer num = this.ttlSeconds;
        int iHashCode = (num != null ? Integer.hashCode(num.intValue()) : 0) * 31;
        Integer num2 = this.syncIntervalSeconds;
        int iHashCode2 = (this.content.toString().hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.contentVersion, (iHashCode + (num2 != null ? Integer.hashCode(num2.intValue()) : 0)) * 31, 31), 31, this.contentType)) * 31;
        Integer num3 = this.contentRevision;
        return iHashCode2 + (num3 != null ? Integer.hashCode(num3.intValue()) : 0);
    }
}
