package com.amazon.rabbit.android.eventbus.event;

import com.amazon.rabbit.android.business.tasks.login.LoginResultReason;

/* JADX INFO: loaded from: classes4.dex */
public class LoginResultEvent {
    private final LoginResultReason mLoginResultReason;
    private final LoginResultReasonType mLoginResultReasonType;

    public enum LoginResultReasonType {
        LOGIN_V2
    }

    public LoginResultEvent(LoginResultReason loginResultReason) {
        this.mLoginResultReason = loginResultReason;
        this.mLoginResultReasonType = null;
    }

    public LoginResultEvent(LoginResultReason loginResultReason, LoginResultReasonType loginResultReasonType) {
        this.mLoginResultReason = loginResultReason;
        this.mLoginResultReasonType = loginResultReasonType;
    }

    public LoginResultReason getReason() {
        return this.mLoginResultReason;
    }
}
