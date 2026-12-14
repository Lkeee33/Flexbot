package com.amazon.rabbit.android.forwardnode.presentation.scanroute;

import com.amazon.rabbit.android.thirdpartylockers.business.hes.HesGatewayImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ScanRouteQRCodeContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeAlertBannerType;", "", "<init>", "(Ljava/lang/String;I)V", "ASSIGNMENT_ERROR", HesGatewayImpl.ERROR_CODE_NETWORK, "ROUTE_ALREADY_ASSIGNED", "INVALID_ROUTE_ID", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ScanRouteQRCodeAlertBannerType {
    ASSIGNMENT_ERROR,
    NETWORK_ERROR,
    ROUTE_ALREADY_ASSIGNED,
    INVALID_ROUTE_ID;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ScanRouteQRCodeAlertBannerType> getEntries() {
        return $ENTRIES;
    }
}
