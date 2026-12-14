package com.amazon.rabbit.lasthundredyards.models;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ServiceJob;", "Lcom/amazon/rabbit/lasthundredyards/models/Job;", "method", "Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod;", "getMethod", "()Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod;", "instructions", "", "", "getInstructions", "()Ljava/util/List;", "state", "Lcom/amazon/rabbit/lasthundredyards/models/JobState;", "getState", "()Lcom/amazon/rabbit/lasthundredyards/models/JobState;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ServiceJob extends Job {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static JobState getState(ServiceJob serviceJob) {
            return ServiceJob.super.getState();
        }
    }

    List<String> getInstructions();

    ServiceJobMethod getMethod();

    @Override // com.amazon.rabbit.lasthundredyards.models.Job
    default JobState getState() {
        return JobState.PENDING;
    }
}
