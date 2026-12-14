package com.amazon.rabbit.android.auth.ageVerification.clients;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MAPAgeSignalsClient.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/auth/ageVerification/clients/PrivacyRegulationsClient;", "", "updateAge", "Landroid/os/Bundle;", "ageSignalResponse", "Lcom/amazon/rabbit/android/auth/ageVerification/clients/AgeSignalResponse;", "(Lcom/amazon/rabbit/android/auth/ageVerification/clients/AgeSignalResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPrivacyRegulationConfig", "Lcom/amazon/rabbit/android/auth/ageVerification/clients/PrivacyRegulations;", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PrivacyRegulationsClient {
    PrivacyRegulations fetchPrivacyRegulationConfig();

    Object updateAge(AgeSignalResponse ageSignalResponse, Continuation<? super Bundle> continuation);
}
