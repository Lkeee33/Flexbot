package com.amazon.rabbit.android.onroad.core.utdagent;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: UTDAgentRecordDao.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\b\u001a\u00020\u0005H&J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\n\u001a\u00020\u0005H&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\f\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0011\u001a\u00020\u000eH&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0005H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/utdagent/UTDAgentRecordDao;", "", "getByRequestId", "Lcom/amazon/rabbit/android/onroad/core/utdagent/UTDAgentRecord;", "requestId", "", "getByStopId", "", "stopId", "getBySubstopId", "substopId", "getByTrHash", "trHash", "upsert", "", "record", "remove", "removeAll", "isAutoCompleted", "", "isAutoCompletedByTrHash", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UTDAgentRecordDao {
    UTDAgentRecord getByRequestId(String requestId);

    List<UTDAgentRecord> getByStopId(String stopId);

    List<UTDAgentRecord> getBySubstopId(String substopId);

    List<UTDAgentRecord> getByTrHash(String trHash);

    boolean isAutoCompleted(String substopId);

    boolean isAutoCompletedByTrHash(String trHash);

    void remove(String requestId);

    void removeAll();

    void upsert(UTDAgentRecord record);
}
