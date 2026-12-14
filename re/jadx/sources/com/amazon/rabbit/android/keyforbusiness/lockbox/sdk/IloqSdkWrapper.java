package com.amazon.rabbit.android.keyforbusiness.lockbox.sdk;

import android.content.Intent;
import android.nfc.Tag;
import androidx.annotation.CheckResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: IloqSdkWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b`\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\bH'¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqSdkWrapper;", "", "setupEnvironment", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqOperationResult;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUser", "accessToken", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDevice", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqDeviceRegistrationState;", "customerSystemId", "forceRegistration", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCustomerSystemData", "updateCustomerSystems", "removeAllUserData", "openLock", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult;", "tag", "Landroid/nfc/Tag;", "intent", "Landroid/content/Intent;", "openTime", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IloqSdkWrapper {
    @CheckResult
    Flow<IloqLockOpenResult> openLock(Tag tag, Intent intent, int openTime, String accessToken);

    @CheckResult
    Object registerDevice(String str, String str2, boolean z2, Continuation<? super IloqOperationResult<? extends IloqDeviceRegistrationState>> continuation);

    @CheckResult
    Object removeAllUserData(Continuation<? super IloqOperationResult<Unit>> continuation);

    @CheckResult
    Object setUser(String str, Continuation<? super IloqOperationResult<Unit>> continuation);

    @CheckResult
    Object setupEnvironment(Continuation<? super IloqOperationResult<Unit>> continuation);

    @CheckResult
    Object updateCustomerSystemData(String str, Continuation<? super IloqOperationResult<Unit>> continuation);

    @CheckResult
    Object updateCustomerSystems(String str, Continuation<? super IloqOperationResult<Unit>> continuation);
}
