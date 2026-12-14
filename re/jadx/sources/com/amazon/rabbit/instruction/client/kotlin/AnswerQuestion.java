package com.amazon.rabbit.instruction.client.kotlin;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.scanner.CameraScanMetricsHelper;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnswerQuestion.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002 !B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0082\u0004J\n\u0010\u001e\u001a\u00020\u001fH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\t¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion;", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$Builder;)V", "question", "", "getQuestion", "()Ljava/lang/String;", "answerType", "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$AnswerType;", "getAnswerType", "()Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$AnswerType;", "isOptional", "", "()Z", "answerChoices", "", "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice;", "getAnswerChoices", "()Ljava/util/List;", "noAnswerChoice", "getNoAnswerChoice", "()Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice;", "title", "getTitle", "equals", "other", "", "hashCode", "", "AnswerType", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnswerQuestion extends InstructionTypeData {
    private final List<AnswerChoice> answerChoices;
    private final AnswerType answerType;
    private final boolean isOptional;
    private final AnswerChoice noAnswerChoice;
    private final String question;
    private final String title;

    /* JADX INFO: compiled from: AnswerQuestion.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$AnswerType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "MULTIPLE_CHOICE", CameraScanMetricsHelper.SCANNER_TYPE_SINGLE, "FREE_FORM_TEXT", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AnswerType {
        MULTIPLE_CHOICE("MULTIPLE_CHOICE"),
        SINGLE(CameraScanMetricsHelper.SCANNER_TYPE_SINGLE),
        FREE_FORM_TEXT("FREE_FORM_TEXT");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        AnswerType(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<AnswerType> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: AnswerQuestion.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0005J\u0010\u0010'\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010(\u001a\u00020\u00002\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J\u0015\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0012J\u0010\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0005J\u0006\u0010-\u001a\u00020.R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\t¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$Builder;", "", "<init>", "()V", "internalquestion", "", "getInternalquestion$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalquestion$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalanswerType", "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$AnswerType;", "getInternalanswerType$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$AnswerType;", "setInternalanswerType$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$AnswerType;)V", "internalanswerChoices", "", "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice;", "getInternalanswerChoices$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalanswerChoices$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalisOptional", "", "getInternalisOptional$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalisOptional$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalnoAnswerChoice", "getInternalnoAnswerChoice$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice;", "setInternalnoAnswerChoice$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice;)V", "internaltitle", "getInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "setInternaltitle$RabbitInstructionServiceClient_Kotlin_release", "question", "answerType", "answerChoices", "isOptional", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion$Builder;", "noAnswerChoice", "title", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestion;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<AnswerChoice> internalanswerChoices;
        private AnswerType internalanswerType;
        private Boolean internalisOptional;
        private AnswerChoice internalnoAnswerChoice;
        private String internalquestion;
        private String internaltitle;

        public final Builder answerChoices(List<AnswerChoice> answerChoices) {
            this.internalanswerChoices = answerChoices;
            return this;
        }

        public final Builder answerType(AnswerType answerType) {
            this.internalanswerType = answerType;
            return this;
        }

        public final AnswerQuestion build() {
            return new AnswerQuestion(this, null);
        }

        public final List<AnswerChoice> getInternalanswerChoices$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalanswerChoices;
        }

        /* JADX INFO: renamed from: getInternalanswerType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final AnswerType getInternalanswerType() {
            return this.internalanswerType;
        }

        /* JADX INFO: renamed from: getInternalisOptional$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisOptional() {
            return this.internalisOptional;
        }

        /* JADX INFO: renamed from: getInternalnoAnswerChoice$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final AnswerChoice getInternalnoAnswerChoice() {
            return this.internalnoAnswerChoice;
        }

        /* JADX INFO: renamed from: getInternalquestion$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalquestion() {
            return this.internalquestion;
        }

        /* JADX INFO: renamed from: getInternaltitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitle() {
            return this.internaltitle;
        }

        public final Builder isOptional(Boolean isOptional) {
            this.internalisOptional = isOptional;
            return this;
        }

        public final Builder noAnswerChoice(AnswerChoice noAnswerChoice) {
            this.internalnoAnswerChoice = noAnswerChoice;
            return this;
        }

        public final Builder question(String question) {
            this.internalquestion = question;
            return this;
        }

        public final void setInternalanswerChoices$RabbitInstructionServiceClient_Kotlin_release(List<AnswerChoice> list) {
            this.internalanswerChoices = list;
        }

        public final void setInternalanswerType$RabbitInstructionServiceClient_Kotlin_release(AnswerType answerType) {
            this.internalanswerType = answerType;
        }

        public final void setInternalisOptional$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisOptional = bool;
        }

        public final void setInternalnoAnswerChoice$RabbitInstructionServiceClient_Kotlin_release(AnswerChoice answerChoice) {
            this.internalnoAnswerChoice = answerChoice;
        }

        public final void setInternalquestion$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalquestion = str;
        }

        public final void setInternaltitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitle = str;
        }

        public final Builder title(String title) {
            this.internaltitle = title;
            return this;
        }
    }

    private AnswerQuestion(Builder builder) {
        String internalquestion = builder.getInternalquestion();
        Intrinsics.checkNotNull(internalquestion);
        this.question = internalquestion;
        AnswerType internalanswerType = builder.getInternalanswerType();
        Intrinsics.checkNotNull(internalanswerType);
        this.answerType = internalanswerType;
        Boolean internalisOptional = builder.getInternalisOptional();
        Intrinsics.checkNotNull(internalisOptional);
        this.isOptional = internalisOptional.booleanValue();
        this.answerChoices = builder.getInternalanswerChoices$RabbitInstructionServiceClient_Kotlin_release();
        this.noAnswerChoice = builder.getInternalnoAnswerChoice();
        this.title = builder.getInternaltitle();
    }

    public /* synthetic */ AnswerQuestion(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, AnswerQuestion.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.AnswerQuestion");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((AnswerQuestion) other).hashCode()));
    }

    public final List<AnswerChoice> getAnswerChoices() {
        return this.answerChoices;
    }

    public final AnswerType getAnswerType() {
        return this.answerType;
    }

    public final AnswerChoice getNoAnswerChoice() {
        return this.noAnswerChoice;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = (this.answerType.hashCode() + (this.question.hashCode() * 31)) * 31;
        List<AnswerChoice> list = this.answerChoices;
        String string = list != null ? list.toString() : null;
        int iM = J$$ExternalSyntheticOutline0.m((iHashCode + (string != null ? string.hashCode() : 0)) * 31, 31, this.isOptional);
        AnswerChoice answerChoice = this.noAnswerChoice;
        String string2 = answerChoice != null ? answerChoice.toString() : null;
        int iHashCode2 = (iM + (string2 != null ? string2.hashCode() : 0)) * 31;
        String str = this.title;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isOptional, reason: from getter */
    public final boolean getIsOptional() {
        return this.isOptional;
    }
}
