package com.amazon.rabbit.activityhub.statemachine;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: DocumentService.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/DocumentServiceImpl;", "Lcom/amazon/rabbit/activityhub/statemachine/DocumentService;", "<init>", "()V", "documentsInstance", "Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;", "getDocumentsInstance", "()Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;", "setDocumentsInstance", "(Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;)V", "documents", "getDocuments", "setDocuments", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DocumentServiceImpl implements DocumentService {
    public static final int $stable = 8;
    private ActivityHubDocuments documentsInstance;

    @Override // com.amazon.rabbit.activityhub.statemachine.DocumentService
    /* JADX INFO: renamed from: getDocuments, reason: from getter */
    public ActivityHubDocuments getDocumentsInstance() {
        return this.documentsInstance;
    }

    public final ActivityHubDocuments getDocumentsInstance() {
        return this.documentsInstance;
    }

    @Override // com.amazon.rabbit.activityhub.statemachine.DocumentService
    public void setDocuments(ActivityHubDocuments documents) {
        this.documentsInstance = documents;
    }

    public final void setDocumentsInstance(ActivityHubDocuments activityHubDocuments) {
        this.documentsInstance = activityHubDocuments;
    }
}
