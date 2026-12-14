package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.session;

import com.amazonaws.mobileconnectors.amazonmobileanalytics.SessionClient;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface InternalSessionClient extends SessionClient {
    void startSession();

    void stopSession();
}
