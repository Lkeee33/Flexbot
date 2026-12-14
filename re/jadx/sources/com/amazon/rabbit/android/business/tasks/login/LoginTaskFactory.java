package com.amazon.rabbit.android.business.tasks.login;

import android.app.Activity;
import javax.inject.Inject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LoginTaskFactory {
    private final Provider<LoginManager> loginManagerProvider;

    @Inject
    public LoginTaskFactory(Provider<LoginManager> provider) {
        this.loginManagerProvider = provider;
    }

    public LoginTask create(Activity activity, LoginTask.ResultCallback resultCallback) {
        return new LoginTask(this.loginManagerProvider.get(), activity, resultCallback);
    }

    public LoginTask create(String str, Activity activity, LoginTask.ResultCallback resultCallback) {
        return new LoginTask(this.loginManagerProvider.get(), str, activity, resultCallback);
    }

    public LoginTask create(String str, String str2, Activity activity, LoginTask.ResultCallback resultCallback) {
        return new LoginTask(this.loginManagerProvider.get(), str, str2, activity, resultCallback);
    }
}
