package com.amazon.rabbit.android.scanner;

import android.os.Bundle;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.presentation.scan.FullScreenScanFragment;
import com.amazon.rabbit.android.scanner.gating.ScannerType;
import com.amazon.rabbit.android.scanner.scannerview.ARScannerFragment;
import com.amazon.rabbit.android.scanner.scannerview.ScannerContract;
import com.amazon.rabbit.android.util.DeviceScanTypeProvider;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannerViewFactoryImpl.kt */
/* JADX INFO: loaded from: classes11.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J4\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J,\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerViewFactoryImpl;", "Lcom/amazon/rabbit/android/scanner/ScannerViewFactory;", "<init>", "()V", "createView", "Lcom/amazon/rabbit/android/scanner/ScannerView;", "heightType", "Lcom/amazon/rabbit/android/scanner/ScannerViewHeightType;", FullScreenScanFragment.OVERLAY_TEXT, "", "createCameraView", "createScannerView", "scannerContract", "Lcom/amazon/rabbit/android/scanner/scannerview/ScannerContract;", "allScanned", "", "useScanditTorchControl", "addArguments", "", "scannerView", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScannerViewFactoryImpl implements ScannerViewFactory {

    /* JADX INFO: compiled from: ScannerViewFactoryImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScannerType.values().length];
            try {
                iArr[ScannerType.EXPERIMENT_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScannerType.EXPERIMENT_2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScannerType.EXPERIMENT_3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ScannerViewFactoryImpl() {
    }

    private final void addArguments(ScannerView scannerView, ScannerViewHeightType heightType, String overlayText, boolean useScanditTorchControl) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ScannerViewFactoryKt.HEIGHT_TYPE, heightType);
        if (overlayText != null) {
            bundle.putString(ScannerViewFactoryKt.OVERLAY_TEXT_KEY, overlayText);
        }
        bundle.putBoolean(ScannerViewFactoryKt.USE_SCANDIT_TORCH_CONTROL_KEY, useScanditTorchControl);
        scannerView.getFragment().setArguments(bundle);
    }

    public static /* synthetic */ void addArguments$default(ScannerViewFactoryImpl scannerViewFactoryImpl, ScannerView scannerView, ScannerViewHeightType scannerViewHeightType, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        scannerViewFactoryImpl.addArguments(scannerView, scannerViewHeightType, str, z2);
    }

    @Override // com.amazon.rabbit.android.scanner.ScannerViewFactory
    public ScannerView createCameraView(String overlayText) {
        CameraScannerFragment cameraScannerFragment = new CameraScannerFragment();
        addArguments$default(this, cameraScannerFragment, ScannerViewHeightType.FillView, overlayText, false, 8, null);
        return cameraScannerFragment;
    }

    @Override // com.amazon.rabbit.android.scanner.ScannerViewFactory
    public ScannerView createScannerView(ScannerViewHeightType heightType, String overlayText, ScannerContract scannerContract, boolean allScanned, boolean useScanditTorchControl) {
        ScannerView cameraScannerFragment;
        Intrinsics.checkNotNullParameter(heightType, "heightType");
        if (DeviceScanTypeProvider.isLaserScannerDevice()) {
            cameraScannerFragment = new LaserScannerFragment();
        } else if (scannerContract == null) {
            RLog.i("ScannerViewFactoryImpl", "scannerContract is null. Default to CameraScannerFragment", (Throwable) null);
            cameraScannerFragment = new CameraScannerFragment();
        } else {
            int i2 = WhenMappings.$EnumSwitchMapping$0[scannerContract.getScannerType().ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                ARScannerFragment aRScannerFragment = new ARScannerFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable(ScannerViewFactoryKt.SCANNER_CONTRACT_KEY, scannerContract);
                bundle.putSerializable(ScannerViewFactoryKt.HEIGHT_TYPE, heightType);
                if (overlayText != null) {
                    bundle.putString(ScannerViewFactoryKt.OVERLAY_TEXT_KEY, overlayText);
                }
                bundle.putBoolean(ScannerViewFactoryKt.ALL_SCANNED_KEY, allScanned);
                bundle.putBoolean(ScannerViewFactoryKt.USE_SCANDIT_TORCH_CONTROL_KEY, useScanditTorchControl);
                aRScannerFragment.setArguments(bundle);
                return aRScannerFragment;
            }
            cameraScannerFragment = new CameraScannerFragment();
        }
        addArguments(cameraScannerFragment, heightType, overlayText, useScanditTorchControl);
        return cameraScannerFragment;
    }

    @Override // com.amazon.rabbit.android.scanner.ScannerViewFactory
    public ScannerView createView(ScannerViewHeightType heightType, String overlayText) {
        Intrinsics.checkNotNullParameter(heightType, "heightType");
        ScannerView laserScannerFragment = DeviceScanTypeProvider.isLaserScannerDevice() ? new LaserScannerFragment() : new CameraScannerFragment();
        addArguments$default(this, laserScannerFragment, heightType, overlayText, false, 8, null);
        return laserScannerFragment;
    }
}
