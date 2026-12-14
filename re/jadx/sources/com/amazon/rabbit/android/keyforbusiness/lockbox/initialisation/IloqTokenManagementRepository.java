package com.amazon.rabbit.android.keyforbusiness.lockbox.initialisation;

import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IloqTokenManagementRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqTokenManagementRepository;", "", "requestNewIlockToken", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqRequestTokenInput;", "receiveIlockInitialisationResult", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult;", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqRequestTokenInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearIlockData", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IloqTokenManagementRepository {
    void clearIlockData();

    Object receiveIlockInitialisationResult(IloqRequestTokenInput iloqRequestTokenInput, Continuation<? super IloqInitialisationResult> continuation);

    void requestNewIlockToken(IloqRequestTokenInput input);
}
