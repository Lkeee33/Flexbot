package com.amazon.rabbit.android.scanner;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes11.dex */
abstract class ScannerAsyncDataUpdate<T> extends AsyncTask<T, Void, String> {
    private final ScannerCallback mScannerCallback;

    public ScannerAsyncDataUpdate(ScannerCallback scannerCallback) {
        this.mScannerCallback = scannerCallback;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.AsyncTask
    public abstract String doInBackground(T... tArr);

    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        ScannerCallback scannerCallback = this.mScannerCallback;
        if (scannerCallback != null) {
            scannerCallback.processBarcode(str);
        }
    }
}
