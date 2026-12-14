package com.amazon.rabbit.android.lse;

import androidx.lifecycle.LifecycleOwner;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: LSEContextProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lse/LSEModeStateProvider;", "", "isLSEModeEnabled", "", "isLSEModeAndFreeSessionEnabled", "resetLSEModeState", "", "observeLSEModeChanges", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_OWNER, "Landroidx/lifecycle/LifecycleOwner;", "observer", "Lcom/amazon/rabbit/android/lse/LSEModeChangeListener;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LSEModeStateProvider {
    boolean isLSEModeAndFreeSessionEnabled();

    boolean isLSEModeEnabled();

    void observeLSEModeChanges(LifecycleOwner owner, LSEModeChangeListener observer);

    void resetLSEModeState();
}
