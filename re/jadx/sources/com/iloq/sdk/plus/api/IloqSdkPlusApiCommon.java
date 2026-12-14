package com.iloq.sdk.plus.api;

import com.iloq.sdk.plus.api.data.ApiResult;
import com.iloq.sdk.plus.api.data.DeviceRegistrationState;
import com.iloq.sdk.plus.api.data.EnvironmentSetup;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes16.dex */
public interface IloqSdkPlusApiCommon {
    Object registerDevice(String str, String str2, boolean z2, Continuation<? super ApiResult<? extends DeviceRegistrationState>> continuation);

    Object removeAllUserData(Continuation<? super Unit> continuation);

    Object setUser(String str, Continuation<? super ApiResult<Unit>> continuation);

    Unit setupEnvironment(EnvironmentSetup environmentSetup);

    Object updateCustomerSystemData(String str, Continuation<? super ApiResult<Unit>> continuation);

    Object updateCustomerSystems(String str, Continuation<? super ApiResult<Unit>> continuation);
}
