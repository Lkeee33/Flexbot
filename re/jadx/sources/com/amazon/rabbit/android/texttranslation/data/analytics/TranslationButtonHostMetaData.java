package com.amazon.rabbit.android.texttranslation.data.analytics;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostMetaData;", "", "hostScreenTag", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;", "hostEntityId", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId;", "<init>", "(Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId;)V", "getHostScreenTag", "()Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;", "getHostEntityId", "()Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TranslationButtonHostMetaData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TranslationButtonHostMetaData UNKNOWN = new TranslationButtonHostMetaData(TranslationButtonHostTag.NotAvailable.INSTANCE, TranslationButtonHostEntityId.NotAvailable.INSTANCE);
    private final TranslationButtonHostEntityId hostEntityId;
    private final TranslationButtonHostTag hostScreenTag;

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostMetaData$Companion;", "", "<init>", "()V", "UNKNOWN", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostMetaData;", "getUNKNOWN", "()Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostMetaData;", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TranslationButtonHostMetaData getUNKNOWN() {
            return TranslationButtonHostMetaData.UNKNOWN;
        }
    }

    public TranslationButtonHostMetaData(TranslationButtonHostTag hostScreenTag, TranslationButtonHostEntityId hostEntityId) {
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        Intrinsics.checkNotNullParameter(hostEntityId, "hostEntityId");
        this.hostScreenTag = hostScreenTag;
        this.hostEntityId = hostEntityId;
    }

    public static /* synthetic */ TranslationButtonHostMetaData copy$default(TranslationButtonHostMetaData translationButtonHostMetaData, TranslationButtonHostTag translationButtonHostTag, TranslationButtonHostEntityId translationButtonHostEntityId, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            translationButtonHostTag = translationButtonHostMetaData.hostScreenTag;
        }
        if ((i2 & 2) != 0) {
            translationButtonHostEntityId = translationButtonHostMetaData.hostEntityId;
        }
        return translationButtonHostMetaData.copy(translationButtonHostTag, translationButtonHostEntityId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TranslationButtonHostTag getHostScreenTag() {
        return this.hostScreenTag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TranslationButtonHostEntityId getHostEntityId() {
        return this.hostEntityId;
    }

    public final TranslationButtonHostMetaData copy(TranslationButtonHostTag hostScreenTag, TranslationButtonHostEntityId hostEntityId) {
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        Intrinsics.checkNotNullParameter(hostEntityId, "hostEntityId");
        return new TranslationButtonHostMetaData(hostScreenTag, hostEntityId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationButtonHostMetaData)) {
            return false;
        }
        TranslationButtonHostMetaData translationButtonHostMetaData = (TranslationButtonHostMetaData) other;
        return Intrinsics.areEqual(this.hostScreenTag, translationButtonHostMetaData.hostScreenTag) && Intrinsics.areEqual(this.hostEntityId, translationButtonHostMetaData.hostEntityId);
    }

    public final TranslationButtonHostEntityId getHostEntityId() {
        return this.hostEntityId;
    }

    public final TranslationButtonHostTag getHostScreenTag() {
        return this.hostScreenTag;
    }

    public int hashCode() {
        return this.hostEntityId.hashCode() + (this.hostScreenTag.hashCode() * 31);
    }

    public String toString() {
        return "TranslationButtonHostMetaData(hostScreenTag=" + this.hostScreenTag + ", hostEntityId=" + this.hostEntityId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
