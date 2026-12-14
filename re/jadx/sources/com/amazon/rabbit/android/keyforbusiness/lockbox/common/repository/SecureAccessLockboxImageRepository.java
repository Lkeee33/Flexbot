package com.amazon.rabbit.android.keyforbusiness.lockbox.common.repository;

import com.amazon.rabbit.android.keyforbusiness.lockbox.common.Lockbox;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.SecureAccessLockboxImageModel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SecureAccessLockboxImageRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/repository/SecureAccessLockboxImageRepository;", "", "getLockboxImageModel", "Lkotlin/Result;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/SecureAccessLockboxImageModel;", "lockbox", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/Lockbox;", "getLockboxImageModel-gIAlu-s", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/Lockbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessLockboxImageRepository {
    /* JADX INFO: renamed from: getLockboxImageModel-gIAlu-s, reason: not valid java name */
    Object mo16804getLockboxImageModelgIAlus(Lockbox lockbox, Continuation<? super Result<SecureAccessLockboxImageModel>> continuation);
}
