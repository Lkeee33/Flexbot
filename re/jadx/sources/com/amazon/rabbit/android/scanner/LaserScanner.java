package com.amazon.rabbit.android.scanner;

/* JADX INFO: loaded from: classes11.dex */
public interface LaserScanner {
    void closeScanner();

    void initializeScanner(ScannerCallback scannerCallback);

    void pauseScanner();

    void resumeScanner();
}
