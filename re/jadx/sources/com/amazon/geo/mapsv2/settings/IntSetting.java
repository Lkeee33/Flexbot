package com.amazon.geo.mapsv2.settings;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntSetting.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¨\u0006\u0011"}, d2 = {"Lcom/amazon/geo/mapsv2/settings/IntSetting;", "Lcom/amazon/geo/mapsv2/settings/BaseSetting;", "", "key", "", "title", MetricsConstants.DESCRIPTION, "defValue", "dataStore", "Lcom/amazon/geo/mapsv2/settings/SettingsDataStore;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/amazon/geo/mapsv2/settings/SettingsDataStore;)V", "getValue", "()Ljava/lang/Integer;", "setValue", "", "value", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IntSetting extends BaseSetting<Integer> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntSetting(String key, String title, String str, int i2, SettingsDataStore dataStore) {
        super(key, title, str, Integer.valueOf(i2), dataStore);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.geo.mapsv2.settings.BaseSetting
    public Integer getValue() {
        if (!getDataStore().keyExists(getKey())) {
            return getDefValue();
        }
        SettingsDataStore dataStore = getDataStore();
        String key = getKey();
        Integer defValue = getDefValue();
        return Integer.valueOf(dataStore.getValue(key, defValue != null ? defValue.intValue() : 0));
    }

    public void setValue(int value) {
        getDataStore().setValue(getKey(), value);
        notifyUpdate();
    }

    @Override // com.amazon.geo.mapsv2.settings.BaseSetting
    public /* bridge */ /* synthetic */ void setValue(Integer num) {
        setValue(num.intValue());
    }
}
