package com.amazon.rabbit.android.presentation.scan.barcode;

import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.presentation.scan.CameraScannerFragment;
import com.amazon.rabbit.android.presentation.scan.ScanConfiguration;
import com.amazon.rabbit.android.util.DeviceTypeUtil;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BarcodeScannerFragmentFactory.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/barcode/BarcodeScannerFragmentFactoryImpl;", "Lcom/amazon/rabbit/android/presentation/scan/barcode/BarcodeScannerFragmentFactory;", "<init>", "()V", "createBarcodeScannerFragment", "Lcom/amazon/rabbit/android/presentation/scan/barcode/BarcodeScannerBaseFragment;", "isLocker", "", "createCameraScannerFragment", "Lcom/amazon/rabbit/android/presentation/scan/CameraScannerFragment;", "kotlin.jvm.PlatformType", "scanConfiguration", "Lcom/amazon/rabbit/android/presentation/scan/ScanConfiguration;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class BarcodeScannerFragmentFactoryImpl implements BarcodeScannerFragmentFactory {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: BarcodeScannerFragmentFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScanConfiguration.values().length];
            try {
                iArr[ScanConfiguration.US_LICENSE_SCAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanConfiguration.PACKAGE_SCAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public BarcodeScannerFragmentFactoryImpl() {
    }

    @Override // com.amazon.rabbit.android.presentation.scan.barcode.BarcodeScannerFragmentFactory
    public BarcodeScannerBaseFragment createBarcodeScannerFragment(boolean isLocker) {
        BarcodeScannerBaseFragment barcodeScannerBaseFragmentNewInstance;
        try {
            if (!DeviceTypeUtil.isZebraTechDevice() || isLocker) {
                barcodeScannerBaseFragmentNewInstance = DeviceTypeUtil.isGlory50Device() ? BarcodeScannerFragment.newInstance() : CameraScannerFragment.newInstance();
            } else {
                barcodeScannerBaseFragmentNewInstance = EMDKLaserScannerFragment.newInstance();
            }
        } catch (UnsupportedDeviceScannerException e2) {
            RLog.wtf("BarcodeScannerFragmentFactoryImpl", "Encountered an error while trying to create scanner fragment", e2);
            barcodeScannerBaseFragmentNewInstance = CameraScannerFragment.newInstance();
        }
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(barcodeScannerBaseFragmentNewInstance, "also(...)");
        return barcodeScannerBaseFragmentNewInstance;
    }

    @Override // com.amazon.rabbit.android.presentation.scan.barcode.BarcodeScannerFragmentFactory
    public CameraScannerFragment createCameraScannerFragment(ScanConfiguration scanConfiguration) {
        Intrinsics.checkNotNullParameter(scanConfiguration, "scanConfiguration");
        int i2 = WhenMappings.$EnumSwitchMapping$0[scanConfiguration.ordinal()];
        if (i2 == 1) {
            return CameraScannerFragment.newInstance(ScanConfiguration.US_LICENSE_SCAN);
        }
        if (i2 == 2) {
            return CameraScannerFragment.newInstance(ScanConfiguration.PACKAGE_SCAN);
        }
        throw new NoWhenBranchMatchedException();
    }
}
