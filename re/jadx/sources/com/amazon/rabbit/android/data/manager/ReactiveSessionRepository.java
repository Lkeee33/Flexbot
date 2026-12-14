package com.amazon.rabbit.android.data.manager;

import com.amazon.rabbit.tsms.Session;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ReactiveSessionRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/ReactiveSessionRepository;", "", "session", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/tsms/Session;", "getSession", "()Lkotlinx/coroutines/flow/StateFlow;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReactiveSessionRepository {
    StateFlow<Session> getSession();
}
