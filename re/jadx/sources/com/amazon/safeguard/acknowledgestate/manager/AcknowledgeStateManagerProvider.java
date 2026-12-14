package com.amazon.safeguard.acknowledgestate.manager;

import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.amazon.safeguard.acknowledgestate.model.AcknowledgeModel;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: AcknowledgeStateManagerProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/acknowledgestate/manager/AcknowledgeStateManagerProvider;", "", "currentAcknowledgeState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/safeguard/acknowledgestate/model/AcknowledgeModel;", "getCurrentAcknowledgeState", "()Lkotlinx/coroutines/flow/StateFlow;", AttestationMetricValue.FLOW_RESET, "", "acknowledged", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "acknowledge-state-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AcknowledgeStateManagerProvider {
    void acknowledged(long timestamp);

    StateFlow<AcknowledgeModel> getCurrentAcknowledgeState();

    void reset();
}
