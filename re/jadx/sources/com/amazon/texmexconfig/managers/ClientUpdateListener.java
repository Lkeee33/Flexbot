package com.amazon.texmexconfig.managers;

import com.amazon.texmexconfig.models.ResponseTypes;

/* JADX INFO: loaded from: classes18.dex */
public interface ClientUpdateListener {
    void onError(ResponseTypes responseTypes, String str);

    void onSuccess(ResponseTypes responseTypes);
}
