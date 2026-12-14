package com.amazon.rabbit.android.business.paymentssdk;

import com.amazon.rabbit.android.payments.rabbitinterface.PaymentsSDK;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class PaymentsSDKDelegator$$InjectAdapter extends Binding<PaymentsSDKDelegator> implements Provider<PaymentsSDKDelegator> {
    private Binding<PaymentsSDK> paymentsSDK;

    public PaymentsSDKDelegator$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.paymentssdk.PaymentsSDKDelegator", "members/com.amazon.rabbit.android.business.paymentssdk.PaymentsSDKDelegator", true, PaymentsSDKDelegator.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.paymentsSDK = linker.requestBinding("com.amazon.rabbit.android.payments.rabbitinterface.PaymentsSDK", PaymentsSDKDelegator.class, PaymentsSDKDelegator$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PaymentsSDKDelegator get() {
        return new PaymentsSDKDelegator(this.paymentsSDK.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.paymentsSDK);
    }
}
