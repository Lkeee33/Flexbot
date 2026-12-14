package com.amazon.maps.visual.model;

import com.amazon.maps.visual.OnMapButton;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnMapButtonsManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/OnMapButtonsManager;", "", "addButton", "", "button", "Lcom/amazon/maps/visual/OnMapButton;", "addButtonAt", "atIndex", "", "removeButton", "buttonId", "", "setDark", "", "dark", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnMapButtonsManager {
    boolean addButton(OnMapButton button);

    boolean addButtonAt(OnMapButton button, int atIndex);

    boolean removeButton(String buttonId);

    void setDark(boolean dark);
}
