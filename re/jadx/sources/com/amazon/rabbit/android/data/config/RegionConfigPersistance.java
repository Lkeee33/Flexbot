package com.amazon.rabbit.android.data.config;

/* JADX INFO: loaded from: classes3.dex */
public interface RegionConfigPersistance {
    boolean cleanPersistedRegion();

    boolean persistRegion(String str);

    String storedRegion();
}
