package com.google.crypto.tink.aead;

import android.view.View;
import com.amazon.rabbit.android.log.RLog;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.squareup.workflow1.ui.ViewRegistryKt$buildView$1$2$1;
import com.squareup.workflow1.ui.ViewStarter;
import com.squareup.workflow1.ui.backstack.BackStackContainer;
import java.security.GeneralSecurityException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class AesGcmProtoSerialization$$ExternalSyntheticLambda1 implements ParametersParser.ParametersParsingFunction, ViewStarter {
    public static String m(GeneralSecurityException generalSecurityException, StringBuilder sb) {
        sb.append(generalSecurityException.getMessage());
        return sb.toString();
    }

    public static RequestBody$Companion$toRequestBody$2 m(MediaType.Companion companion, String str, RequestBody.Companion companion2, String str2) {
        companion.getClass();
        MediaType mediaType = MediaType.Companion.parse(str);
        companion2.getClass();
        return RequestBody.Companion.create(str2, mediaType);
    }

    public static void m(String str, String str2, String str3, Throwable th) {
        RLog.i(str3, str + str2, th);
    }

    public static boolean m(String str, String str2, String str3) {
        return Intrinsics.areEqual(str3, str + str2);
    }

    @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
    public Parameters parseParameters(Serialization serialization) {
        return AesGcmProtoSerialization.parseParameters((ProtoParametersSerialization) serialization);
    }

    @Override // com.squareup.workflow1.ui.ViewStarter
    public void startView(View view, ViewRegistryKt$buildView$1$2$1.AnonymousClass1 anonymousClass1) {
        BackStackContainer.m20794update$lambda2(view, anonymousClass1);
    }
}
