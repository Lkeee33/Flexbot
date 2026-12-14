package com.amazon.rabbit.android.accessinformation.api.lockbox;

import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecureAccessLockboxLocalStateMachineBundlesProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/lockbox/SecureAccessLockboxLocalStateMachineBundlesProvider;", "", "localBundles", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "getLocalBundles", "()Ljava/util/List;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessLockboxLocalStateMachineBundlesProvider {
    List<LocalStateMachineBundle> getLocalBundles();
}
