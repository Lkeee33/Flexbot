package com.amazon.rabbit.android.texttranslation.business.model.message;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.texttranslation.business.model.TranslateTextRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslateTextMessagePayload.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessagePayload;", "", "requestedAt", "", "translateRequest", "", "Lcom/amazon/rabbit/android/texttranslation/business/model/TranslateTextRequest;", "<init>", "(JLjava/util/List;)V", "getRequestedAt", "()J", "getTranslateRequest", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TranslateTextMessagePayload {
    private final long requestedAt;
    private final List<TranslateTextRequest> translateRequest;

    public TranslateTextMessagePayload(long j2, List<TranslateTextRequest> translateRequest) {
        Intrinsics.checkNotNullParameter(translateRequest, "translateRequest");
        this.requestedAt = j2;
        this.translateRequest = translateRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TranslateTextMessagePayload copy$default(TranslateTextMessagePayload translateTextMessagePayload, long j2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = translateTextMessagePayload.requestedAt;
        }
        if ((i2 & 2) != 0) {
            list = translateTextMessagePayload.translateRequest;
        }
        return translateTextMessagePayload.copy(j2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRequestedAt() {
        return this.requestedAt;
    }

    public final List<TranslateTextRequest> component2() {
        return this.translateRequest;
    }

    public final TranslateTextMessagePayload copy(long requestedAt, List<TranslateTextRequest> translateRequest) {
        Intrinsics.checkNotNullParameter(translateRequest, "translateRequest");
        return new TranslateTextMessagePayload(requestedAt, translateRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslateTextMessagePayload)) {
            return false;
        }
        TranslateTextMessagePayload translateTextMessagePayload = (TranslateTextMessagePayload) other;
        return this.requestedAt == translateTextMessagePayload.requestedAt && Intrinsics.areEqual(this.translateRequest, translateTextMessagePayload.translateRequest);
    }

    public final long getRequestedAt() {
        return this.requestedAt;
    }

    public final List<TranslateTextRequest> getTranslateRequest() {
        return this.translateRequest;
    }

    public int hashCode() {
        return this.translateRequest.hashCode() + (Long.hashCode(this.requestedAt) * 31);
    }

    public String toString() {
        return "TranslateTextMessagePayload(requestedAt=" + this.requestedAt + ", translateRequest=" + this.translateRequest + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
