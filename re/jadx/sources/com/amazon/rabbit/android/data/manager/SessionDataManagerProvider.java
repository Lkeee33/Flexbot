package com.amazon.rabbit.android.data.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.model.SessionWrapper;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: compiled from: SessionDataManagerProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Singleton
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/SessionDataManagerProvider;", "Lcom/amazon/rabbit/android/data/manager/DataManagerProvider;", "Lcom/amazon/rabbit/android/data/model/SessionWrapper;", "<init>", "()V", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SessionDataManagerProvider extends DataManagerProvider<SessionWrapper> {
    public static final int $stable = 0;

    @Inject
    public SessionDataManagerProvider() {
    }
}
