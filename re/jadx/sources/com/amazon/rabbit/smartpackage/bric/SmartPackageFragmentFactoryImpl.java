package com.amazon.rabbit.smartpackage.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.smartpackage.api.SmartPackageFragmentFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartPackageFragmentFactoryImpl.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageFragmentFactoryImpl;", "Lcom/amazon/rabbit/smartpackage/api/SmartPackageFragmentFactory;", "<init>", "()V", "create", "Landroidx/fragment/app/Fragment;", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SmartPackageFragmentFactoryImpl implements SmartPackageFragmentFactory {
    public static final int $stable = 0;

    @Inject
    public SmartPackageFragmentFactoryImpl() {
    }

    @Override // com.amazon.rabbit.smartpackage.api.SmartPackageFragmentFactory
    public Fragment create(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        return SmartPackageFragment.INSTANCE.newInstance(stopKeysAndSubstopKeys);
    }
}
