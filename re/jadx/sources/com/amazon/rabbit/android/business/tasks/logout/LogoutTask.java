package com.amazon.rabbit.android.business.tasks.logout;

import android.os.AsyncTask;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class LogoutTask extends AsyncTask<Void, Integer, Boolean> {
    private static final String LOG_TAG = "LogoutTask";
    private LogoutManager mLogoutTaskManager;
    protected ResultCallback resultCallback;

    public interface ResultCallback {
        void onLogoutTaskPostExecute(boolean z2);
    }

    @Inject
    public LogoutTask(LogoutManager logoutManager) {
        this.mLogoutTaskManager = logoutManager;
    }

    @Override // android.os.AsyncTask
    public Boolean doInBackground(Void... voidArr) {
        return Boolean.valueOf(this.mLogoutTaskManager.logout());
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean bool) {
        ResultCallback resultCallback = this.resultCallback;
        if (resultCallback != null) {
            resultCallback.onLogoutTaskPostExecute(bool.booleanValue());
        }
    }

    public void setResultCallback(ResultCallback resultCallback) {
        this.resultCallback = resultCallback;
    }
}
