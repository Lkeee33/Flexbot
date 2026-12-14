package com.amazon.rabbit.platform.datastore;

import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import com.amazon.rabbit.platform.scope.Scope;
import com.amazon.rabbit.platform.tasks.taskhandlers.RabbitDatastoreDeleteInput;
import com.amazon.rabbit.platform.tasks.taskhandlers.RabbitDatastoreSelectInput;
import com.amazon.rabbit.platform.tasks.taskhandlers.RabbitDatastoreSelectOutput;
import com.amazon.rabbit.platform.tasks.taskhandlers.RabbitDatastoreUpsertInput;
import kotlin.Metadata;

/* JADX INFO: compiled from: DataStore.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/datastore/DataStore;", "", "select", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitDatastoreSelectOutput;", "query", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitDatastoreSelectInput;", "scope", "Lcom/amazon/rabbit/platform/scope/Scope;", "upsert", "", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitDatastoreUpsertInput;", CorrelationIdMetricsHelper.ATTRIBUTE_DELETE, "Lcom/amazon/rabbit/platform/tasks/taskhandlers/RabbitDatastoreDeleteInput;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataStore {
    void delete(RabbitDatastoreDeleteInput query, Scope scope);

    RabbitDatastoreSelectOutput select(RabbitDatastoreSelectInput query, Scope scope);

    void upsert(RabbitDatastoreUpsertInput query, Scope scope);
}
