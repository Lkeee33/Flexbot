package com.amazon.rabbit.android.texttranslation.business.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: TranslateTextResponse.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0005\u001a\u00020\u000fJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0006HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/TranslateTextResponse;", "", "translateResponse", "", "Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationResult;", "requestedAt", "", "processedAt", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getTranslateResponse", "()Ljava/util/List;", "getRequestedAt", "()Ljava/lang/String;", "getProcessedAt", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TranslateTextResponse {
    private final String processedAt;
    private final String requestedAt;

    @SerializedName("translations")
    private final List<TranslationResult> translateResponse;

    /* JADX WARN: Multi-variable type inference failed */
    public TranslateTextResponse(List<? extends TranslationResult> translateResponse, String requestedAt, String processedAt) {
        Intrinsics.checkNotNullParameter(translateResponse, "translateResponse");
        Intrinsics.checkNotNullParameter(requestedAt, "requestedAt");
        Intrinsics.checkNotNullParameter(processedAt, "processedAt");
        this.translateResponse = translateResponse;
        this.requestedAt = requestedAt;
        this.processedAt = processedAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TranslateTextResponse copy$default(TranslateTextResponse translateTextResponse, List list, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = translateTextResponse.translateResponse;
        }
        if ((i2 & 2) != 0) {
            str = translateTextResponse.requestedAt;
        }
        if ((i2 & 4) != 0) {
            str2 = translateTextResponse.processedAt;
        }
        return translateTextResponse.copy(list, str, str2);
    }

    public final List<TranslationResult> component1() {
        return this.translateResponse;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestedAt() {
        return this.requestedAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProcessedAt() {
        return this.processedAt;
    }

    public final TranslateTextResponse copy(List<? extends TranslationResult> translateResponse, String requestedAt, String processedAt) {
        Intrinsics.checkNotNullParameter(translateResponse, "translateResponse");
        Intrinsics.checkNotNullParameter(requestedAt, "requestedAt");
        Intrinsics.checkNotNullParameter(processedAt, "processedAt");
        return new TranslateTextResponse(translateResponse, requestedAt, processedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslateTextResponse)) {
            return false;
        }
        TranslateTextResponse translateTextResponse = (TranslateTextResponse) other;
        return Intrinsics.areEqual(this.translateResponse, translateTextResponse.translateResponse) && Intrinsics.areEqual(this.requestedAt, translateTextResponse.requestedAt) && Intrinsics.areEqual(this.processedAt, translateTextResponse.processedAt);
    }

    public final String getProcessedAt() {
        return this.processedAt;
    }

    public final String getRequestedAt() {
        return this.requestedAt;
    }

    public final List<TranslationResult> getTranslateResponse() {
        return this.translateResponse;
    }

    public int hashCode() {
        return this.processedAt.hashCode() + c$$ExternalSyntheticOutline0.m(this.translateResponse.hashCode() * 31, 31, this.requestedAt);
    }

    public final long requestedAt() {
        return Long.parseLong(this.requestedAt);
    }

    public String toString() {
        List<TranslationResult> list = this.translateResponse;
        String str = this.requestedAt;
        return G$$ExternalSyntheticOutline0.m(DeviceSetting$Builder$$ExternalSyntheticOutline0.m("TranslateTextResponse(translateResponse=", ", requestedAt=", str, ", processedAt=", list), this.processedAt, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
