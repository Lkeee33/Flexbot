package com.amazon.switchyard.mads.sdk.downloader;

import android.content.SharedPreferences;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.amazon.switchyard.mads.sdk.model.PatchDownloadInfo;

/* JADX INFO: loaded from: classes18.dex */
class PatchStatusRecorder {
    private final SharedPreferences mSharedPreferences;

    public PatchStatusRecorder(SharedPreferences sharedPreferences) {
        this.mSharedPreferences = sharedPreferences;
    }

    public boolean hasPatchBeenAttempted(PatchDownloadInfo patchDownloadInfo) {
        return this.mSharedPreferences.getString(MadsConstants.PREVIOUS_PATCH_ATTEMPT_FROM_VERSION, "").equals(patchDownloadInfo.getFromVersion()) && this.mSharedPreferences.getString(MadsConstants.PREVIOUS_PATCH_ATTEMPT_TO_VERSION, "").equals(patchDownloadInfo.getToVersion());
    }

    public void recordPatchAttempt(PatchDownloadInfo patchDownloadInfo) {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(MadsConstants.PREVIOUS_PATCH_ATTEMPT_FROM_VERSION, patchDownloadInfo.getFromVersion());
        editorEdit.putString(MadsConstants.PREVIOUS_PATCH_ATTEMPT_TO_VERSION, patchDownloadInfo.getToVersion());
        editorEdit.apply();
    }
}
