package com.amazon.rabbit.android.minerva;

import androidx.activity.result.ActivityResultCallback;
import com.amazon.minerva.client.thirdparty.compliance.ChildProfileVerifier;
import com.withpersona.sdk2.inquiry.launchers.DocumentLaunchersModuleKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class MinervaWrapper$$ExternalSyntheticLambda3 implements ChildProfileVerifier, ActivityResultCallback {
    public static String m(String str, char c2, String str2) {
        return str + c2 + str2;
    }

    public static String m(String str, String str2, char c2) {
        return str + str2 + c2;
    }

    @Override // com.amazon.minerva.client.thirdparty.compliance.ChildProfileVerifier
    public boolean isChildProfile() {
        return MinervaWrapper.amazonMinervaV2$lambda$2();
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        DocumentLaunchersModuleKt.createTakePictureLauncher$lambda$0(((Boolean) obj).booleanValue());
    }
}
