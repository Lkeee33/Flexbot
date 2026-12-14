package com.amazon.rabbit.android.data.model;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichmentsDataTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "MAILROOM_PHOTO", "STREETVIEW_PHOTO", "ENTRANCE_PHOTO", "PARKING_PHOTO", "FRONTDESK_PHOTO", "LOCKER_PHOTO", "MGMTOFFICE_PHOTO", "FRONTDOOR_PHOTO", "DELIVERYHINT_PHOTO", "LOADINGDOCK_PHOTO", "OTHERDELIVERYLOCATION_PHOTO", "MAP_PHOTO", "HISTORICAL_DELIVERY_PHOTO", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PhotoAttributeType {
    MAILROOM_PHOTO("MAILROOM_PHOTO"),
    STREETVIEW_PHOTO("STREETVIEW_PHOTO"),
    ENTRANCE_PHOTO("BUILDING_PHOTO"),
    PARKING_PHOTO("PARKING_PHOTO"),
    FRONTDESK_PHOTO("FRONTDESK_PHOTO"),
    LOCKER_PHOTO("LOCKER_PHOTO"),
    MGMTOFFICE_PHOTO("MGMTOFFICE_PHOTO"),
    FRONTDOOR_PHOTO("FRONTDOOR_PHOTO"),
    DELIVERYHINT_PHOTO("DELIVERYHINT_PHOTO"),
    LOADINGDOCK_PHOTO("LOADINGDOCK_PHOTO"),
    OTHERDELIVERYLOCATION_PHOTO("OTHERDELIVERYLOCATION_PHOTO"),
    MAP_PHOTO("MAP_PHOTO"),
    HISTORICAL_DELIVERY_PHOTO("HISTORICAL_DELIVERY_PHOTO");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> BUILDING_IMAGE_TYPES = SetsKt__SetsKt.setOf((Object[]) new String[]{"PARKING_PHOTO", "STREETVIEW_PHOTO", "BUILDING_PHOTO", "MAP_PHOTO", "FRONTDESK_PHOTO", "LOADINGDOCK_PHOTO", "MAILROOM_PHOTO", "MGMTOFFICE_PHOTO", "LOCKER_PHOTO"});

    /* JADX INFO: compiled from: EnrichmentsDataTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/data/model/PhotoAttributeType$Companion;", "", "<init>", "()V", "getValue", "Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "value", "", "isBuildingLevelPhoto", "", "type", "BUILDING_IMAGE_TYPES", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PhotoAttributeType getValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            for (PhotoAttributeType photoAttributeType : PhotoAttributeType.values()) {
                if (Intrinsics.areEqual(photoAttributeType.value, value)) {
                    return photoAttributeType;
                }
            }
            return PhotoAttributeType.OTHERDELIVERYLOCATION_PHOTO;
        }

        public final boolean isBuildingLevelPhoto(PhotoAttributeType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return PhotoAttributeType.BUILDING_IMAGE_TYPES.contains(type.value);
        }
    }

    PhotoAttributeType(String str) {
        this.value = str;
    }

    public static EnumEntries<PhotoAttributeType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final PhotoAttributeType getValue(String str) {
        return INSTANCE.getValue(str);
    }
}
