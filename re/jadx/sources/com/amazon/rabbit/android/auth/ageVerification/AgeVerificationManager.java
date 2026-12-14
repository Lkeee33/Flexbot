package com.amazon.rabbit.android.auth.ageVerification;

import com.amazon.rabbit.android.auth.constants.AgeRange;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: AgeVerificationManager.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/auth/ageVerification/AgeVerificationManager;", "", "refreshAge", "", "userAge", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/android/auth/constants/AgeRange;", "getUserAge", "()Lkotlinx/coroutines/flow/StateFlow;", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AgeVerificationManager {
    StateFlow<AgeRange> getUserAge();

    void refreshAge();
}
