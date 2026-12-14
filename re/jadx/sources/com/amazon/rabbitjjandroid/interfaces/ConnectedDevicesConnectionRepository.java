package com.amazon.rabbitjjandroid.interfaces;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ConnectedDevicesConnectionRepository.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesConnectionRepository;", "", "jjConnectionStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesConnectionRepository$Peripheral;", "Peripheral", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedDevicesConnectionRepository {

    /* JADX INFO: compiled from: ConnectedDevicesConnectionRepository.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesConnectionRepository$Peripheral;", "", "deviceType", "", "<init>", "(Ljava/lang/String;)V", "getDeviceType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Peripheral {
        private final String deviceType;

        public Peripheral(String deviceType) {
            Intrinsics.checkNotNullParameter(deviceType, "deviceType");
            this.deviceType = deviceType;
        }

        public static /* synthetic */ Peripheral copy$default(Peripheral peripheral, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = peripheral.deviceType;
            }
            return peripheral.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeviceType() {
            return this.deviceType;
        }

        public final Peripheral copy(String deviceType) {
            Intrinsics.checkNotNullParameter(deviceType, "deviceType");
            return new Peripheral(deviceType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Peripheral) && Intrinsics.areEqual(this.deviceType, ((Peripheral) other).deviceType);
        }

        public final String getDeviceType() {
            return this.deviceType;
        }

        public int hashCode() {
            return this.deviceType.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Peripheral(deviceType=", this.deviceType, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    StateFlow<Peripheral> jjConnectionStateFlow();
}
