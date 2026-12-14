package com.amazon.maps.visual.model;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsSettingsMenuContributor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/MapsSettingsMenuContributor;", "", "getMenuItems", "", "Lcom/amazon/maps/visual/model/MapsSettingsMenuItem;", "context", "Landroid/content/Context;", "menu", "Lcom/amazon/maps/visual/model/MapsSettingsMenuProvider;", "settingsMenuProvider", "Lcom/amazon/maps/visual/model/SettingsMenuProvider;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsSettingsMenuContributor {
    List<MapsSettingsMenuItem> getMenuItems(Context context, MapsSettingsMenuProvider menu, SettingsMenuProvider settingsMenuProvider);
}
