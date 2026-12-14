package org.maplibre.android.location.engine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes21.dex */
public interface LocationEngineCallback<T> {
    void onFailure(@NonNull Exception exc);

    void onSuccess(T t2);
}
