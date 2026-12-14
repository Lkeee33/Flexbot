package com.amazon.rabbit.android.presentation.util;

import android.content.res.Resources;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class ColorUtils$$InjectAdapter extends Binding<ColorUtils> implements Provider<ColorUtils> {
    private Binding<Resources> resources;

    public ColorUtils$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.util.ColorUtils", "members/com.amazon.rabbit.android.presentation.util.ColorUtils", false, ColorUtils.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.resources = linker.requestBinding("android.content.res.Resources", ColorUtils.class, ColorUtils$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ColorUtils get() {
        return new ColorUtils(this.resources.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.resources);
    }
}
