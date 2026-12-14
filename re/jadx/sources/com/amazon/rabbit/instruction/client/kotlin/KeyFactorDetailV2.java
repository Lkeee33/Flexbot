package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyFactorDetailV2.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailV2;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailV2$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailV2$Builder;)V", "keyFactorDetailName", "", "getKeyFactorDetailName", "()Ljava/lang/String;", "keyFactor", "getKeyFactor", ExtendedNewsfeedRow.ICON, "getIcon", "headerImage", "getHeaderImage", "descriptionKey", "getDescriptionKey", "issueHistory", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory;", "getIssueHistory", "()Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyFactorDetailV2 {
    private final String descriptionKey;
    private final String headerImage;
    private final String icon;
    private final KeyFactorDetailIssueHistory issueHistory;
    private final String keyFactor;
    private final String keyFactorDetailName;

    /* JADX INFO: compiled from: KeyFactorDetailV2.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0010\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\"\u001a\u00020#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailV2$Builder;", "", "<init>", "()V", "internalkeyFactorDetailName", "", "getInternalkeyFactorDetailName$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalkeyFactorDetailName$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalkeyFactor", "getInternalkeyFactor$RabbitInstructionServiceClient_Kotlin_release", "setInternalkeyFactor$RabbitInstructionServiceClient_Kotlin_release", "internalicon", "getInternalicon$RabbitInstructionServiceClient_Kotlin_release", "setInternalicon$RabbitInstructionServiceClient_Kotlin_release", "internalheaderImage", "getInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release", "setInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release", "internaldescriptionKey", "getInternaldescriptionKey$RabbitInstructionServiceClient_Kotlin_release", "setInternaldescriptionKey$RabbitInstructionServiceClient_Kotlin_release", "internalissueHistory", "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory;", "getInternalissueHistory$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory;", "setInternalissueHistory$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailIssueHistory;)V", "keyFactorDetailName", "keyFactor", ExtendedNewsfeedRow.ICON, "headerImage", "descriptionKey", "issueHistory", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/KeyFactorDetailV2;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaldescriptionKey;
        private String internalheaderImage;
        private String internalicon;
        private KeyFactorDetailIssueHistory internalissueHistory;
        private String internalkeyFactor;
        private String internalkeyFactorDetailName;

        public final KeyFactorDetailV2 build() {
            return new KeyFactorDetailV2(this, null);
        }

        public final Builder descriptionKey(String descriptionKey) {
            this.internaldescriptionKey = descriptionKey;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldescriptionKey$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldescriptionKey() {
            return this.internaldescriptionKey;
        }

        /* JADX INFO: renamed from: getInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalheaderImage() {
            return this.internalheaderImage;
        }

        /* JADX INFO: renamed from: getInternalicon$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalicon() {
            return this.internalicon;
        }

        /* JADX INFO: renamed from: getInternalissueHistory$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final KeyFactorDetailIssueHistory getInternalissueHistory() {
            return this.internalissueHistory;
        }

        /* JADX INFO: renamed from: getInternalkeyFactor$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalkeyFactor() {
            return this.internalkeyFactor;
        }

        /* JADX INFO: renamed from: getInternalkeyFactorDetailName$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalkeyFactorDetailName() {
            return this.internalkeyFactorDetailName;
        }

        public final Builder headerImage(String headerImage) {
            this.internalheaderImage = headerImage;
            return this;
        }

        public final Builder icon(String icon) {
            this.internalicon = icon;
            return this;
        }

        public final Builder issueHistory(KeyFactorDetailIssueHistory issueHistory) {
            this.internalissueHistory = issueHistory;
            return this;
        }

        public final Builder keyFactor(String keyFactor) {
            this.internalkeyFactor = keyFactor;
            return this;
        }

        public final Builder keyFactorDetailName(String keyFactorDetailName) {
            this.internalkeyFactorDetailName = keyFactorDetailName;
            return this;
        }

        public final void setInternaldescriptionKey$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldescriptionKey = str;
        }

        public final void setInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalheaderImage = str;
        }

        public final void setInternalicon$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalicon = str;
        }

        public final void setInternalissueHistory$RabbitInstructionServiceClient_Kotlin_release(KeyFactorDetailIssueHistory keyFactorDetailIssueHistory) {
            this.internalissueHistory = keyFactorDetailIssueHistory;
        }

        public final void setInternalkeyFactor$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalkeyFactor = str;
        }

        public final void setInternalkeyFactorDetailName$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalkeyFactorDetailName = str;
        }
    }

    private KeyFactorDetailV2(Builder builder) {
        String internalkeyFactorDetailName = builder.getInternalkeyFactorDetailName();
        Intrinsics.checkNotNull(internalkeyFactorDetailName);
        this.keyFactorDetailName = internalkeyFactorDetailName;
        String internalkeyFactor = builder.getInternalkeyFactor();
        Intrinsics.checkNotNull(internalkeyFactor);
        this.keyFactor = internalkeyFactor;
        String internalicon = builder.getInternalicon();
        Intrinsics.checkNotNull(internalicon);
        this.icon = internalicon;
        String internalheaderImage = builder.getInternalheaderImage();
        Intrinsics.checkNotNull(internalheaderImage);
        this.headerImage = internalheaderImage;
        String internaldescriptionKey = builder.getInternaldescriptionKey();
        Intrinsics.checkNotNull(internaldescriptionKey);
        this.descriptionKey = internaldescriptionKey;
        KeyFactorDetailIssueHistory internalissueHistory = builder.getInternalissueHistory();
        Intrinsics.checkNotNull(internalissueHistory);
        this.issueHistory = internalissueHistory;
    }

    public /* synthetic */ KeyFactorDetailV2(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, KeyFactorDetailV2.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.KeyFactorDetailV2");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((KeyFactorDetailV2) other).hashCode()));
    }

    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final String getHeaderImage() {
        return this.headerImage;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final KeyFactorDetailIssueHistory getIssueHistory() {
        return this.issueHistory;
    }

    public final String getKeyFactor() {
        return this.keyFactor;
    }

    public final String getKeyFactorDetailName() {
        return this.keyFactorDetailName;
    }

    public int hashCode() {
        return this.issueHistory.toString().hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.keyFactorDetailName.hashCode() * 31, 31, this.keyFactor), 31, this.icon), 31, this.headerImage), 31, this.descriptionKey);
    }
}
