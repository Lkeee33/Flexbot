package com.nimbusds.jose.shaded.gson.internal;

import android.os.Bundle;
import androidx.fragment.app.FragmentResultListener;
import com.amazon.rabbit.lmp.earnings.presentation.earningslist.bric.EarningsListFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class ConstructorConstructor$$ExternalSyntheticLambda16 implements FragmentResultListener, ObjectConstructor {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ConstructorConstructor$$ExternalSyntheticLambda16(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newDefaultConstructor$7((String) this.f$0);
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public void onFragmentResult(String str, Bundle bundle) {
        EarningsListFragment.onViewCreated$lambda$1((EarningsListFragment) this.f$0, str, bundle);
    }
}
