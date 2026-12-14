package com.amazon.rabbit.android.shared.location;

import com.amazon.location.model.Location;

/* JADX INFO: loaded from: classes11.dex */
public interface LocationCallbackNotifier {
    void notifyAll(Location location);

    void registerCallback(LocationCallback locationCallback);

    void unregisterCallback(LocationCallback locationCallback);
}
