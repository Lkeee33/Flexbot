package com.amazon.rabbit.android.data.deviceeligibility;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: IneligibilityInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityInfo;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "reason", "getReason", "solution", "getSolution", "warningOnly", "", "getWarningOnly", "()Z", "Lcom/amazon/rabbit/android/data/deviceeligibility/DeviceFirmwareBlock;", "Lcom/amazon/rabbit/android/data/deviceeligibility/DeviceFirmwareWarning;", "Lcom/amazon/rabbit/android/data/deviceeligibility/DeviceManufacturerBlock;", "Lcom/amazon/rabbit/android/data/deviceeligibility/DeviceManufacturerWarning;", "Lcom/amazon/rabbit/android/data/deviceeligibility/DeviceModelBlock;", "Lcom/amazon/rabbit/android/data/deviceeligibility/DeviceModelWarning;", "Lcom/amazon/rabbit/android/data/deviceeligibility/OldPhoneBlocking;", "Lcom/amazon/rabbit/android/data/deviceeligibility/OldPhoneWarning;", "Lcom/amazon/rabbit/android/data/deviceeligibility/OsBlocking;", "Lcom/amazon/rabbit/android/data/deviceeligibility/OsWarning;", "Lcom/amazon/rabbit/android/data/deviceeligibility/RamBlocking;", "Lcom/amazon/rabbit/android/data/deviceeligibility/RamWarning;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class IneligibilityInfo {
    public static final int $stable = 0;

    private IneligibilityInfo() {
    }

    public /* synthetic */ IneligibilityInfo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getReason();

    public abstract String getSolution();

    public abstract String getTitle();

    public abstract boolean getWarningOnly();
}
