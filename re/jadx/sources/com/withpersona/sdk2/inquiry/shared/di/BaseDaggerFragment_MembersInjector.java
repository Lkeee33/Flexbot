package com.withpersona.sdk2.inquiry.shared.di;

import androidx.viewbinding.ViewBinding;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes19.dex */
@DaggerGenerated
@QualifierMetadata
public final class BaseDaggerFragment_MembersInjector<T extends ViewBinding> implements MembersInjector<BaseDaggerFragment<T>> {
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;

    private BaseDaggerFragment_MembersInjector(Provider<DispatchingAndroidInjector<Object>> provider) {
        this.androidInjectorProvider = provider;
    }

    public static <T extends ViewBinding> MembersInjector<BaseDaggerFragment<T>> create(Provider<DispatchingAndroidInjector<Object>> provider) {
        return new BaseDaggerFragment_MembersInjector(provider);
    }

    @InjectedFieldSignature("com.withpersona.sdk2.inquiry.shared.di.BaseDaggerFragment.androidInjector")
    public static <T extends ViewBinding> void injectAndroidInjector(BaseDaggerFragment<T> baseDaggerFragment, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        baseDaggerFragment.androidInjector = dispatchingAndroidInjector;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(BaseDaggerFragment<T> baseDaggerFragment) {
        injectAndroidInjector(baseDaggerFragment, this.androidInjectorProvider.get());
    }
}
