package com.amazon.rabbit.lasthundredyards.models;

import java.util.Set;
import kotlin.Metadata;
import org.bouncycastle.crypto.CryptoServicesPermission;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/Job;", "", "state", "Lcom/amazon/rabbit/lasthundredyards/models/JobState;", "getState", "()Lcom/amazon/rabbit/lasthundredyards/models/JobState;", CryptoServicesPermission.CONSTRAINTS, "", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "getConstraints", "()Ljava/util/Set;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Job {
    Set<JobConstraint> getConstraints();

    JobState getState();
}
