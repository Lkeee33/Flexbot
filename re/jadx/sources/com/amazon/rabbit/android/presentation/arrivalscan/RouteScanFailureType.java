package com.amazon.rabbit.android.presentation.arrivalscan;

import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteScanViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanFailureType;", "", "<init>", "(Ljava/lang/String;I)V", "ROUTE_ALREADY_ASSIGNED", "ROUTE_SESSION_DURATION_MISMATCH", "ROUTE_RESERVATION_SERVICE_TYPE_MISMATCH", TakePhotoTaskHandlerContractKt.DEFAULT, "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RouteScanFailureType {
    ROUTE_ALREADY_ASSIGNED,
    ROUTE_SESSION_DURATION_MISMATCH,
    ROUTE_RESERVATION_SERVICE_TYPE_MISMATCH,
    DEFAULT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: RouteScanViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanFailureType$Companion;", "", "<init>", "()V", "ofString", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanFailureType;", "routeScanFailureReason", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RouteScanFailureType ofString(String routeScanFailureReason) {
            for (RouteScanFailureType routeScanFailureType : RouteScanFailureType.values()) {
                if (Intrinsics.areEqual(routeScanFailureType.toString(), routeScanFailureReason)) {
                    Intrinsics.checkNotNull(routeScanFailureReason);
                    return RouteScanFailureType.valueOf(routeScanFailureReason);
                }
            }
            return RouteScanFailureType.DEFAULT;
        }
    }

    public static EnumEntries<RouteScanFailureType> getEntries() {
        return $ENTRIES;
    }
}
