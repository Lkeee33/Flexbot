package com.amazon.rabbit.android.presentation.widget.tree;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class TreeListUtils$$InjectAdapter extends Binding<TreeListUtils> implements Provider<TreeListUtils> {
    public TreeListUtils$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.widget.tree.TreeListUtils", "members/com.amazon.rabbit.android.presentation.widget.tree.TreeListUtils", false, TreeListUtils.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TreeListUtils get() {
        return new TreeListUtils();
    }
}
