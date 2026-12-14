package com.withpersona.sdk2.inquiry.tracking;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@DebugMetadata(c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventUtilsKt$obfuscatePayload$aesCipher$1", f = "TrackingEventUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class TrackingEventUtilsKt$obfuscatePayload$aesCipher$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Cipher>, Object> {
    public final /* synthetic */ SecretKeySpec $aesKey;
    public final /* synthetic */ byte[] $iv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingEventUtilsKt$obfuscatePayload$aesCipher$1(SecretKeySpec secretKeySpec, byte[] bArr, Continuation<? super TrackingEventUtilsKt$obfuscatePayload$aesCipher$1> continuation) {
        super(2, continuation);
        this.$aesKey = secretKeySpec;
        this.$iv = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrackingEventUtilsKt$obfuscatePayload$aesCipher$1(this.$aesKey, this.$iv, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Cipher> continuation) {
        return ((TrackingEventUtilsKt$obfuscatePayload$aesCipher$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.$aesKey, new GCMParameterSpec(128, this.$iv));
        return cipher;
    }
}
