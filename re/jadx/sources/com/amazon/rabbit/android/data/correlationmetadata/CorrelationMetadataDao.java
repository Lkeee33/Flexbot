package com.amazon.rabbit.android.data.correlationmetadata;

import com.amazon.rabbit.android.data.correlationmetadata.model.ActionType;
import com.amazon.rabbit.android.data.correlationmetadata.model.CorrelationMetadata;
import com.amazon.rabbit.android.data.correlationmetadata.model.CorrelationStatus;
import com.amazon.rabbit.android.data.dao.EncryptedDatabase;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface CorrelationMetadataDao extends EncryptedDatabase {
    List<String> getAllCorrelationIds(ActionType actionType);

    List<CorrelationMetadata> getAllCorrelationMetadata();

    void updateCorrelationMetadata(List<CorrelationMetadata> list);

    void updateCorrelationStatus(String str, CorrelationStatus correlationStatus);

    int updateCorrelationStatusBatch(List<String> list, CorrelationStatus correlationStatus);

    int updateDspReorderStopsToAcknowledged();
}
