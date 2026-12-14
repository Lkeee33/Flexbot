package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EgregiousDeliveryModelConfigurationContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/EgregiousDeliveryModelConfigurationContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/EgregiousDeliveryModelConfigurationContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/EgregiousDeliveryModelConfigurationContent$Builder;)V", "modelThreshold", "", "getModelThreshold", "()D", "reportIssueStringKeys", "", "", "getReportIssueStringKeys", "()Ljava/util/List;", "modelUrl", "getModelUrl", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EgregiousDeliveryModelConfigurationContent extends Content {
    private final double modelThreshold;
    private final String modelUrl;
    private final List<String> reportIssueStringKeys;

    /* JADX INFO: compiled from: EgregiousDeliveryModelConfigurationContent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\fJ\u0016\u0010\u001a\u001a\u00020\u00002\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012J\u0006\u0010\u001b\u001a\u00020\u001cR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/EgregiousDeliveryModelConfigurationContent$Builder;", "", "<init>", "()V", "internalmodelThreshold", "", "getInternalmodelThreshold$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Double;", "setInternalmodelThreshold$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "internalmodelUrl", "", "getInternalmodelUrl$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalmodelUrl$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalreportIssueStringKeys", "", "getInternalreportIssueStringKeys$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalreportIssueStringKeys$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "modelThreshold", "(Ljava/lang/Double;)Lcom/amazon/rabbit/instruction/client/kotlin/EgregiousDeliveryModelConfigurationContent$Builder;", "modelUrl", "reportIssueStringKeys", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/EgregiousDeliveryModelConfigurationContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Double internalmodelThreshold;
        private String internalmodelUrl;
        private List<String> internalreportIssueStringKeys;

        public final EgregiousDeliveryModelConfigurationContent build() {
            return new EgregiousDeliveryModelConfigurationContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalmodelThreshold$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternalmodelThreshold() {
            return this.internalmodelThreshold;
        }

        /* JADX INFO: renamed from: getInternalmodelUrl$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalmodelUrl() {
            return this.internalmodelUrl;
        }

        public final List<String> getInternalreportIssueStringKeys$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalreportIssueStringKeys;
        }

        public final Builder modelThreshold(Double modelThreshold) {
            this.internalmodelThreshold = modelThreshold;
            return this;
        }

        public final Builder modelUrl(String modelUrl) {
            this.internalmodelUrl = modelUrl;
            return this;
        }

        public final Builder reportIssueStringKeys(List<String> reportIssueStringKeys) {
            this.internalreportIssueStringKeys = reportIssueStringKeys;
            return this;
        }

        public final void setInternalmodelThreshold$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internalmodelThreshold = d2;
        }

        public final void setInternalmodelUrl$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalmodelUrl = str;
        }

        public final void setInternalreportIssueStringKeys$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalreportIssueStringKeys = list;
        }
    }

    private EgregiousDeliveryModelConfigurationContent(Builder builder) {
        Double internalmodelThreshold = builder.getInternalmodelThreshold();
        Intrinsics.checkNotNull(internalmodelThreshold);
        this.modelThreshold = internalmodelThreshold.doubleValue();
        List<String> internalreportIssueStringKeys$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalreportIssueStringKeys$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalreportIssueStringKeys$RabbitInstructionServiceClient_Kotlin_release);
        this.reportIssueStringKeys = internalreportIssueStringKeys$RabbitInstructionServiceClient_Kotlin_release;
        this.modelUrl = builder.getInternalmodelUrl();
    }

    public /* synthetic */ EgregiousDeliveryModelConfigurationContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, EgregiousDeliveryModelConfigurationContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.EgregiousDeliveryModelConfigurationContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((EgregiousDeliveryModelConfigurationContent) other).hashCode()));
    }

    public final double getModelThreshold() {
        return this.modelThreshold;
    }

    public final String getModelUrl() {
        return this.modelUrl;
    }

    public final List<String> getReportIssueStringKeys() {
        return this.reportIssueStringKeys;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.modelThreshold) * 31;
        String str = this.modelUrl;
        return this.reportIssueStringKeys.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}
