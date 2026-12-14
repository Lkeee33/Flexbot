package com.amazon.device.utils.det;

/* JADX INFO: loaded from: classes23.dex */
public interface StatusNotifier {
    void broadcastOffloadStatus(CharSequence charSequence);

    void broadcastUploadStatus(CharSequence charSequence);

    void broadcastUploadTag(CharSequence charSequence);

    void fireNotification(CharSequence charSequence, int i2);

    void updateFilesCount(int i2);

    void updateProgress(int i2);
}
