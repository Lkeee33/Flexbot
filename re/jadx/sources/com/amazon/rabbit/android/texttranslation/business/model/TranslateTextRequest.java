package com.amazon.rabbit.android.texttranslation.business.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslateTextRequest.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/TranslateTextRequest;", "", "rawText", "", "requestMetadata", "Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationRequestMetaData;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationRequestMetaData;)V", "getRawText", "()Ljava/lang/String;", "getRequestMetadata", "()Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationRequestMetaData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TranslateTextRequest {
    private final String rawText;
    private final TranslationRequestMetaData requestMetadata;

    public TranslateTextRequest(String rawText, TranslationRequestMetaData requestMetadata) {
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        this.rawText = rawText;
        this.requestMetadata = requestMetadata;
    }

    public static /* synthetic */ TranslateTextRequest copy$default(TranslateTextRequest translateTextRequest, String str, TranslationRequestMetaData translationRequestMetaData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = translateTextRequest.rawText;
        }
        if ((i2 & 2) != 0) {
            translationRequestMetaData = translateTextRequest.requestMetadata;
        }
        return translateTextRequest.copy(str, translationRequestMetaData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRawText() {
        return this.rawText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TranslationRequestMetaData getRequestMetadata() {
        return this.requestMetadata;
    }

    public final TranslateTextRequest copy(String rawText, TranslationRequestMetaData requestMetadata) {
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        return new TranslateTextRequest(rawText, requestMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslateTextRequest)) {
            return false;
        }
        TranslateTextRequest translateTextRequest = (TranslateTextRequest) other;
        return Intrinsics.areEqual(this.rawText, translateTextRequest.rawText) && Intrinsics.areEqual(this.requestMetadata, translateTextRequest.requestMetadata);
    }

    public final String getRawText() {
        return this.rawText;
    }

    public final TranslationRequestMetaData getRequestMetadata() {
        return this.requestMetadata;
    }

    public int hashCode() {
        return this.requestMetadata.hashCode() + (this.rawText.hashCode() * 31);
    }

    public String toString() {
        return "TranslateTextRequest(rawText=" + this.rawText + ", requestMetadata=" + this.requestMetadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
