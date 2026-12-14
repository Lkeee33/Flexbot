package com.amazon.identity.auth.device.api;

import android.content.Context;
import android.os.Bundle;
import com.amazon.fireos.sdk.annotations.FireOsSdk;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface AppFeatureProvider {

    /* JADX INFO: compiled from: DCP */
    public interface PermissionFeatureProvider extends AppFeatureProvider {
        @FireOsSdk
        void requestForPermission(Context context, String str, Bundle bundle, Callback callback);
    }

    /* JADX INFO: compiled from: DCP */
    public interface WeblabFeatureProvider extends AppFeatureProvider {
        @FireOsSdk
        Map<String, String> getAllRegisteredWeblabs();

        @FireOsSdk
        String getTreatmentWithTrigger(String str, String str2);

        @FireOsSdk
        String getTreatmentWithoutTrigger(String str, String str2);
    }
}
