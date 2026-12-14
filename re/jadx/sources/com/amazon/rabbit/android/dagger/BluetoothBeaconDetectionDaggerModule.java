package com.amazon.rabbit.android.dagger;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.iot.beacon.detection.BeaconDetection;
import com.amazon.lastmile.iot.beacon.detection.BeaconDetectionImpl;
import com.amazon.rabbit.android.presentation.core.flow.ContinueOnDutyTask;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.amazon.rabbit.android.presentation.stops.StopArrivalFragment;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothBeaconDetectionDaggerModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/dagger/BluetoothBeaconDetectionDaggerModule;", "", "<init>", "()V", "provideBeaconDetection", "Lcom/amazon/lastmile/iot/beacon/detection/BeaconDetection;", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {ContinueOnDutyTask.class, StopArrivalFragment.class, NavigationActivity.class}, library = true)
public final class BluetoothBeaconDetectionDaggerModule {
    public static final int $stable = 0;
    private static final String TAG = "BluetoothBeaconDetectionDaggerModule";

    @Provides
    @Singleton
    public final BeaconDetection provideBeaconDetection() {
        BeaconDetection beaconDetectionImpl = BeaconDetectionImpl.getInstance();
        Intrinsics.checkNotNullExpressionValue(beaconDetectionImpl, "getInstance(...)");
        return beaconDetectionImpl;
    }
}
