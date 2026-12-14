package com.amplifyframework.storage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public enum StorageChannelEventName {
    UPLOAD_ERROR("upload_error"),
    UPLOAD_STATE("upload_state"),
    DOWNLOAD_ERROR("download_error"),
    DOWNLOAD_STATE("download_state");

    private final String hubEventName;

    StorageChannelEventName(String str) {
        Objects.requireNonNull(str);
        this.hubEventName = str;
    }

    @NonNull
    public static StorageChannelEventName fromString(@Nullable String str) {
        for (StorageChannelEventName storageChannelEventName : values()) {
            if (storageChannelEventName.toString().equals(str)) {
                return storageChannelEventName;
            }
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Storage category does not publish any Hub event with name = ", str));
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.hubEventName;
    }
}
