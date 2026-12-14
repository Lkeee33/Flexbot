package com.amazon.rabbit.android.presentation.view;

import com.amazon.rabbit.android.util.TRObjectStatusHelper;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;

/* JADX INFO: loaded from: classes27.dex */
public final class SubstopAddressDetailsView$$InjectAdapter extends Binding<SubstopAddressDetailsView> implements MembersInjector<SubstopAddressDetailsView> {
    private Binding<TRObjectStatusHelper> mTRObjectStatusHelper;

    public SubstopAddressDetailsView$$InjectAdapter() {
        super(null, "members/com.amazon.rabbit.android.presentation.view.SubstopAddressDetailsView", false, SubstopAddressDetailsView.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mTRObjectStatusHelper = linker.requestBinding("com.amazon.rabbit.android.util.TRObjectStatusHelper", SubstopAddressDetailsView.class, SubstopAddressDetailsView$$InjectAdapter.class.getClassLoader());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.mTRObjectStatusHelper);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(SubstopAddressDetailsView substopAddressDetailsView) {
        substopAddressDetailsView.mTRObjectStatusHelper = this.mTRObjectStatusHelper.get();
    }
}
