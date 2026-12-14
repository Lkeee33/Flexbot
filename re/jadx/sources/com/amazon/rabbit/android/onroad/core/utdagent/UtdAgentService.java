package com.amazon.rabbit.android.onroad.core.utdagent;

import com.amazon.rabbit.android.business.gating.OlsenUtdGate;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UtdAgentService.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u001c\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/utdagent/UtdAgentService;", "", "recordDao", "Lcom/amazon/rabbit/android/onroad/core/utdagent/UTDAgentRecordDao;", "gate", "Lcom/amazon/rabbit/android/business/gating/OlsenUtdGate;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/utdagent/UTDAgentRecordDao;Lcom/amazon/rabbit/android/business/gating/OlsenUtdGate;)V", "isAutoCompleted", "", "substopId", "", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "isAutoCompletedByTrHash", "trHash", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UtdAgentService {
    private final OlsenUtdGate gate;
    private final UTDAgentRecordDao recordDao;

    @Inject
    public UtdAgentService(UTDAgentRecordDao recordDao, OlsenUtdGate gate) {
        Intrinsics.checkNotNullParameter(recordDao, "recordDao");
        Intrinsics.checkNotNullParameter(gate, "gate");
        this.recordDao = recordDao;
        this.gate = gate;
    }

    public final boolean isAutoCompleted(String substopId, List<TransportRequest> transportRequests) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
        return this.gate.isOlsenUtdCnaEnabled(transportRequests) && this.recordDao.isAutoCompleted(substopId);
    }

    public final boolean isAutoCompletedByTrHash(String trHash, List<TransportRequest> transportRequests) {
        Intrinsics.checkNotNullParameter(trHash, "trHash");
        Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
        return this.gate.isOlsenUtdCnaEnabled(transportRequests) && this.recordDao.isAutoCompletedByTrHash(trHash);
    }
}
