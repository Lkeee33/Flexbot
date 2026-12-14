package com.withpersona.sdk2.inquiry.shared.di;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.withpersona.sdk2.inquiry.shared.baseFragment.BaseFragment;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasAndroidInjector;
import dagger.android.support.AndroidSupportInjection;
import javax.inject.Inject;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseDaggerFragment.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class BaseDaggerFragment<T extends ViewBinding> extends BaseFragment<T> implements HasAndroidInjector {

    @Inject
    public DispatchingAndroidInjector<Object> androidInjector;
    public final Function3<LayoutInflater, ViewGroup, Boolean, T> inflateFn;

    /* JADX WARN: Multi-variable type inference failed */
    public BaseDaggerFragment(Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends T> inflateFn) {
        Intrinsics.checkNotNullParameter(inflateFn, "inflateFn");
        this.inflateFn = inflateFn;
    }

    @Override // dagger.android.HasAndroidInjector
    public final AndroidInjector<Object> androidInjector() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.throwUninitializedPropertyAccessException("androidInjector");
        return null;
    }

    @Override // com.withpersona.sdk2.inquiry.shared.baseFragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AndroidSupportInjection.inject(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        T binding = this.inflateFn.invoke(inflater, viewGroup, Boolean.FALSE);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this._binding = binding;
        Intrinsics.checkNotNull(binding);
        View root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
