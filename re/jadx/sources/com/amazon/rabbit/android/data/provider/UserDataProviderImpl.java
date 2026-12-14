package com.amazon.rabbit.android.data.provider;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.widgets.homescreen.data.UserDataProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: UserDataProviderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/data/provider/UserDataProviderImpl;", "Lcom/amazon/rabbit/widgets/homescreen/data/UserDataProvider;", "<init>", "()V", "_userData", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/amazon/rabbit/widgets/homescreen/data/UserDataProvider$UserData;", "userData", "Lkotlinx/coroutines/flow/StateFlow;", "getUserData", "()Lkotlinx/coroutines/flow/StateFlow;", "setUserData", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserDataProviderImpl implements UserDataProvider {
    public static final int $stable = 8;
    private final MutableStateFlow<UserDataProvider.UserData> _userData;
    private final StateFlow<UserDataProvider.UserData> userData;

    public UserDataProviderImpl() {
        MutableStateFlow<UserDataProvider.UserData> MutableStateFlow = StateFlowKt.MutableStateFlow(new UserDataProvider.UserData("", "", "", "", ""));
        this._userData = MutableStateFlow;
        this.userData = FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.amazon.rabbit.widgets.homescreen.data.UserDataProvider
    public StateFlow<UserDataProvider.UserData> getUserData() {
        return this.userData;
    }

    @Override // com.amazon.rabbit.widgets.homescreen.data.UserDataProvider
    public void setUserData(UserDataProvider.UserData userData) {
        Intrinsics.checkNotNullParameter(userData, "userData");
        this._userData.setValue(userData);
    }
}
