package com.amazon.rabbit.android.accessinformation.usecase;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: UnlockFailureReason.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason;", "", "General", "BleConnectivity", "Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason$BleConnectivity;", "Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason$General;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnlockFailureReason {

    /* JADX INFO: compiled from: UnlockFailureReason.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason$BleConnectivity;", "Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BleConnectivity implements UnlockFailureReason {
        public static final int $stable = 0;
        public static final BleConnectivity INSTANCE = new BleConnectivity();

        private BleConnectivity() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BleConnectivity);
        }

        public int hashCode() {
            return 1502477531;
        }

        public String toString() {
            return "BleConnectivity";
        }
    }

    /* JADX INFO: compiled from: UnlockFailureReason.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason$General;", "Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class General implements UnlockFailureReason {
        public static final int $stable = 0;
        public static final General INSTANCE = new General();

        private General() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof General);
        }

        public int hashCode() {
            return -998493167;
        }

        public String toString() {
            return "General";
        }
    }
}
