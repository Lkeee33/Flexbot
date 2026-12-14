package com.amazon.driversafety.enforcement;

import com.amazon.rabbit.android.data.manager.ReactiveSessionRepository;
import com.amazon.rabbit.tsms.Session;
import com.amazon.safeguard.enforcement.config.DutySessionProvider;
import javax.inject.Inject;
import javax.inject.Singleton;
import k.Y$$ExternalSyntheticLambda19;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DutySessionProviderImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/driversafety/enforcement/DutySessionProviderImpl;", "Lcom/amazon/safeguard/enforcement/config/DutySessionProvider;", "sessionRepository", "Lcom/amazon/rabbit/android/data/manager/ReactiveSessionRepository;", "<init>", "(Lcom/amazon/rabbit/android/data/manager/ReactiveSessionRepository;)V", "sessionIdState", "Lkotlinx/coroutines/flow/StateFlow;", "", "getSessionIdState", "()Lkotlinx/coroutines/flow/StateFlow;", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DutySessionProviderImpl implements DutySessionProvider {
    private final StateFlow<String> sessionIdState;

    @Inject
    public DutySessionProviderImpl(ReactiveSessionRepository sessionRepository) {
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        this.sessionIdState = StateFlowKt.mapStateFlow(sessionRepository.getSession(), new Y$$ExternalSyntheticLambda19(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sessionIdState$lambda$0(Session session) {
        if (session != null) {
            return session.sessionId;
        }
        return null;
    }

    @Override // com.amazon.safeguard.enforcement.config.DutySessionProvider
    public StateFlow<String> getSessionIdState() {
        return this.sessionIdState;
    }
}
