package com.amazon.geo.mapsv2.settings;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseSetting.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u001a\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u001cJ\u0014\u0010 \u001a\u00020\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017J\u0014\u0010\"\u001a\u00020\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017J\b\u0010#\u001a\u00020\u001cH\u0004J\b\u0010$\u001a\u00020\u001cH\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/amazon/geo/mapsv2/settings/BaseSetting;", "DataType", "", "key", "", "title", MetricsConstants.DESCRIPTION, "defValue", "dataStore", "Lcom/amazon/geo/mapsv2/settings/SettingsDataStore;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/amazon/geo/mapsv2/settings/SettingsDataStore;)V", "getKey", "()Ljava/lang/String;", "getTitle", "getDescription", "getDefValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getDataStore", "()Lcom/amazon/geo/mapsv2/settings/SettingsDataStore;", "listeners", "", "Lcom/amazon/geo/mapsv2/settings/SettingListener;", "getListeners", "()Ljava/util/Set;", "getValue", "setValue", "", "value", "(Ljava/lang/Object;)V", "remove", "addListener", "listener", "removeListener", "notifyUpdate", "notifyRemoved", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseSetting<DataType> {
    private final SettingsDataStore dataStore;
    private final DataType defValue;
    private final String description;
    private final String key;
    private final Set<SettingListener<DataType>> listeners;
    private final String title;

    public BaseSetting(String key, String title, String str, DataType datatype, SettingsDataStore dataStore) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.key = key;
        this.title = title;
        this.description = str;
        this.defValue = datatype;
        this.dataStore = dataStore;
        Set<SettingListener<DataType>> setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.listeners = setNewSetFromMap;
    }

    public final void addListener(SettingListener<DataType> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final SettingsDataStore getDataStore() {
        return this.dataStore;
    }

    public final DataType getDefValue() {
        return this.defValue;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getKey() {
        return this.key;
    }

    public final Set<SettingListener<DataType>> getListeners() {
        return this.listeners;
    }

    public final String getTitle() {
        return this.title;
    }

    public abstract DataType getValue();

    public final void notifyRemoved() {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((SettingListener) it.next()).onValueRemoved();
        }
    }

    public final void notifyUpdate() {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((SettingListener) it.next()).onValueChanged(this.key, getValue());
        }
    }

    public final void remove() {
        this.dataStore.removeKey(this.key);
        notifyRemoved();
    }

    public final void removeListener(SettingListener<DataType> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    public abstract void setValue(DataType value);
}
