package com.amazon.geo.mapsv2.mapssettings;

import com.amazon.maps.visual.model.MapsSettingsMenuProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsSettingsMenuProviderImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\b\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/geo/mapsv2/mapssettings/MapsSettingsMenuProviderImpl;", "Lcom/amazon/maps/visual/model/MapsSettingsMenuProvider;", "<init>", "()V", "menu", "Lcom/amazon/geo/mapsv2/mapssettings/MapsSettingsMenu;", "onAttach", "", "getMapsSettingsMenu", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsSettingsMenuProviderImpl implements MapsSettingsMenuProvider {
    private MapsSettingsMenu menu;

    @Override // com.amazon.maps.visual.model.MapsSettingsMenuProvider
    public MapsSettingsMenu getMapsSettingsMenu() {
        MapsSettingsMenu mapsSettingsMenu = this.menu;
        if (mapsSettingsMenu != null) {
            return mapsSettingsMenu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("menu");
        return null;
    }

    public final void onAttach(MapsSettingsMenu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.menu = menu;
    }
}
