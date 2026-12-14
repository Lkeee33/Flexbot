package com.amazon.accesspoint.security.authentication.model;

import com.amazon.accesspoint.security.message.model.UserMessage;
import com.amazon.accesspoint.security.status.AppSecurityAuthConnectionState;
import io.reactivex.rxjava3.core.Observable;

/* JADX INFO: loaded from: classes22.dex */
public class SessionDataObservable {
    private final Observable<UserMessage> message;
    private final Observable<AppSecurityAuthConnectionState> sessionStateChange;

    public SessionDataObservable(Observable<AppSecurityAuthConnectionState> observable, Observable<UserMessage> observable2) {
        if (observable == null) {
            throw new NullPointerException("sessionStateChange is marked non-null but is null");
        }
        if (observable2 == null) {
            throw new NullPointerException("message is marked non-null but is null");
        }
        this.sessionStateChange = observable;
        this.message = observable2;
    }

    public Observable<UserMessage> getMessage() {
        return this.message;
    }

    public Observable<AppSecurityAuthConnectionState> getSessionStateChange() {
        return this.sessionStateChange;
    }
}
