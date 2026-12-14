package com.amazon.rabbit.android.updater;

import android.os.AsyncTask;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.updater.model.DownloadItemInfoProvider;
import com.amazon.rabbit.android.updater.model.FailedToFetchItemInfoException;
import com.amazon.rabbit.android.util.NetworkUtils;

/* JADX INFO: loaded from: classes12.dex */
public class FetchItemInfoTask extends AsyncTask<Void, String, Integer> {
    private static final String LOG_TAG = "UpdateItemInfoTask";

    @VisibleForTesting
    static final int UPDATE_DISCONNECTED = 3;

    @VisibleForTesting
    static final int UPDATE_FAILED = 2;

    @VisibleForTesting
    static final int UPDATE_SUCCESS = 1;
    private final DownloadItemInfoProvider mDownloadItemInfoProvider;
    private final FetchItemInfoCallback mFetchItemInfoCallback;
    private final NetworkUtils mNetworkUtils;
    private boolean mCanSkip = false;
    private boolean mInterrupted = false;

    public interface FetchItemInfoCallback {
        void canSkipFetch(boolean z2);

        void onFetchDisconnected();

        void onFetchFailure();

        void onFetchProgress();

        void onFetchStart();

        void onFetchSuccess();
    }

    public FetchItemInfoTask(DownloadItemInfoProvider downloadItemInfoProvider, NetworkUtils networkUtils, FetchItemInfoCallback fetchItemInfoCallback) {
        this.mDownloadItemInfoProvider = downloadItemInfoProvider;
        this.mNetworkUtils = networkUtils;
        this.mFetchItemInfoCallback = fetchItemInfoCallback;
    }

    @Override // android.os.AsyncTask
    public Integer doInBackground(Void... voidArr) {
        try {
            publishProgress("dummy");
            this.mDownloadItemInfoProvider.fetchItemInfo();
            return 1;
        } catch (FailedToFetchItemInfoException e2) {
            RLog.w(LOG_TAG, e2);
            if (this.mNetworkUtils.hasDataConnectivity()) {
                RLog.i(LOG_TAG, "Task failed but device has data connectivity");
                return 2;
            }
            RLog.i(LOG_TAG, "Task failed and device does not have data connectivity");
            return 3;
        }
    }

    public void interrupt() {
        this.mInterrupted = true;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Integer num) {
        super.onPostExecute(num);
        if (this.mFetchItemInfoCallback == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            this.mFetchItemInfoCallback.onFetchSuccess();
            return;
        }
        if (iIntValue == 2) {
            this.mFetchItemInfoCallback.onFetchFailure();
        } else if (iIntValue != 3) {
            this.mFetchItemInfoCallback.onFetchFailure();
        } else {
            this.mFetchItemInfoCallback.onFetchDisconnected();
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        FetchItemInfoCallback fetchItemInfoCallback = this.mFetchItemInfoCallback;
        if (fetchItemInfoCallback != null) {
            fetchItemInfoCallback.onFetchStart();
            this.mFetchItemInfoCallback.canSkipFetch(this.mCanSkip);
        }
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(String... strArr) {
        FetchItemInfoCallback fetchItemInfoCallback = this.mFetchItemInfoCallback;
        if (fetchItemInfoCallback != null) {
            fetchItemInfoCallback.onFetchProgress();
        }
    }
}
