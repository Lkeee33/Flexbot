package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto;

import a.C0742g$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.dvic.common.metrics.RabbitEventMetrics;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakePhotoContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u000e\u000fR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData;", "", "photoId", "Ljava/util/UUID;", "getPhotoId", "()Ljava/util/UUID;", "setPhotoId", "(Ljava/util/UUID;)V", MetricsConstants.DESCRIPTION, "", "getDescription", "()Ljava/lang/String;", "locationId", "getLocationId", "CheckListItemPhoto", RabbitEventMetrics.PHOTO_TYPE_PROTOCOL, "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData$CheckListItemPhoto;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData$ProtocolPhoto;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoData {

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData$CheckListItemPhoto;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData;", "photoId", "Ljava/util/UUID;", MetricsConstants.DESCRIPTION, "", "locationId", "categoryId", "checklistItemId", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhotoId", "()Ljava/util/UUID;", "setPhotoId", "(Ljava/util/UUID;)V", "getDescription", "()Ljava/lang/String;", "getLocationId", "getCategoryId", "getChecklistItemId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckListItemPhoto implements PhotoData {
        public static final int $stable = 8;
        private final String categoryId;
        private final String checklistItemId;
        private final String description;
        private final String locationId;
        private UUID photoId;

        public CheckListItemPhoto(UUID uuid, String description, String locationId, String categoryId, String checklistItemId) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(locationId, "locationId");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
            this.photoId = uuid;
            this.description = description;
            this.locationId = locationId;
            this.categoryId = categoryId;
            this.checklistItemId = checklistItemId;
        }

        public static /* synthetic */ CheckListItemPhoto copy$default(CheckListItemPhoto checkListItemPhoto, UUID uuid, String str, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uuid = checkListItemPhoto.photoId;
            }
            if ((i2 & 2) != 0) {
                str = checkListItemPhoto.description;
            }
            if ((i2 & 4) != 0) {
                str2 = checkListItemPhoto.locationId;
            }
            if ((i2 & 8) != 0) {
                str3 = checkListItemPhoto.categoryId;
            }
            if ((i2 & 16) != 0) {
                str4 = checkListItemPhoto.checklistItemId;
            }
            String str5 = str4;
            String str6 = str2;
            return checkListItemPhoto.copy(uuid, str, str6, str3, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UUID getPhotoId() {
            return this.photoId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLocationId() {
            return this.locationId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getChecklistItemId() {
            return this.checklistItemId;
        }

        public final CheckListItemPhoto copy(UUID photoId, String description, String locationId, String categoryId, String checklistItemId) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(locationId, "locationId");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
            return new CheckListItemPhoto(photoId, description, locationId, categoryId, checklistItemId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckListItemPhoto)) {
                return false;
            }
            CheckListItemPhoto checkListItemPhoto = (CheckListItemPhoto) other;
            return Intrinsics.areEqual(this.photoId, checkListItemPhoto.photoId) && Intrinsics.areEqual(this.description, checkListItemPhoto.description) && Intrinsics.areEqual(this.locationId, checkListItemPhoto.locationId) && Intrinsics.areEqual(this.categoryId, checkListItemPhoto.categoryId) && Intrinsics.areEqual(this.checklistItemId, checkListItemPhoto.checklistItemId);
        }

        public final String getCategoryId() {
            return this.categoryId;
        }

        public final String getChecklistItemId() {
            return this.checklistItemId;
        }

        @Override // com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.PhotoData
        public String getDescription() {
            return this.description;
        }

        @Override // com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.PhotoData
        public String getLocationId() {
            return this.locationId;
        }

        @Override // com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.PhotoData
        public UUID getPhotoId() {
            return this.photoId;
        }

        public int hashCode() {
            UUID uuid = this.photoId;
            return this.checklistItemId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((uuid == null ? 0 : uuid.hashCode()) * 31, 31, this.description), 31, this.locationId), 31, this.categoryId);
        }

        @Override // com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.PhotoData
        public void setPhotoId(UUID uuid) {
            this.photoId = uuid;
        }

        public String toString() {
            UUID uuid = this.photoId;
            String str = this.description;
            String str2 = this.locationId;
            String str3 = this.categoryId;
            String str4 = this.checklistItemId;
            StringBuilder sb = new StringBuilder("CheckListItemPhoto(photoId=");
            sb.append(uuid);
            sb.append(", description=");
            sb.append(str);
            sb.append(", locationId=");
            MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", categoryId=", str3, ", checklistItemId=");
            return G$$ExternalSyntheticOutline0.m(sb, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData$ProtocolPhoto;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData;", "photoId", "Ljava/util/UUID;", MetricsConstants.DESCRIPTION, "", "locationId", "id", "<init>", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhotoId", "()Ljava/util/UUID;", "setPhotoId", "(Ljava/util/UUID;)V", "getDescription", "()Ljava/lang/String;", "getLocationId", "getId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProtocolPhoto implements PhotoData {
        public static final int $stable = 8;
        private final String description;
        private final String id;
        private final String locationId;
        private UUID photoId;

        public ProtocolPhoto(UUID uuid, String description, String locationId, String id) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(locationId, "locationId");
            Intrinsics.checkNotNullParameter(id, "id");
            this.photoId = uuid;
            this.description = description;
            this.locationId = locationId;
            this.id = id;
        }

        public static /* synthetic */ ProtocolPhoto copy$default(ProtocolPhoto protocolPhoto, UUID uuid, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uuid = protocolPhoto.photoId;
            }
            if ((i2 & 2) != 0) {
                str = protocolPhoto.description;
            }
            if ((i2 & 4) != 0) {
                str2 = protocolPhoto.locationId;
            }
            if ((i2 & 8) != 0) {
                str3 = protocolPhoto.id;
            }
            return protocolPhoto.copy(uuid, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UUID getPhotoId() {
            return this.photoId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLocationId() {
            return this.locationId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final ProtocolPhoto copy(UUID photoId, String description, String locationId, String id) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(locationId, "locationId");
            Intrinsics.checkNotNullParameter(id, "id");
            return new ProtocolPhoto(photoId, description, locationId, id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProtocolPhoto)) {
                return false;
            }
            ProtocolPhoto protocolPhoto = (ProtocolPhoto) other;
            return Intrinsics.areEqual(this.photoId, protocolPhoto.photoId) && Intrinsics.areEqual(this.description, protocolPhoto.description) && Intrinsics.areEqual(this.locationId, protocolPhoto.locationId) && Intrinsics.areEqual(this.id, protocolPhoto.id);
        }

        @Override // com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.PhotoData
        public String getDescription() {
            return this.description;
        }

        public final String getId() {
            return this.id;
        }

        @Override // com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.PhotoData
        public String getLocationId() {
            return this.locationId;
        }

        @Override // com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.PhotoData
        public UUID getPhotoId() {
            return this.photoId;
        }

        public int hashCode() {
            UUID uuid = this.photoId;
            return this.id.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((uuid == null ? 0 : uuid.hashCode()) * 31, 31, this.description), 31, this.locationId);
        }

        @Override // com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.PhotoData
        public void setPhotoId(UUID uuid) {
            this.photoId = uuid;
        }

        public String toString() {
            UUID uuid = this.photoId;
            String str = this.description;
            String str2 = this.locationId;
            String str3 = this.id;
            StringBuilder sb = new StringBuilder("ProtocolPhoto(photoId=");
            sb.append(uuid);
            sb.append(", description=");
            sb.append(str);
            sb.append(", locationId=");
            return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", id=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    String getDescription();

    String getLocationId();

    UUID getPhotoId();

    void setPhotoId(UUID uuid);
}
