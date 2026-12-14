package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BulletListContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent$Builder;)V", "bullets", "", "", "getBullets", "()Ljava/util/List;", "headerText", "getHeaderText", "()Ljava/lang/String;", "footerText", "getFooterText", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BulletListContent {
    private final List<String> bullets;
    private final String footerText;
    private final String headerText;

    /* JADX INFO: compiled from: BulletListContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0013\u001a\u00020\u00002\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent$Builder;", "", "<init>", "()V", "internalbullets", "", "", "getInternalbullets$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalbullets$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalheaderText", "getInternalheaderText$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalheaderText$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalfooterText", "getInternalfooterText$RabbitInstructionServiceClient_Kotlin_release", "setInternalfooterText$RabbitInstructionServiceClient_Kotlin_release", "bullets", "headerText", "footerText", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/BulletListContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<String> internalbullets;
        private String internalfooterText;
        private String internalheaderText;

        public final BulletListContent build() {
            return new BulletListContent(this, null);
        }

        public final Builder bullets(List<String> bullets) {
            this.internalbullets = bullets;
            return this;
        }

        public final Builder footerText(String footerText) {
            this.internalfooterText = footerText;
            return this;
        }

        public final List<String> getInternalbullets$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalbullets;
        }

        /* JADX INFO: renamed from: getInternalfooterText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfooterText() {
            return this.internalfooterText;
        }

        /* JADX INFO: renamed from: getInternalheaderText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalheaderText() {
            return this.internalheaderText;
        }

        public final Builder headerText(String headerText) {
            this.internalheaderText = headerText;
            return this;
        }

        public final void setInternalbullets$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalbullets = list;
        }

        public final void setInternalfooterText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfooterText = str;
        }

        public final void setInternalheaderText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalheaderText = str;
        }
    }

    private BulletListContent(Builder builder) {
        this.bullets = builder.getInternalbullets$RabbitInstructionServiceClient_Kotlin_release();
        this.headerText = builder.getInternalheaderText();
        this.footerText = builder.getInternalfooterText();
    }

    public /* synthetic */ BulletListContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, BulletListContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.BulletListContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((BulletListContent) other).hashCode()));
    }

    public final List<String> getBullets() {
        return this.bullets;
    }

    public final String getFooterText() {
        return this.footerText;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public int hashCode() {
        List<String> list = this.bullets;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.headerText;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.footerText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
