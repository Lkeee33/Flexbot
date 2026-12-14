package com.amazon.rabbit.android.texttranslation.business.model;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UITranslationStatus.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/UITranslationStatus;", "", "<init>", "()V", "NotAvailable", "Translated", "Lcom/amazon/rabbit/android/texttranslation/business/model/UITranslationStatus$NotAvailable;", "Lcom/amazon/rabbit/android/texttranslation/business/model/UITranslationStatus$Translated;", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UITranslationStatus {

    /* JADX INFO: compiled from: UITranslationStatus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/UITranslationStatus$NotAvailable;", "Lcom/amazon/rabbit/android/texttranslation/business/model/UITranslationStatus;", "<init>", "()V", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NotAvailable extends UITranslationStatus {
        public static final NotAvailable INSTANCE = new NotAvailable();

        private NotAvailable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UITranslationStatus.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/model/UITranslationStatus$Translated;", "Lcom/amazon/rabbit/android/texttranslation/business/model/UITranslationStatus;", "rawText", "", "translatedText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRawText", "()Ljava/lang/String;", "getTranslatedText", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Translated extends UITranslationStatus {
        private final String rawText;
        private final String translatedText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Translated(String rawText, String translatedText) {
            super(null);
            Intrinsics.checkNotNullParameter(rawText, "rawText");
            Intrinsics.checkNotNullParameter(translatedText, "translatedText");
            this.rawText = rawText;
            this.translatedText = translatedText;
        }

        public static /* synthetic */ Translated copy$default(Translated translated, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = translated.rawText;
            }
            if ((i2 & 2) != 0) {
                str2 = translated.translatedText;
            }
            return translated.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRawText() {
            return this.rawText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTranslatedText() {
            return this.translatedText;
        }

        public final Translated copy(String rawText, String translatedText) {
            Intrinsics.checkNotNullParameter(rawText, "rawText");
            Intrinsics.checkNotNullParameter(translatedText, "translatedText");
            return new Translated(rawText, translatedText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Translated)) {
                return false;
            }
            Translated translated = (Translated) other;
            return Intrinsics.areEqual(this.rawText, translated.rawText) && Intrinsics.areEqual(this.translatedText, translated.translatedText);
        }

        public final String getRawText() {
            return this.rawText;
        }

        public final String getTranslatedText() {
            return this.translatedText;
        }

        public int hashCode() {
            return this.translatedText.hashCode() + (this.rawText.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Translated(rawText=", this.rawText, ", translatedText=", this.translatedText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private UITranslationStatus() {
    }

    public /* synthetic */ UITranslationStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
