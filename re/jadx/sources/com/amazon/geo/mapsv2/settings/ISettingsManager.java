package com.amazon.geo.mapsv2.settings;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ISettingsManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/settings/ISettingsManager;", "", "currentSettings", "", "Lcom/amazon/geo/mapsv2/settings/BaseSetting;", "getCurrentSettings", "()Ljava/util/List;", "namespace", "", "getNamespace", "()Ljava/lang/String;", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISettingsManager {
    List<BaseSetting<?>> getCurrentSettings();

    String getNamespace();
}
