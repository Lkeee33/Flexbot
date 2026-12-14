package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.orchestrator;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorViewState;", "", "<init>", "()V", "Idle", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorViewState$Idle;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CustomerReturnOrchestratorViewState {

    /* JADX INFO: compiled from: CustomerReturnOrchestratorInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorViewState$Idle;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/orchestrator/CustomerReturnOrchestratorViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends CustomerReturnOrchestratorViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return 494906260;
        }

        public String toString() {
            return "Idle";
        }
    }

    private CustomerReturnOrchestratorViewState() {
    }

    public /* synthetic */ CustomerReturnOrchestratorViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
