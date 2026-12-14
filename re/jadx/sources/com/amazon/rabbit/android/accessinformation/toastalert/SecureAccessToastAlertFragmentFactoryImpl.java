package com.amazon.rabbit.android.accessinformation.toastalert;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.toastalert.BaseSecureAccessToastAlertFragment;
import com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessToastAlertContract;
import com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessToastAlertFragmentFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessToastAlertFragmentFactoryImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/toastalert/SecureAccessToastAlertFragmentFactoryImpl;", "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertFragmentFactory;", "<init>", "()V", "create", "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/BaseSecureAccessToastAlertFragment;", "contract", "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertContract;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureAccessToastAlertFragmentFactoryImpl implements SecureAccessToastAlertFragmentFactory {
    public static final int $stable = 0;

    @Inject
    public SecureAccessToastAlertFragmentFactoryImpl() {
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessToastAlertFragmentFactory
    public BaseSecureAccessToastAlertFragment create(SecureAccessToastAlertContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        return SecureAccessToastAlertFragment.INSTANCE.newInstance$RabbitAndroidAccessInformation_release(contract);
    }
}
