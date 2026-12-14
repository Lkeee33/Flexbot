package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class TransporterActivityManager {

    public static final class CppProxy extends TransporterActivityManager {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j2) {
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native boolean native_addListener(long j2, TransporterActivityListener transporterActivityListener);

        private native Date native_getParkingClearedTimestamp(long j2);

        private native ArrayList<TransporterActivityRange> native_getTransporterActivityHistory(long j2, Date date, Date date2, TransporterActivity transporterActivity);

        private native ParkingLocation native_getUserParkingLocation(long j2);

        private native boolean native_removeListener(long j2, TransporterActivityListener transporterActivityListener);

        private native void native_sendTransporterActivityEvent(long j2, TransporterActivityEvent transporterActivityEvent, TransporterActivityEventCallback transporterActivityEventCallback);

        private native TransporterActivityState native_transporterActivity(long j2);

        @Override // com.amazon.geo.client.navigation.TransporterActivityManager
        public boolean addListener(TransporterActivityListener transporterActivityListener) {
            return native_addListener(this.nativeRef, transporterActivityListener);
        }

        @Override // com.amazon.geo.client.navigation.TransporterActivityManager
        public Date getParkingClearedTimestamp() {
            return native_getParkingClearedTimestamp(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.TransporterActivityManager
        public ArrayList<TransporterActivityRange> getTransporterActivityHistory(Date date, Date date2, TransporterActivity transporterActivity) {
            return native_getTransporterActivityHistory(this.nativeRef, date, date2, transporterActivity);
        }

        @Override // com.amazon.geo.client.navigation.TransporterActivityManager
        public ParkingLocation getUserParkingLocation() {
            return native_getUserParkingLocation(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.TransporterActivityManager
        public boolean removeListener(TransporterActivityListener transporterActivityListener) {
            return native_removeListener(this.nativeRef, transporterActivityListener);
        }

        @Override // com.amazon.geo.client.navigation.TransporterActivityManager
        public void sendTransporterActivityEvent(TransporterActivityEvent transporterActivityEvent, TransporterActivityEventCallback transporterActivityEventCallback) {
            native_sendTransporterActivityEvent(this.nativeRef, transporterActivityEvent, transporterActivityEventCallback);
        }

        @Override // com.amazon.geo.client.navigation.TransporterActivityManager
        public TransporterActivityState transporterActivity() {
            return native_transporterActivity(this.nativeRef);
        }
    }

    public abstract boolean addListener(TransporterActivityListener transporterActivityListener);

    public abstract Date getParkingClearedTimestamp();

    public abstract ArrayList<TransporterActivityRange> getTransporterActivityHistory(Date date, Date date2, TransporterActivity transporterActivity);

    public abstract ParkingLocation getUserParkingLocation();

    public abstract boolean removeListener(TransporterActivityListener transporterActivityListener);

    public abstract void sendTransporterActivityEvent(TransporterActivityEvent transporterActivityEvent, TransporterActivityEventCallback transporterActivityEventCallback);

    public abstract TransporterActivityState transporterActivity();
}
