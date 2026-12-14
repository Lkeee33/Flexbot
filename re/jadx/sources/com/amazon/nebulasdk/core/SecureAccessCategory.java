package com.amazon.nebulasdk.core;

import com.amazon.keygatewayservice.constants.AccessPointType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessCategory.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&j\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/amazon/nebulasdk/core/SecureAccessCategory;", "", "<init>", "(Ljava/lang/String;I)V", "ONE_CLICK_ACCESS", "HUB_DELIVERY_WITH_LOCKBOX", "contains", "", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SecureAccessCategory {
    ONE_CLICK_ACCESS { // from class: com.amazon.nebulasdk.core.SecureAccessCategory.ONE_CLICK_ACCESS
        @Override // com.amazon.nebulasdk.core.SecureAccessCategory
        public boolean contains(AccessPointType accessPointType) {
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            return accessPointType != AccessPointType.ILOQ_LOCKBOX;
        }
    },
    HUB_DELIVERY_WITH_LOCKBOX { // from class: com.amazon.nebulasdk.core.SecureAccessCategory.HUB_DELIVERY_WITH_LOCKBOX
        @Override // com.amazon.nebulasdk.core.SecureAccessCategory
        public boolean contains(AccessPointType accessPointType) {
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            return accessPointType == AccessPointType.ILOQ_LOCKBOX;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ SecureAccessCategory(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<SecureAccessCategory> getEntries() {
        return $ENTRIES;
    }

    public abstract boolean contains(AccessPointType accessPointType);
}
