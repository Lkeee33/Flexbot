package com.amazon.rabbit.android.scanner;

import android.app.Activity;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.util.DeviceScanTypeProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaserScannerFactory.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/scanner/LaserScannerFactory;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "createLaserScanner", "Lcom/amazon/rabbit/android/scanner/LaserScanner;", "activity", "Landroid/app/Activity;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LaserScannerFactory {
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    /* JADX INFO: compiled from: LaserScannerFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceScanTypeProvider.DeviceScanType.values().length];
            try {
                iArr[DeviceScanTypeProvider.DeviceScanType.ZEBRA_TECH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceScanTypeProvider.DeviceScanType.GLORY_50.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceScanTypeProvider.DeviceScanType.CAT_S41.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceScanTypeProvider.DeviceScanType.CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public LaserScannerFactory(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final LaserScanner createLaserScanner(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i2 = WhenMappings.$EnumSwitchMapping$0[DeviceScanTypeProvider.getDeviceScanType().ordinal()];
        if (i2 == 1) {
            return new EMDKBarcodeScannerManager(activity, this.mobileAnalyticsHelper);
        }
        if (i2 == 2) {
            return new Glory50BarcodeScannerManager(activity);
        }
        if (i2 != 3 && i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new RuntimeException("The LaserScannerFactory should only be used on laser scanner devices, this was used on a " + DeviceScanTypeProvider.getDeviceScanType());
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper() {
        return this.mobileAnalyticsHelper;
    }
}
