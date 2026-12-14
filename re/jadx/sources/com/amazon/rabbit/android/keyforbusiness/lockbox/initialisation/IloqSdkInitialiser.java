package com.amazon.rabbit.android.keyforbusiness.lockbox.initialisation;

import com.amazon.nebulasdk.operationmanagers.IloqAccessPointConfiguration;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IloqSdkInitialiser.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqSdkInitialiser;", "", "initialiseSdk", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqRequestTokenInput;", "iloqConfiguration", "Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", "taskId", "", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqRequestTokenInput;Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IloqSdkInitialiser {
    Object initialiseSdk(IloqRequestTokenInput iloqRequestTokenInput, IloqAccessPointConfiguration iloqAccessPointConfiguration, String str, Continuation<? super IloqInitialisationResult> continuation);
}
