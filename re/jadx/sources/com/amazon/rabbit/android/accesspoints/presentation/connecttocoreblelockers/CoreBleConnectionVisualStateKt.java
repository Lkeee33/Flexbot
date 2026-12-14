package com.amazon.rabbit.android.accesspoints.presentation.connecttocoreblelockers;

import com.amazon.rabbit.android.accesspoints.data.coreblelockers.CoreBleConnectionStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoreBleConnectionVisualState.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toVisualState", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/CoreBleConnectionVisualState;", "Lcom/amazon/rabbit/android/accesspoints/data/coreblelockers/CoreBleConnectionStatus;", "RabbitAndroidAccessPoints_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CoreBleConnectionVisualStateKt {

    /* JADX INFO: compiled from: CoreBleConnectionVisualState.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CoreBleConnectionStatus.values().length];
            try {
                iArr[CoreBleConnectionStatus.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CoreBleConnectionStatus.SCANNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CoreBleConnectionStatus.CONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CoreBleConnectionStatus.AUTHENTICATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CoreBleConnectionStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CoreBleConnectionStatus.DISCONNECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final CoreBleConnectionVisualState toVisualState(CoreBleConnectionStatus coreBleConnectionStatus) {
        Intrinsics.checkNotNullParameter(coreBleConnectionStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[coreBleConnectionStatus.ordinal()]) {
            case 1:
                return CoreBleConnectionVisualState.IDLE;
            case 2:
            case 3:
                return CoreBleConnectionVisualState.CONNECTING;
            case 4:
                return CoreBleConnectionVisualState.CONNECTED;
            case 5:
            case 6:
                return CoreBleConnectionVisualState.ERROR;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
