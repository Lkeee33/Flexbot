package com.withpersona.sdk2.inquiry.shared.baseFragment;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.os.BundleCompat;
import kotlin.Lazy;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: BaseFragment.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FragmentArgsLazy<Args extends Parcelable> implements Lazy<Args> {
    public final Function0<Bundle> argumentProducer;
    public Args cached;
    public final KClass<Args> navArgsClass;

    public FragmentArgsLazy(KClass<Args> navArgsClass, Function0<Bundle> argumentProducer) {
        Intrinsics.checkNotNullParameter(navArgsClass, "navArgsClass");
        Intrinsics.checkNotNullParameter(argumentProducer, "argumentProducer");
        this.navArgsClass = navArgsClass;
        this.argumentProducer = argumentProducer;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Args args = this.cached;
        if (args != null) {
            return args;
        }
        Object parcelable = BundleCompat.getParcelable(this.argumentProducer.invoke(), "ARGUMENT_ARGS", JvmClassMappingKt.getJavaClass((KClass) this.navArgsClass));
        Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type Args of com.withpersona.sdk2.inquiry.shared.baseFragment.FragmentArgsLazy");
        Args args2 = (Args) parcelable;
        this.cached = args2;
        return args2;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.cached != null;
    }
}
