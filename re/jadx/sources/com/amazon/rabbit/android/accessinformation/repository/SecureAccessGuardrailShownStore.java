package com.amazon.rabbit.android.accessinformation.repository;

import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecureAccessGuardrailShownStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/SecureAccessGuardrailShownStore;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "getDialogWasShown", "", "stopId", "", "setDialogWasShown", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessGuardrailShownStore extends SecureAccessPreferences {
    boolean getDialogWasShown(String stopId);

    void setDialogWasShown(String stopId);
}
