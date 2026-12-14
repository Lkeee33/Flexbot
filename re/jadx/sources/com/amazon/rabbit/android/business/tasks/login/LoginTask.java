package com.amazon.rabbit.android.business.tasks.login;

import android.app.Activity;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.MetricKeys;
import com.amazon.rabbit.android.log.metrics.Metrics;

/* JADX INFO: loaded from: classes28.dex */
@Deprecated
public class LoginTask extends AsyncTask<LoginAction, Integer, LoginResultReason> {
    private static final String TAG = "LoginTask";
    private final Activity mActivity;
    private final String mDirectedId;
    private final String mEmail;
    private final LoginManager mLoginManager;
    private final String mPassword;
    private final ResultCallback mResultCallback;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.business.tasks.login.LoginTask$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$business$tasks$login$LoginAction;

        static {
            int[] iArr = new int[LoginAction.values().length];
            $SwitchMap$com$amazon$rabbit$android$business$tasks$login$LoginAction = iArr;
            try {
                iArr[LoginAction.Register.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$business$tasks$login$LoginAction[LoginAction.ForgotPassword.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$business$tasks$login$LoginAction[LoginAction.Login.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface ResultCallback {
        void onLoginTaskPostExecute(LoginResultReason loginResultReason);
    }

    public LoginTask(LoginManager loginManager, Activity activity, ResultCallback resultCallback) {
        this(loginManager, null, null, null, activity, resultCallback);
    }

    public LoginTask(LoginManager loginManager, String str, Activity activity, ResultCallback resultCallback) {
        this(loginManager, str, null, null, activity, resultCallback);
    }

    public LoginTask(LoginManager loginManager, String str, String str2, Activity activity, ResultCallback resultCallback) {
        this(loginManager, null, str, str2, activity, resultCallback);
    }

    @VisibleForTesting
    public LoginTask(LoginManager loginManager, String str, String str2, String str3, Activity activity, ResultCallback resultCallback) {
        this.mLoginManager = loginManager;
        this.mDirectedId = str;
        this.mEmail = str2;
        this.mPassword = str3;
        this.mActivity = activity;
        this.mResultCallback = resultCallback;
    }

    private void recordMetric(String str) {
        MetricEvent metricEventCreateEvent = Metrics.createEvent(MetricKeys.OPERATION_LOGIN_TASK);
        metricEventCreateEvent.incrementCounter(str, 1.0d);
        Metrics.record(metricEventCreateEvent);
    }

    @Override // android.os.AsyncTask
    public LoginResultReason doInBackground(LoginAction... loginActionArr) {
        RLog.i(TAG, "LoginTask doInBackground invoked");
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$business$tasks$login$LoginAction[loginActionArr[0].ordinal()];
        if (i2 == 1) {
            recordMetric(MetricKeys.COUNTER_LOGIN_TASK_REGISTER);
            return this.mLoginManager.createAccountWebview(this.mActivity);
        }
        if (i2 == 2) {
            recordMetric(MetricKeys.COUNTER_LOGIN_TASK_FORGOT_PASSWORD);
            return this.mLoginManager.forgotPassword(this.mActivity);
        }
        if (TextUtils.isEmpty(this.mDirectedId)) {
            recordMetric(MetricKeys.COUNTER_LOGIN_TASK_NEW_LOGIN);
            return this.mLoginManager.login(this.mEmail, this.mPassword, this.mActivity);
        }
        recordMetric(MetricKeys.COUNTER_LOGIN_TASK_ALREADY_LOGGED_IN);
        return this.mLoginManager.login(this.mDirectedId, this.mActivity);
    }

    public String getMDirectedId() {
        return this.mDirectedId;
    }

    public String getMEmail() {
        return this.mEmail;
    }

    public String getMPassword() {
        return this.mPassword;
    }

    @Override // android.os.AsyncTask
    public void onCancelled(LoginResultReason loginResultReason) {
        super.onCancelled(loginResultReason);
        RLog.i(TAG, "LoginTask onCancelled invoked");
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(LoginResultReason loginResultReason) {
        RLog.i(TAG, "LoginTask onPostExecute invoked");
        this.mResultCallback.onLoginTaskPostExecute(loginResultReason);
    }
}
