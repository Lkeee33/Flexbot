package com.amazon.rabbit.activityhub.statemachine;

import kotlin.Metadata;

/* JADX INFO: compiled from: DocumentService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/DocumentService;", "", "documents", "Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;", "getDocuments", "()Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;", "setDocuments", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DocumentService {
    ActivityHubDocuments getDocuments();

    void setDocuments(ActivityHubDocuments documents);
}
