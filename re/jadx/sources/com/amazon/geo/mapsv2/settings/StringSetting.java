package com.amazon.geo.mapsv2.settings;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringSetting.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lcom/amazon/geo/mapsv2/settings/StringSetting;", "Lcom/amazon/geo/mapsv2/settings/BaseSetting;", "", "key", "title", MetricsConstants.DESCRIPTION, "defValue", "dataStore", "Lcom/amazon/geo/mapsv2/settings/SettingsDataStore;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geo/mapsv2/settings/SettingsDataStore;)V", "getValue", "setValue", "", "value", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StringSetting extends BaseSetting<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringSetting(String key, String title, String str, String str2, SettingsDataStore dataStore) {
        super(key, title, str, str2, dataStore);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
    }

    @Override // com.amazon.geo.mapsv2.settings.BaseSetting
    public String getValue() {
        return getDataStore().keyExists(getKey()) ? getDataStore().getValue(getKey(), getDefValue()) : getDefValue();
    }

    @Override // com.amazon.geo.mapsv2.settings.BaseSetting
    public void setValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getDataStore().setValue(getKey(), value);
        notifyUpdate();
    }
}
