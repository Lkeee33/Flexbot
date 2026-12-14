package com.amazon.rabbit.android.data.ptrs.model;

import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselVideoHelperKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/data/ptrs/model/AccessPointType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NONE", "HELIX", "CAMPUS_LOCKER", "OMNI_LOCKER", "CORE_LOCKER", "THREE_P", "ODIN_LOCKER", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AccessPointType {
    NONE("NONE"),
    HELIX("HELIX"),
    CAMPUS_LOCKER("CAMPUS_LOCKER"),
    OMNI_LOCKER("OMNI_LOCKER"),
    CORE_LOCKER("CORE_LOCKER"),
    THREE_P("3P"),
    ODIN_LOCKER("ODIN_LOCKER");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AccessPointType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/data/ptrs/model/AccessPointType$Companion;", "", "<init>", "()V", "getByValue", "Lcom/amazon/rabbit/android/data/ptrs/model/AccessPointType;", ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AccessPointType getByValue(String raw) {
            AccessPointType accessPointType;
            AccessPointType accessPointType2;
            if (raw == null) {
                return AccessPointType.NONE;
            }
            AccessPointType[] accessPointTypeArrValues = AccessPointType.values();
            int length = accessPointTypeArrValues.length;
            int i2 = 0;
            while (true) {
                accessPointType = null;
                if (i2 >= length) {
                    accessPointType2 = null;
                    break;
                }
                accessPointType2 = accessPointTypeArrValues[i2];
                if (Intrinsics.areEqual(accessPointType2.getValue(), raw)) {
                    break;
                }
                i2++;
            }
            if (accessPointType2 != null) {
                return accessPointType2;
            }
            for (AccessPointType accessPointType3 : AccessPointType.values()) {
                if (Intrinsics.areEqual(accessPointType3.name(), raw)) {
                    accessPointType = accessPointType3;
                    break;
                }
            }
            return accessPointType == null ? AccessPointType.NONE : accessPointType;
        }
    }

    AccessPointType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final AccessPointType getByValue(String str) {
        return INSTANCE.getByValue(str);
    }

    public static EnumEntries<AccessPointType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
