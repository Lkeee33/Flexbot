package com.amazon.rabbit.android.texttranslation.business.model.message;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslateTextMessageHeader.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/message/TranslateTextMessageHeader;", "", "version", "", "<init>", "(Ljava/lang/String;)V", "getVersion$RabbitAndroidTextTranslation_ProdRelease", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidTextTranslation_ProdRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TranslateTextMessageHeader {
    private final String version;

    /* JADX WARN: Multi-variable type inference failed */
    public TranslateTextMessageHeader() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public TranslateTextMessageHeader(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.version = version;
    }

    public /* synthetic */ TranslateTextMessageHeader(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "1.0" : str);
    }

    public static /* synthetic */ TranslateTextMessageHeader copy$default(TranslateTextMessageHeader translateTextMessageHeader, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = translateTextMessageHeader.version;
        }
        return translateTextMessageHeader.copy(str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidTextTranslation_ProdRelease, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final TranslateTextMessageHeader copy(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new TranslateTextMessageHeader(version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TranslateTextMessageHeader) && Intrinsics.areEqual(this.version, ((TranslateTextMessageHeader) other).version);
    }

    public final String getVersion$RabbitAndroidTextTranslation_ProdRelease() {
        return this.version;
    }

    public int hashCode() {
        return this.version.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("TranslateTextMessageHeader(version=", this.version, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
