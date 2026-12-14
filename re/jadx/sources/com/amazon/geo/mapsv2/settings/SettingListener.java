package com.amazon.geo.mapsv2.settings;

import kotlin.Metadata;

/* JADX INFO: compiled from: BaseSetting.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0004H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/settings/SettingListener;", "DataType", "", "onValueChanged", "", "key", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "onValueRemoved", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SettingListener<DataType> {
    void onValueChanged(String key, DataType value);

    void onValueRemoved();
}
