package com.amazon.maps.visual.model;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsSettingsMenuItem.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0012J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/MapsSettingsMenuItem;", "", "section", "Lcom/amazon/maps/visual/model/MapsSettingsMenuOptions$Section;", "getSection", "()Lcom/amazon/maps/visual/model/MapsSettingsMenuOptions$Section;", "setSection", "(Lcom/amazon/maps/visual/model/MapsSettingsMenuOptions$Section;)V", "onCloseListener", "Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;", "getOnCloseListener", "()Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;", "setOnCloseListener", "(Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;)V", "onAttach", "", "getView", "Landroid/view/View;", "OnCloseListener", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsSettingsMenuItem {

    /* JADX INFO: compiled from: MapsSettingsMenuItem.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/MapsSettingsMenuItem$OnCloseListener;", "", "onClose", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnCloseListener {
        void onClose();
    }

    OnCloseListener getOnCloseListener();

    MapsSettingsMenuOptions.Section getSection();

    View getView();

    void onAttach();

    void setOnCloseListener(OnCloseListener onCloseListener);

    void setSection(MapsSettingsMenuOptions.Section section);
}
