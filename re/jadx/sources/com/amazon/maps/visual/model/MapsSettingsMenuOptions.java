package com.amazon.maps.visual.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MapsSettingsMenuOptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/maps/visual/model/MapsSettingsMenuOptions;", "", "<init>", "()V", "Section", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsSettingsMenuOptions {
    public static final MapsSettingsMenuOptions INSTANCE = new MapsSettingsMenuOptions();

    /* JADX INFO: compiled from: MapsSettingsMenuOptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/visual/model/MapsSettingsMenuOptions$Section;", "", "<init>", "(Ljava/lang/String;I)V", "DARK_MAPS", "DARK_MODE", "OFFLINE_MAPS", "MAPS_FEEDBACK", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Section {
        DARK_MAPS,
        DARK_MODE,
        OFFLINE_MAPS,
        MAPS_FEEDBACK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Section> getEntries() {
            return $ENTRIES;
        }
    }

    private MapsSettingsMenuOptions() {
    }
}
