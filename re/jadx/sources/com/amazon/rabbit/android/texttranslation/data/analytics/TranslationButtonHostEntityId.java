package com.amazon.rabbit.android.texttranslation.data.analytics;

import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "NotAvailable", "SubStopKey", "StopKey", "BuildingId", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId$BuildingId;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId$NotAvailable;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId$StopKey;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId$SubStopKey;", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TranslationButtonHostEntityId {
    private final String name;

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId$BuildingId;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId;", HandleDeliveryExceptionTask.KEY_BUILDING_ID, "", "<init>", "(Ljava/lang/String;)V", "getBuildingId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BuildingId extends TranslationButtonHostEntityId {
        private final String buildingId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BuildingId(String buildingId) {
            super(buildingId, null);
            Intrinsics.checkNotNullParameter(buildingId, "buildingId");
            this.buildingId = buildingId;
        }

        public static /* synthetic */ BuildingId copy$default(BuildingId buildingId, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = buildingId.buildingId;
            }
            return buildingId.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBuildingId() {
            return this.buildingId;
        }

        public final BuildingId copy(String buildingId) {
            Intrinsics.checkNotNullParameter(buildingId, "buildingId");
            return new BuildingId(buildingId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BuildingId) && Intrinsics.areEqual(this.buildingId, ((BuildingId) other).buildingId);
        }

        public final String getBuildingId() {
            return this.buildingId;
        }

        public int hashCode() {
            return this.buildingId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BuildingId(buildingId=", this.buildingId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId$NotAvailable;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId;", "<init>", "()V", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NotAvailable extends TranslationButtonHostEntityId {
        public static final NotAvailable INSTANCE = new NotAvailable();

        private NotAvailable() {
            super("Unknown", null);
        }
    }

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId$StopKey;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId;", "stopId", "", "<init>", "(Ljava/lang/String;)V", "getStopId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StopKey extends TranslationButtonHostEntityId {
        private final String stopId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopKey(String stopId) {
            super(stopId, null);
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            this.stopId = stopId;
        }

        public static /* synthetic */ StopKey copy$default(StopKey stopKey, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stopKey.stopId;
            }
            return stopKey.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final StopKey copy(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            return new StopKey(stopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StopKey) && Intrinsics.areEqual(this.stopId, ((StopKey) other).stopId);
        }

        public final String getStopId() {
            return this.stopId;
        }

        public int hashCode() {
            return this.stopId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StopKey(stopId=", this.stopId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: TranslationButtonHostMetaData.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId$SubStopKey;", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostEntityId;", "subStopId", "", "<init>", "(Ljava/lang/String;)V", "getSubStopId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubStopKey extends TranslationButtonHostEntityId {
        private final String subStopId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubStopKey(String subStopId) {
            super(subStopId, null);
            Intrinsics.checkNotNullParameter(subStopId, "subStopId");
            this.subStopId = subStopId;
        }

        public static /* synthetic */ SubStopKey copy$default(SubStopKey subStopKey, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = subStopKey.subStopId;
            }
            return subStopKey.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubStopId() {
            return this.subStopId;
        }

        public final SubStopKey copy(String subStopId) {
            Intrinsics.checkNotNullParameter(subStopId, "subStopId");
            return new SubStopKey(subStopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubStopKey) && Intrinsics.areEqual(this.subStopId, ((SubStopKey) other).subStopId);
        }

        public final String getSubStopId() {
            return this.subStopId;
        }

        public int hashCode() {
            return this.subStopId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SubStopKey(subStopId=", this.subStopId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private TranslationButtonHostEntityId(String str) {
        this.name = str;
    }

    public /* synthetic */ TranslationButtonHostEntityId(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getName() {
        return this.name;
    }
}
