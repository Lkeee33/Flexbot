package com.amazon.rabbit.android.texttranslation.business.model;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.texttranslation.data.analytics.TextTranslationClientMetrics;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CachedTranslateResult.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010!\u001a\u00020\fHÆ\u0003JX\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001a¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/CachedTranslateResult;", "", "id", "", "rawText", TextTranslationClientMetrics.NOTE_DISPLAY_TYPE_TRANSLATED, "status", "Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationResultStatus;", "createdAt", "", "completedAt", "isFirstReadTracked", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationResultStatus;JLjava/lang/Long;Z)V", "getId", "()Ljava/lang/String;", "getRawText", "getTranslated", "getStatus", "()Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationResultStatus;", "getCreatedAt", "()J", "getCompletedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/texttranslation/business/model/TranslationResultStatus;JLjava/lang/Long;Z)Lcom/amazon/rabbit/android/texttranslation/business/model/CachedTranslateResult;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CachedTranslateResult {
    private final Long completedAt;
    private final long createdAt;
    private final String id;
    private final boolean isFirstReadTracked;
    private final String rawText;
    private final TranslationResultStatus status;
    private final String translated;

    public CachedTranslateResult(String id, String rawText, String str, TranslationResultStatus status, long j2, Long l2, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.rawText = rawText;
        this.translated = str;
        this.status = status;
        this.createdAt = j2;
        this.completedAt = l2;
        this.isFirstReadTracked = z2;
    }

    public static /* synthetic */ CachedTranslateResult copy$default(CachedTranslateResult cachedTranslateResult, String str, String str2, String str3, TranslationResultStatus translationResultStatus, long j2, Long l2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cachedTranslateResult.id;
        }
        if ((i2 & 2) != 0) {
            str2 = cachedTranslateResult.rawText;
        }
        if ((i2 & 4) != 0) {
            str3 = cachedTranslateResult.translated;
        }
        if ((i2 & 8) != 0) {
            translationResultStatus = cachedTranslateResult.status;
        }
        if ((i2 & 16) != 0) {
            j2 = cachedTranslateResult.createdAt;
        }
        if ((i2 & 32) != 0) {
            l2 = cachedTranslateResult.completedAt;
        }
        if ((i2 & 64) != 0) {
            z2 = cachedTranslateResult.isFirstReadTracked;
        }
        long j3 = j2;
        String str4 = str3;
        TranslationResultStatus translationResultStatus2 = translationResultStatus;
        return cachedTranslateResult.copy(str, str2, str4, translationResultStatus2, j3, l2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRawText() {
        return this.rawText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTranslated() {
        return this.translated;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TranslationResultStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getCompletedAt() {
        return this.completedAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsFirstReadTracked() {
        return this.isFirstReadTracked;
    }

    public final CachedTranslateResult copy(String id, String rawText, String translated, TranslationResultStatus status, long createdAt, Long completedAt, boolean isFirstReadTracked) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        Intrinsics.checkNotNullParameter(status, "status");
        return new CachedTranslateResult(id, rawText, translated, status, createdAt, completedAt, isFirstReadTracked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedTranslateResult)) {
            return false;
        }
        CachedTranslateResult cachedTranslateResult = (CachedTranslateResult) other;
        return Intrinsics.areEqual(this.id, cachedTranslateResult.id) && Intrinsics.areEqual(this.rawText, cachedTranslateResult.rawText) && Intrinsics.areEqual(this.translated, cachedTranslateResult.translated) && this.status == cachedTranslateResult.status && this.createdAt == cachedTranslateResult.createdAt && Intrinsics.areEqual(this.completedAt, cachedTranslateResult.completedAt) && this.isFirstReadTracked == cachedTranslateResult.isFirstReadTracked;
    }

    public final Long getCompletedAt() {
        return this.completedAt;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRawText() {
        return this.rawText;
    }

    public final TranslationResultStatus getStatus() {
        return this.status;
    }

    public final String getTranslated() {
        return this.translated;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.rawText);
        String str = this.translated;
        int iM2 = F$$ExternalSyntheticOutline1.m((this.status.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.createdAt);
        Long l2 = this.completedAt;
        return Boolean.hashCode(this.isFirstReadTracked) + ((iM2 + (l2 != null ? l2.hashCode() : 0)) * 31);
    }

    public final boolean isFirstReadTracked() {
        return this.isFirstReadTracked;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.rawText;
        String str3 = this.translated;
        TranslationResultStatus translationResultStatus = this.status;
        long j2 = this.createdAt;
        Long l2 = this.completedAt;
        boolean z2 = this.isFirstReadTracked;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CachedTranslateResult(id=", str, ", rawText=", str2, ", translated=");
        sbM.append(str3);
        sbM.append(", status=");
        sbM.append(translationResultStatus);
        sbM.append(", createdAt=");
        sbM.append(j2);
        sbM.append(", completedAt=");
        sbM.append(l2);
        sbM.append(", isFirstReadTracked=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
