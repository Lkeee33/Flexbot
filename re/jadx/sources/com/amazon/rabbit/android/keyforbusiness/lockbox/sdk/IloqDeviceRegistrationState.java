package com.amazon.rabbit.android.keyforbusiness.lockbox.sdk;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: IloqSdkWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqDeviceRegistrationState;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN_STATE", "NO_DEVICE_REGISTERED", "REGISTERED", "REGISTRATION_PENDING", "OTHER_DEVICE_REGISTERED", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum IloqDeviceRegistrationState {
    UNKNOWN_STATE,
    NO_DEVICE_REGISTERED,
    REGISTERED,
    REGISTRATION_PENDING,
    OTHER_DEVICE_REGISTERED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<IloqDeviceRegistrationState> getEntries() {
        return $ENTRIES;
    }
}
