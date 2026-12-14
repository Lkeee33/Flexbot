package com.amazon.rabbit.android.accessinformation.guardrail.shim;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.accessinformation.api.guardrail.SecureAccessGuardrailContract;
import com.amazon.rabbit.android.accessinformation.api.guardrail.shim.SecureAccessGuardrailFragmentFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessGuardrailFragmentFactoryImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/shim/SecureAccessGuardrailFragmentFactoryImpl;", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/shim/SecureAccessGuardrailFragmentFactory;", "<init>", "()V", "create", "Landroidx/fragment/app/Fragment;", "contract", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/SecureAccessGuardrailContract;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureAccessGuardrailFragmentFactoryImpl implements SecureAccessGuardrailFragmentFactory {
    public static final int $stable = 0;

    @Inject
    public SecureAccessGuardrailFragmentFactoryImpl() {
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.guardrail.shim.SecureAccessGuardrailFragmentFactory
    public Fragment create(SecureAccessGuardrailContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        return SecureAccessGuardrailFragment.INSTANCE.newInstance$RabbitAndroidAccessInformation_release(contract);
    }
}
