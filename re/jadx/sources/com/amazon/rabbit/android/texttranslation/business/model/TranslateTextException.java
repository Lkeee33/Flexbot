package com.amazon.rabbit.android.texttranslation.business.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: TranslatedText.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/TranslateTextException;", "", "errorMessage", "", "errorType", "Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationErrorType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationErrorType;)V", "getErrorMessage", "()Ljava/lang/String;", "getErrorType", "()Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationErrorType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TranslateTextException {
    private final String errorMessage;

    @SerializedName("errorCode")
    private final TranslationErrorType errorType;

    public TranslateTextException(String errorMessage, TranslationErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.errorMessage = errorMessage;
        this.errorType = errorType;
    }

    public static /* synthetic */ TranslateTextException copy$default(TranslateTextException translateTextException, String str, TranslationErrorType translationErrorType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = translateTextException.errorMessage;
        }
        if ((i2 & 2) != 0) {
            translationErrorType = translateTextException.errorType;
        }
        return translateTextException.copy(str, translationErrorType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TranslationErrorType getErrorType() {
        return this.errorType;
    }

    public final TranslateTextException copy(String errorMessage, TranslationErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        return new TranslateTextException(errorMessage, errorType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslateTextException)) {
            return false;
        }
        TranslateTextException translateTextException = (TranslateTextException) other;
        return Intrinsics.areEqual(this.errorMessage, translateTextException.errorMessage) && this.errorType == translateTextException.errorType;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final TranslationErrorType getErrorType() {
        return this.errorType;
    }

    public int hashCode() {
        return this.errorType.hashCode() + (this.errorMessage.hashCode() * 31);
    }

    public String toString() {
        return "TranslateTextException(errorMessage=" + this.errorMessage + ", errorType=" + this.errorType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
