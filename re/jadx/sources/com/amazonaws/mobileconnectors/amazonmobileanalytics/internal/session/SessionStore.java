package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.session;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface SessionStore {
    Session getSession();

    void storeSession(Session session);
}
