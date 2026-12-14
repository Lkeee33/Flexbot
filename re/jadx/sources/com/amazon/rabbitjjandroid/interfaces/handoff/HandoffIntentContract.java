package com.amazon.rabbitjjandroid.interfaces.handoff;

import com.amazon.rabbitjj.jackjack.JJHandoffIntentSimulator;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: HandoffIntentContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u001e\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentContract;", "", JJHandoffIntentSimulator.EXTRA_INTENT_ID, "", "getIntentId", "()Ljava/lang/String;", "workflowType", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffWorkflowType;", "getWorkflowType", "()Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffWorkflowType;", "stopId", "getStopId", "substopId", "getSubstopId", "contextParams", "", "getContextParams", "()Ljava/util/Map;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "getTimestamp", "()J", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HandoffIntentContract {
    Map<String, String> getContextParams();

    String getIntentId();

    String getStopId();

    String getSubstopId();

    long getTimestamp();

    HandoffWorkflowType getWorkflowType();
}
