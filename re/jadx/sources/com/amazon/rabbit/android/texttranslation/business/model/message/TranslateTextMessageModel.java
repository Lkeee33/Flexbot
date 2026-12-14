package com.amazon.rabbit.android.texttranslation.business.model.message;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslateTextMessageModel.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessageModel;", "", "header", "Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessageHeader;", "payload", "Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessagePayload;", "<init>", "(Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessageHeader;Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessagePayload;)V", "getHeader", "()Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessageHeader;", "getPayload", "()Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessagePayload;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TranslateTextMessageModel {
    private final TranslateTextMessageHeader header;
    private final TranslateTextMessagePayload payload;

    public TranslateTextMessageModel(TranslateTextMessageHeader header, TranslateTextMessagePayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.header = header;
        this.payload = payload;
    }

    public /* synthetic */ TranslateTextMessageModel(TranslateTextMessageHeader translateTextMessageHeader, TranslateTextMessagePayload translateTextMessagePayload, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new TranslateTextMessageHeader(null, 1, null) : translateTextMessageHeader, translateTextMessagePayload);
    }

    public static /* synthetic */ TranslateTextMessageModel copy$default(TranslateTextMessageModel translateTextMessageModel, TranslateTextMessageHeader translateTextMessageHeader, TranslateTextMessagePayload translateTextMessagePayload, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            translateTextMessageHeader = translateTextMessageModel.header;
        }
        if ((i2 & 2) != 0) {
            translateTextMessagePayload = translateTextMessageModel.payload;
        }
        return translateTextMessageModel.copy(translateTextMessageHeader, translateTextMessagePayload);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TranslateTextMessageHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TranslateTextMessagePayload getPayload() {
        return this.payload;
    }

    public final TranslateTextMessageModel copy(TranslateTextMessageHeader header, TranslateTextMessagePayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new TranslateTextMessageModel(header, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslateTextMessageModel)) {
            return false;
        }
        TranslateTextMessageModel translateTextMessageModel = (TranslateTextMessageModel) other;
        return Intrinsics.areEqual(this.header, translateTextMessageModel.header) && Intrinsics.areEqual(this.payload, translateTextMessageModel.payload);
    }

    public final TranslateTextMessageHeader getHeader() {
        return this.header;
    }

    public final TranslateTextMessagePayload getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return this.payload.hashCode() + (this.header.hashCode() * 31);
    }

    public String toString() {
        return "TranslateTextMessageModel(header=" + this.header + ", payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
