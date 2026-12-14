package com.amazon.geo.mapsv2.settings;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AstrogatorSettingsManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/geo/mapsv2/settings/AstrogatorSettingsManager;", "Lcom/amazon/geo/mapsv2/settings/ISettingsManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "currentSettings", "", "Lcom/amazon/geo/mapsv2/settings/BaseSetting;", "getCurrentSettings", "()Ljava/util/List;", "namespace", "", "getNamespace", "()Ljava/lang/String;", "gpsTrailEnabledSetting", "Lcom/amazon/geo/mapsv2/settings/BoolSetting;", "getGpsTrailEnabledSetting", "()Lcom/amazon/geo/mapsv2/settings/BoolSetting;", "dataStoreCreator", "Lcom/amazon/geo/mapsv2/settings/SettingsDataFactory;", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AstrogatorSettingsManager implements ISettingsManager {
    private final List<BaseSetting<?>> currentSettings;
    private final SettingsDataFactory dataStoreCreator;
    private final BoolSetting gpsTrailEnabledSetting;
    private final String namespace;

    public AstrogatorSettingsManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentSettings = new ArrayList();
        this.namespace = "com.amazon.geo.mapv2.settings";
        SettingsDataSharedPreferences settingsDataSharedPreferences = new SettingsDataSharedPreferences(context, getNamespace());
        this.dataStoreCreator = settingsDataSharedPreferences;
        BaseSetting<Boolean> baseSettingMakeBoolSetting = settingsDataSharedPreferences.makeBoolSetting("GPSTrailsEnabled", "GPS Trails", "Toggle GPS trails for debug map view", false);
        Intrinsics.checkNotNull(baseSettingMakeBoolSetting, "null cannot be cast to non-null type com.amazon.geo.mapsv2.settings.BoolSetting");
        BoolSetting boolSetting = (BoolSetting) baseSettingMakeBoolSetting;
        this.gpsTrailEnabledSetting = boolSetting;
        getCurrentSettings().add(boolSetting);
    }

    @Override // com.amazon.geo.mapsv2.settings.ISettingsManager
    public List<BaseSetting<?>> getCurrentSettings() {
        return this.currentSettings;
    }

    public final BoolSetting getGpsTrailEnabledSetting() {
        return this.gpsTrailEnabledSetting;
    }

    @Override // com.amazon.geo.mapsv2.settings.ISettingsManager
    public String getNamespace() {
        return this.namespace;
    }
}
