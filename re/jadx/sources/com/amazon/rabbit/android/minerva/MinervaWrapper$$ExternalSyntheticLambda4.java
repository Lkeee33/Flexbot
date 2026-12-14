package com.amazon.rabbit.android.minerva;

import android.net.Uri;
import androidx.activity.result.ActivityResultCallback;
import com.amazon.minerva.client.thirdparty.compliance.UserControlVerifier;
import com.withpersona.sdk2.inquiry.launchers.DocumentSelectLauncherModuleKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class MinervaWrapper$$ExternalSyntheticLambda4 implements UserControlVerifier, ActivityResultCallback {
    public static String m(StringBuilder sb, Object obj, char c2) {
        sb.append(obj);
        sb.append(c2);
        return sb.toString();
    }

    public static KSerializer m(int i2, String str, String str2, SerializersModule serializersModule, KType kType) {
        Intrinsics.reifiedOperationMarker(i2, str);
        MagicApiIntrinsics.voidMagicApiCall(str2);
        return SerializersKt.serializer(serializersModule, kType);
    }

    @Override // com.amazon.minerva.client.thirdparty.compliance.UserControlVerifier
    public boolean isUsageCollectionEnabled() {
        return MinervaWrapper.amazonMinervaV2$lambda$3();
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        DocumentSelectLauncherModuleKt.createOpenDocumentLauncher$lambda$0((Uri) obj);
    }
}
