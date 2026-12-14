package com.amazon.rabbit.android.presentation.maps;

import com.amazon.rabbit.android.business.authentication.OAuthHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class GeoStudioAztecTokenProvider$$InjectAdapter extends Binding<GeoStudioAztecTokenProvider> implements Provider<GeoStudioAztecTokenProvider> {
    private Binding<OAuthHelper> oAuthHelper;

    public GeoStudioAztecTokenProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.maps.GeoStudioAztecTokenProvider", "members/com.amazon.rabbit.android.presentation.maps.GeoStudioAztecTokenProvider", true, GeoStudioAztecTokenProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.oAuthHelper = linker.requestBinding("com.amazon.rabbit.android.business.authentication.OAuthHelper", GeoStudioAztecTokenProvider.class, GeoStudioAztecTokenProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GeoStudioAztecTokenProvider get() {
        return new GeoStudioAztecTokenProvider(this.oAuthHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.oAuthHelper);
    }
}
