package com.iloq.lock.communication.sdk.a.e;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public abstract class getKeyPacket {

    public static final class IloqLockCommunicationSdkApi extends Exception {
    }

    public static final class e1 extends Exception {
    }

    public static final class getNfcDeviceType extends Exception {
    }

    public static final class openLock extends Exception {
    }

    public static final class readNfcDeviceInfo extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public readNfcDeviceInfo(String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "");
        }
    }
}
