package com.amazon.rabbit.android.accesspoints.weblabs;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AccessPointsWeblabs.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/weblabs/AccessPointsWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "GEN4_PACKAGE_CONSOLIDATION", "THREE_P_LOCKER_QR_MAX_PACKAGES", "THREE_P_LOCKER_QR_SIZE", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AccessPointsWeblabs implements WeblabId {
    GEN4_PACKAGE_CONSOLIDATION("RABBIT_ANDROID_GEN4_PACKAGE_CONSOLIDATION_1460035", null, 2, null),
    THREE_P_LOCKER_QR_MAX_PACKAGES("RABBIT_ANDROID_3P_LOCKER_QR_MAX_PACKAGES_1469088", null, 2, null),
    THREE_P_LOCKER_QR_SIZE("RABBIT_ANDROID_3P_LOCKER_QR_SIZE_1469090", null, 2, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;
    private final WeblabClientType type;

    AccessPointsWeblabs(String str, WeblabClientType weblabClientType) {
        this.id = str;
        this.type = weblabClientType;
    }

    /* synthetic */ AccessPointsWeblabs(String str, WeblabClientType weblabClientType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<AccessPointsWeblabs> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getDefaultTreatment() {
        return "C";
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getTag() {
        return name();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public WeblabClientType getType() {
        return this.type;
    }
}
