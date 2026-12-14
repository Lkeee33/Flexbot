package com.amazon.rabbit.android.metrics.dcm;

/* JADX INFO: loaded from: classes28.dex */
public interface IDcmEvent {
    void clear();

    String getSource();

    void incrementCounter(String str, double d2);

    void startTimer(String str);

    void stopTimer(String str);
}
