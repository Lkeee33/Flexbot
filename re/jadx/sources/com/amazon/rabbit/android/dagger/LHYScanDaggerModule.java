package com.amazon.rabbit.android.dagger;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.scan.MultiBarcodeScanBehavior;
import com.amazon.rabbit.android.business.scan.ScanStatusCheckerImpl;
import com.amazon.rabbit.android.data.scan.ScanContext;
import com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.ScanStatusCheckerFactory;
import com.amazon.rabbit.android.scanner.validation.ScanStatusChecker;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LHYScanDaggerModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/dagger/LHYScanDaggerModule;", "", "<init>", "()V", "provideScanStatusCheckerFactory", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/ScanStatusCheckerFactory;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, library = true)
public final class LHYScanDaggerModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanStatusChecker provideScanStatusCheckerFactory$lambda$0(ScanContext scanContext) {
        Intrinsics.checkNotNullParameter(scanContext, "scanContext");
        return new ScanStatusCheckerImpl(scanContext, MultiBarcodeScanBehavior.ANY_KEY);
    }

    @Provides
    @Singleton
    public final ScanStatusCheckerFactory provideScanStatusCheckerFactory() {
        return new LHYScanDaggerModule$$ExternalSyntheticLambda0();
    }
}
