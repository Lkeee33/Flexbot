package com.amazon.maps.engagement.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackInput.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J^\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\bHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/amazon/maps/engagement/model/TextInputConfig;", "", "inputSize", "Lcom/amazon/maps/engagement/model/TextInputBoxSize;", "questionText", "", "setHint", "minLength", "", "maxLength", "allowedPattern", "inputType", "Lcom/amazon/maps/engagement/model/FeedbackTextInputType;", "<init>", "(Lcom/amazon/maps/engagement/model/TextInputBoxSize;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/amazon/maps/engagement/model/FeedbackTextInputType;)V", "getInputSize", "()Lcom/amazon/maps/engagement/model/TextInputBoxSize;", "setInputSize", "(Lcom/amazon/maps/engagement/model/TextInputBoxSize;)V", "getQuestionText", "()Ljava/lang/String;", "getSetHint", "getMinLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxLength", "getAllowedPattern", "getInputType", "()Lcom/amazon/maps/engagement/model/FeedbackTextInputType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/amazon/maps/engagement/model/TextInputBoxSize;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/amazon/maps/engagement/model/FeedbackTextInputType;)Lcom/amazon/maps/engagement/model/TextInputConfig;", "equals", "", "other", "hashCode", "toString", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TextInputConfig {
    private final String allowedPattern;
    private TextInputBoxSize inputSize;
    private final FeedbackTextInputType inputType;
    private final Integer maxLength;
    private final Integer minLength;
    private final String questionText;
    private final String setHint;

    public TextInputConfig(TextInputBoxSize inputSize, String str, String str2, Integer num, Integer num2, String str3, FeedbackTextInputType inputType) {
        Intrinsics.checkNotNullParameter(inputSize, "inputSize");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        this.inputSize = inputSize;
        this.questionText = str;
        this.setHint = str2;
        this.minLength = num;
        this.maxLength = num2;
        this.allowedPattern = str3;
        this.inputType = inputType;
    }

    public /* synthetic */ TextInputConfig(TextInputBoxSize textInputBoxSize, String str, String str2, Integer num, Integer num2, String str3, FeedbackTextInputType feedbackTextInputType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textInputBoxSize, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? 50 : num2, (i2 & 32) != 0 ? null : str3, feedbackTextInputType);
    }

    public static /* synthetic */ TextInputConfig copy$default(TextInputConfig textInputConfig, TextInputBoxSize textInputBoxSize, String str, String str2, Integer num, Integer num2, String str3, FeedbackTextInputType feedbackTextInputType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInputBoxSize = textInputConfig.inputSize;
        }
        if ((i2 & 2) != 0) {
            str = textInputConfig.questionText;
        }
        if ((i2 & 4) != 0) {
            str2 = textInputConfig.setHint;
        }
        if ((i2 & 8) != 0) {
            num = textInputConfig.minLength;
        }
        if ((i2 & 16) != 0) {
            num2 = textInputConfig.maxLength;
        }
        if ((i2 & 32) != 0) {
            str3 = textInputConfig.allowedPattern;
        }
        if ((i2 & 64) != 0) {
            feedbackTextInputType = textInputConfig.inputType;
        }
        String str4 = str3;
        FeedbackTextInputType feedbackTextInputType2 = feedbackTextInputType;
        Integer num3 = num2;
        String str5 = str2;
        return textInputConfig.copy(textInputBoxSize, str, str5, num, num3, str4, feedbackTextInputType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInputBoxSize getInputSize() {
        return this.inputSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSetHint() {
        return this.setHint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMinLength() {
        return this.minLength;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getMaxLength() {
        return this.maxLength;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAllowedPattern() {
        return this.allowedPattern;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FeedbackTextInputType getInputType() {
        return this.inputType;
    }

    public final TextInputConfig copy(TextInputBoxSize inputSize, String questionText, String setHint, Integer minLength, Integer maxLength, String allowedPattern, FeedbackTextInputType inputType) {
        Intrinsics.checkNotNullParameter(inputSize, "inputSize");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        return new TextInputConfig(inputSize, questionText, setHint, minLength, maxLength, allowedPattern, inputType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInputConfig)) {
            return false;
        }
        TextInputConfig textInputConfig = (TextInputConfig) other;
        return this.inputSize == textInputConfig.inputSize && Intrinsics.areEqual(this.questionText, textInputConfig.questionText) && Intrinsics.areEqual(this.setHint, textInputConfig.setHint) && Intrinsics.areEqual(this.minLength, textInputConfig.minLength) && Intrinsics.areEqual(this.maxLength, textInputConfig.maxLength) && Intrinsics.areEqual(this.allowedPattern, textInputConfig.allowedPattern) && this.inputType == textInputConfig.inputType;
    }

    public final String getAllowedPattern() {
        return this.allowedPattern;
    }

    public final TextInputBoxSize getInputSize() {
        return this.inputSize;
    }

    public final FeedbackTextInputType getInputType() {
        return this.inputType;
    }

    public final Integer getMaxLength() {
        return this.maxLength;
    }

    public final Integer getMinLength() {
        return this.minLength;
    }

    public final String getQuestionText() {
        return this.questionText;
    }

    public final String getSetHint() {
        return this.setHint;
    }

    public int hashCode() {
        int iHashCode = this.inputSize.hashCode() * 31;
        String str = this.questionText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.setHint;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.minLength;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxLength;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.allowedPattern;
        return this.inputType.hashCode() + ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final void setInputSize(TextInputBoxSize textInputBoxSize) {
        Intrinsics.checkNotNullParameter(textInputBoxSize, "<set-?>");
        this.inputSize = textInputBoxSize;
    }

    public String toString() {
        TextInputBoxSize textInputBoxSize = this.inputSize;
        String str = this.questionText;
        String str2 = this.setHint;
        Integer num = this.minLength;
        Integer num2 = this.maxLength;
        String str3 = this.allowedPattern;
        FeedbackTextInputType feedbackTextInputType = this.inputType;
        StringBuilder sb = new StringBuilder("TextInputConfig(inputSize=");
        sb.append(textInputBoxSize);
        sb.append(", questionText=");
        sb.append(str);
        sb.append(", setHint=");
        FtsTableInfo$$ExternalSyntheticOutline0.m(num, str2, ", minLength=", ", maxLength=", sb);
        TransportImpl$$ExternalSyntheticLambda0.m(num2, ", allowedPattern=", str3, ", inputType=", sb);
        sb.append(feedbackTextInputType);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
