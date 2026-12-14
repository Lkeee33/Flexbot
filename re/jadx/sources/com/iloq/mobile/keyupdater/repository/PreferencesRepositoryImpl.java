package com.iloq.mobile.keyupdater.repository;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferencesRepositoryImpl.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class PreferencesRepositoryImpl implements PreferencesRepository {
    public final DataStore<Preferences> dataStore;

    public PreferencesRepositoryImpl(DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
    }
}
