package com.amazon.rabbit.android.onroad.core.lasthundredyards;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class LHYToTRModelTranslator$$InjectAdapter extends Binding<LHYToTRModelTranslator> implements Provider<LHYToTRModelTranslator> {
    public LHYToTRModelTranslator$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.lasthundredyards.LHYToTRModelTranslator", "members/com.amazon.rabbit.android.onroad.core.lasthundredyards.LHYToTRModelTranslator", false, LHYToTRModelTranslator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LHYToTRModelTranslator get() {
        return new LHYToTRModelTranslator();
    }
}
