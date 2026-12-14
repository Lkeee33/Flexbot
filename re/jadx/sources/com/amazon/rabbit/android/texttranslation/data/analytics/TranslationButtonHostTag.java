package com.amazon.rabbit.android.texttranslation.data.analytics;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "NotAvailable", "SecureDeliveryProximityCheckView", "SecureDeliveryStepView", "NotesSectionHost", "BuildingNotesSectionHost", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$BuildingNotesSectionHost;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$NotAvailable;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$NotesSectionHost;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$SecureDeliveryProximityCheckView;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$SecureDeliveryStepView;", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TranslationButtonHostTag {
    private final String name;

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$BuildingNotesSectionHost;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;", "screenTag", "", "<init>", "(Ljava/lang/String;)V", "getScreenTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BuildingNotesSectionHost extends TranslationButtonHostTag {
        private final String screenTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BuildingNotesSectionHost(String screenTag) {
            super(screenTag, null);
            Intrinsics.checkNotNullParameter(screenTag, "screenTag");
            this.screenTag = screenTag;
        }

        public static /* synthetic */ BuildingNotesSectionHost copy$default(BuildingNotesSectionHost buildingNotesSectionHost, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = buildingNotesSectionHost.screenTag;
            }
            return buildingNotesSectionHost.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenTag() {
            return this.screenTag;
        }

        public final BuildingNotesSectionHost copy(String screenTag) {
            Intrinsics.checkNotNullParameter(screenTag, "screenTag");
            return new BuildingNotesSectionHost(screenTag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BuildingNotesSectionHost) && Intrinsics.areEqual(this.screenTag, ((BuildingNotesSectionHost) other).screenTag);
        }

        public final String getScreenTag() {
            return this.screenTag;
        }

        public int hashCode() {
            return this.screenTag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BuildingNotesSectionHost(screenTag=", this.screenTag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$NotAvailable;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;", "<init>", "()V", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NotAvailable extends TranslationButtonHostTag {
        public static final NotAvailable INSTANCE = new NotAvailable();

        private NotAvailable() {
            super("Unknown", null);
        }
    }

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$NotesSectionHost;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;", "screenTag", "", "<init>", "(Ljava/lang/String;)V", "getScreenTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotesSectionHost extends TranslationButtonHostTag {
        private final String screenTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotesSectionHost(String screenTag) {
            super(screenTag, null);
            Intrinsics.checkNotNullParameter(screenTag, "screenTag");
            this.screenTag = screenTag;
        }

        public static /* synthetic */ NotesSectionHost copy$default(NotesSectionHost notesSectionHost, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = notesSectionHost.screenTag;
            }
            return notesSectionHost.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenTag() {
            return this.screenTag;
        }

        public final NotesSectionHost copy(String screenTag) {
            Intrinsics.checkNotNullParameter(screenTag, "screenTag");
            return new NotesSectionHost(screenTag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotesSectionHost) && Intrinsics.areEqual(this.screenTag, ((NotesSectionHost) other).screenTag);
        }

        public final String getScreenTag() {
            return this.screenTag;
        }

        public int hashCode() {
            return this.screenTag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("NotesSectionHost(screenTag=", this.screenTag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$SecureDeliveryProximityCheckView;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;", "<init>", "()V", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecureDeliveryProximityCheckView extends TranslationButtonHostTag {
        public static final SecureDeliveryProximityCheckView INSTANCE = new SecureDeliveryProximityCheckView();

        private SecureDeliveryProximityCheckView() {
            super("SecureDeliveryProximityCheckView", null);
        }
    }

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag$SecureDeliveryStepView;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostTag;", "<init>", "()V", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecureDeliveryStepView extends TranslationButtonHostTag {
        public static final SecureDeliveryStepView INSTANCE = new SecureDeliveryStepView();

        private SecureDeliveryStepView() {
            super("SecureDeliveryStepView", null);
        }
    }

    private TranslationButtonHostTag(String str) {
        this.name = str;
    }

    public /* synthetic */ TranslationButtonHostTag(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getName() {
        return this.name;
    }
}
