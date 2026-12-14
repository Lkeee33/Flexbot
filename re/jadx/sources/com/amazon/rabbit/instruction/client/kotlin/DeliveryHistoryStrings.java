package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryHistoryStrings.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001+B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010)\u001a\u00020*H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u0013\u0010 \u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\tR\u0013\u0010\"\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u0013\u0010$\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\t¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DeliveryHistoryStrings;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/DeliveryHistoryStrings$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/DeliveryHistoryStrings$Builder;)V", "navigationButton", "", "getNavigationButton", "()Ljava/lang/String;", "header", "getHeader", "filterAll", "getFilterAll", "filterDefects", "getFilterDefects", "filterUpdated", "getFilterUpdated", "defect", "getDefect", "defectPlural", "getDefectPlural", "noDefects", "getNoDefects", "selfServiceInterruptionHeader", "getSelfServiceInterruptionHeader", "selfServiceInterruptionLink", "getSelfServiceInterruptionLink", "selfServiceInterruptionBlurb", "getSelfServiceInterruptionBlurb", "faqLink", "getFaqLink", "emailSupportLink", "getEmailSupportLink", "emailSupportSubject", "getEmailSupportSubject", "emailSupportBody", "getEmailSupportBody", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryHistoryStrings {
    private final String defect;
    private final String defectPlural;
    private final String emailSupportBody;
    private final String emailSupportLink;
    private final String emailSupportSubject;
    private final String faqLink;
    private final String filterAll;
    private final String filterDefects;
    private final String filterUpdated;
    private final String header;
    private final String navigationButton;
    private final String noDefects;
    private final String selfServiceInterruptionBlurb;
    private final String selfServiceInterruptionHeader;
    private final String selfServiceInterruptionLink;

    /* JADX INFO: compiled from: DeliveryHistoryStrings.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b>\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00104\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0005J\u0010\u00105\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010\u0005J\u0010\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u0005J\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0005J\u0010\u00108\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u00010\u0005J\u0010\u00109\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u00010\u0005J\u0010\u0010:\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u00010\u0005J\u0010\u0010;\u001a\u00020\u00002\b\u0010;\u001a\u0004\u0018\u00010\u0005J\u0010\u0010<\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010\u0005J\u0010\u0010=\u001a\u00020\u00002\b\u0010=\u001a\u0004\u0018\u00010\u0005J\u0010\u0010>\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010\u0005J\u0010\u0010?\u001a\u00020\u00002\b\u0010?\u001a\u0004\u0018\u00010\u0005J\u0010\u0010@\u001a\u00020\u00002\b\u0010@\u001a\u0004\u0018\u00010\u0005J\u0010\u0010A\u001a\u00020\u00002\b\u0010A\u001a\u0004\u0018\u00010\u0005J\u0010\u0010B\u001a\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010\u0005J\u0006\u0010C\u001a\u00020DR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\t¨\u0006E"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DeliveryHistoryStrings$Builder;", "", "<init>", "()V", "internalnavigationButton", "", "getInternalnavigationButton$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalnavigationButton$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalheader", "getInternalheader$RabbitInstructionServiceClient_Kotlin_release", "setInternalheader$RabbitInstructionServiceClient_Kotlin_release", "internalfilterAll", "getInternalfilterAll$RabbitInstructionServiceClient_Kotlin_release", "setInternalfilterAll$RabbitInstructionServiceClient_Kotlin_release", "internalfilterDefects", "getInternalfilterDefects$RabbitInstructionServiceClient_Kotlin_release", "setInternalfilterDefects$RabbitInstructionServiceClient_Kotlin_release", "internalfilterUpdated", "getInternalfilterUpdated$RabbitInstructionServiceClient_Kotlin_release", "setInternalfilterUpdated$RabbitInstructionServiceClient_Kotlin_release", "internaldefect", "getInternaldefect$RabbitInstructionServiceClient_Kotlin_release", "setInternaldefect$RabbitInstructionServiceClient_Kotlin_release", "internaldefectPlural", "getInternaldefectPlural$RabbitInstructionServiceClient_Kotlin_release", "setInternaldefectPlural$RabbitInstructionServiceClient_Kotlin_release", "internalnoDefects", "getInternalnoDefects$RabbitInstructionServiceClient_Kotlin_release", "setInternalnoDefects$RabbitInstructionServiceClient_Kotlin_release", "internalselfServiceInterruptionHeader", "getInternalselfServiceInterruptionHeader$RabbitInstructionServiceClient_Kotlin_release", "setInternalselfServiceInterruptionHeader$RabbitInstructionServiceClient_Kotlin_release", "internalselfServiceInterruptionLink", "getInternalselfServiceInterruptionLink$RabbitInstructionServiceClient_Kotlin_release", "setInternalselfServiceInterruptionLink$RabbitInstructionServiceClient_Kotlin_release", "internalselfServiceInterruptionBlurb", "getInternalselfServiceInterruptionBlurb$RabbitInstructionServiceClient_Kotlin_release", "setInternalselfServiceInterruptionBlurb$RabbitInstructionServiceClient_Kotlin_release", "internalfaqLink", "getInternalfaqLink$RabbitInstructionServiceClient_Kotlin_release", "setInternalfaqLink$RabbitInstructionServiceClient_Kotlin_release", "internalemailSupportLink", "getInternalemailSupportLink$RabbitInstructionServiceClient_Kotlin_release", "setInternalemailSupportLink$RabbitInstructionServiceClient_Kotlin_release", "internalemailSupportSubject", "getInternalemailSupportSubject$RabbitInstructionServiceClient_Kotlin_release", "setInternalemailSupportSubject$RabbitInstructionServiceClient_Kotlin_release", "internalemailSupportBody", "getInternalemailSupportBody$RabbitInstructionServiceClient_Kotlin_release", "setInternalemailSupportBody$RabbitInstructionServiceClient_Kotlin_release", "navigationButton", "header", "filterAll", "filterDefects", "filterUpdated", "defect", "defectPlural", "noDefects", "selfServiceInterruptionHeader", "selfServiceInterruptionLink", "selfServiceInterruptionBlurb", "faqLink", "emailSupportLink", "emailSupportSubject", "emailSupportBody", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/DeliveryHistoryStrings;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaldefect;
        private String internaldefectPlural;
        private String internalemailSupportBody;
        private String internalemailSupportLink;
        private String internalemailSupportSubject;
        private String internalfaqLink;
        private String internalfilterAll;
        private String internalfilterDefects;
        private String internalfilterUpdated;
        private String internalheader;
        private String internalnavigationButton;
        private String internalnoDefects;
        private String internalselfServiceInterruptionBlurb;
        private String internalselfServiceInterruptionHeader;
        private String internalselfServiceInterruptionLink;

        public final DeliveryHistoryStrings build() {
            return new DeliveryHistoryStrings(this, null);
        }

        public final Builder defect(String defect) {
            this.internaldefect = defect;
            return this;
        }

        public final Builder defectPlural(String defectPlural) {
            this.internaldefectPlural = defectPlural;
            return this;
        }

        public final Builder emailSupportBody(String emailSupportBody) {
            this.internalemailSupportBody = emailSupportBody;
            return this;
        }

        public final Builder emailSupportLink(String emailSupportLink) {
            this.internalemailSupportLink = emailSupportLink;
            return this;
        }

        public final Builder emailSupportSubject(String emailSupportSubject) {
            this.internalemailSupportSubject = emailSupportSubject;
            return this;
        }

        public final Builder faqLink(String faqLink) {
            this.internalfaqLink = faqLink;
            return this;
        }

        public final Builder filterAll(String filterAll) {
            this.internalfilterAll = filterAll;
            return this;
        }

        public final Builder filterDefects(String filterDefects) {
            this.internalfilterDefects = filterDefects;
            return this;
        }

        public final Builder filterUpdated(String filterUpdated) {
            this.internalfilterUpdated = filterUpdated;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldefect$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldefect() {
            return this.internaldefect;
        }

        /* JADX INFO: renamed from: getInternaldefectPlural$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldefectPlural() {
            return this.internaldefectPlural;
        }

        /* JADX INFO: renamed from: getInternalemailSupportBody$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalemailSupportBody() {
            return this.internalemailSupportBody;
        }

        /* JADX INFO: renamed from: getInternalemailSupportLink$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalemailSupportLink() {
            return this.internalemailSupportLink;
        }

        /* JADX INFO: renamed from: getInternalemailSupportSubject$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalemailSupportSubject() {
            return this.internalemailSupportSubject;
        }

        /* JADX INFO: renamed from: getInternalfaqLink$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfaqLink() {
            return this.internalfaqLink;
        }

        /* JADX INFO: renamed from: getInternalfilterAll$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfilterAll() {
            return this.internalfilterAll;
        }

        /* JADX INFO: renamed from: getInternalfilterDefects$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfilterDefects() {
            return this.internalfilterDefects;
        }

        /* JADX INFO: renamed from: getInternalfilterUpdated$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfilterUpdated() {
            return this.internalfilterUpdated;
        }

        /* JADX INFO: renamed from: getInternalheader$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalheader() {
            return this.internalheader;
        }

        /* JADX INFO: renamed from: getInternalnavigationButton$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalnavigationButton() {
            return this.internalnavigationButton;
        }

        /* JADX INFO: renamed from: getInternalnoDefects$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalnoDefects() {
            return this.internalnoDefects;
        }

        /* JADX INFO: renamed from: getInternalselfServiceInterruptionBlurb$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalselfServiceInterruptionBlurb() {
            return this.internalselfServiceInterruptionBlurb;
        }

        /* JADX INFO: renamed from: getInternalselfServiceInterruptionHeader$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalselfServiceInterruptionHeader() {
            return this.internalselfServiceInterruptionHeader;
        }

        /* JADX INFO: renamed from: getInternalselfServiceInterruptionLink$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalselfServiceInterruptionLink() {
            return this.internalselfServiceInterruptionLink;
        }

        public final Builder header(String header) {
            this.internalheader = header;
            return this;
        }

        public final Builder navigationButton(String navigationButton) {
            this.internalnavigationButton = navigationButton;
            return this;
        }

        public final Builder noDefects(String noDefects) {
            this.internalnoDefects = noDefects;
            return this;
        }

        public final Builder selfServiceInterruptionBlurb(String selfServiceInterruptionBlurb) {
            this.internalselfServiceInterruptionBlurb = selfServiceInterruptionBlurb;
            return this;
        }

        public final Builder selfServiceInterruptionHeader(String selfServiceInterruptionHeader) {
            this.internalselfServiceInterruptionHeader = selfServiceInterruptionHeader;
            return this;
        }

        public final Builder selfServiceInterruptionLink(String selfServiceInterruptionLink) {
            this.internalselfServiceInterruptionLink = selfServiceInterruptionLink;
            return this;
        }

        public final void setInternaldefect$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldefect = str;
        }

        public final void setInternaldefectPlural$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldefectPlural = str;
        }

        public final void setInternalemailSupportBody$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalemailSupportBody = str;
        }

        public final void setInternalemailSupportLink$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalemailSupportLink = str;
        }

        public final void setInternalemailSupportSubject$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalemailSupportSubject = str;
        }

        public final void setInternalfaqLink$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfaqLink = str;
        }

        public final void setInternalfilterAll$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfilterAll = str;
        }

        public final void setInternalfilterDefects$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfilterDefects = str;
        }

        public final void setInternalfilterUpdated$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfilterUpdated = str;
        }

        public final void setInternalheader$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalheader = str;
        }

        public final void setInternalnavigationButton$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalnavigationButton = str;
        }

        public final void setInternalnoDefects$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalnoDefects = str;
        }

        public final void setInternalselfServiceInterruptionBlurb$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalselfServiceInterruptionBlurb = str;
        }

        public final void setInternalselfServiceInterruptionHeader$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalselfServiceInterruptionHeader = str;
        }

        public final void setInternalselfServiceInterruptionLink$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalselfServiceInterruptionLink = str;
        }
    }

    private DeliveryHistoryStrings(Builder builder) {
        this.navigationButton = builder.getInternalnavigationButton();
        this.header = builder.getInternalheader();
        this.filterAll = builder.getInternalfilterAll();
        this.filterDefects = builder.getInternalfilterDefects();
        this.filterUpdated = builder.getInternalfilterUpdated();
        this.defect = builder.getInternaldefect();
        this.defectPlural = builder.getInternaldefectPlural();
        this.noDefects = builder.getInternalnoDefects();
        this.selfServiceInterruptionHeader = builder.getInternalselfServiceInterruptionHeader();
        this.selfServiceInterruptionLink = builder.getInternalselfServiceInterruptionLink();
        this.selfServiceInterruptionBlurb = builder.getInternalselfServiceInterruptionBlurb();
        this.faqLink = builder.getInternalfaqLink();
        this.emailSupportLink = builder.getInternalemailSupportLink();
        this.emailSupportSubject = builder.getInternalemailSupportSubject();
        this.emailSupportBody = builder.getInternalemailSupportBody();
    }

    public /* synthetic */ DeliveryHistoryStrings(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, DeliveryHistoryStrings.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.DeliveryHistoryStrings");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((DeliveryHistoryStrings) other).hashCode()));
    }

    public final String getDefect() {
        return this.defect;
    }

    public final String getDefectPlural() {
        return this.defectPlural;
    }

    public final String getEmailSupportBody() {
        return this.emailSupportBody;
    }

    public final String getEmailSupportLink() {
        return this.emailSupportLink;
    }

    public final String getEmailSupportSubject() {
        return this.emailSupportSubject;
    }

    public final String getFaqLink() {
        return this.faqLink;
    }

    public final String getFilterAll() {
        return this.filterAll;
    }

    public final String getFilterDefects() {
        return this.filterDefects;
    }

    public final String getFilterUpdated() {
        return this.filterUpdated;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getNavigationButton() {
        return this.navigationButton;
    }

    public final String getNoDefects() {
        return this.noDefects;
    }

    public final String getSelfServiceInterruptionBlurb() {
        return this.selfServiceInterruptionBlurb;
    }

    public final String getSelfServiceInterruptionHeader() {
        return this.selfServiceInterruptionHeader;
    }

    public final String getSelfServiceInterruptionLink() {
        return this.selfServiceInterruptionLink;
    }

    public int hashCode() {
        String str = this.navigationButton;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.header;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.filterAll;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.filterDefects;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.filterUpdated;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.defect;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.defectPlural;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.noDefects;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.selfServiceInterruptionHeader;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.selfServiceInterruptionLink;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.selfServiceInterruptionBlurb;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.faqLink;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.emailSupportLink;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.emailSupportSubject;
        int iHashCode14 = (iHashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.emailSupportBody;
        return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
    }
}
