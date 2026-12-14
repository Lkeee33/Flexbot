package com.amazon.rabbit.android.accessinformation.repository;

import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import kotlin.Metadata;

/* JADX INFO: compiled from: StopSecureAccessUnlockClickStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/StopSecureAccessUnlockClickStore;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "getButtonWasClicked", "", "stopId", "", "getButtonWasClickedOnAccessPoint", "acuId", "setButtonWasClicked", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StopSecureAccessUnlockClickStore extends SecureAccessPreferences {
    boolean getButtonWasClicked(String stopId);

    boolean getButtonWasClickedOnAccessPoint(String stopId, String acuId);

    void setButtonWasClicked(String stopId, String acuId);
}
