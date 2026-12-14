package amazon.lastmile.inject;

import com.amazon.jjcomms.device.DeviceInfoStore;
import com.amazon.jjcomms.device.DeviceInfoStoreImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComAmazonJjcommsDeviceDeviceInfoStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
public interface ComAmazonJjcommsDeviceDeviceInfoStoreImpl {

    /* JADX INFO: compiled from: ComAmazonJjcommsDeviceDeviceInfoStoreImpl.kt */
    public static final class DefaultImpls {
        public static DeviceInfoStore provideDeviceInfoStoreImplDeviceInfoStore(ComAmazonJjcommsDeviceDeviceInfoStoreImpl comAmazonJjcommsDeviceDeviceInfoStoreImpl, DeviceInfoStoreImpl deviceInfoStoreImpl) {
            Intrinsics.checkNotNullParameter(deviceInfoStoreImpl, "deviceInfoStoreImpl");
            return deviceInfoStoreImpl;
        }
    }
}
