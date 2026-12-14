package com.amazon.weblab.logging;

import com.amazon.weblab.util.AmazonWeblabLog;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IWeblabLogger.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/amazon/weblab/logging/IWeblabLogger;", "", "logs", "", "", "Lcom/amazon/weblab/util/AmazonWeblabLog;", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IWeblabLogger {
    void logs(List<AmazonWeblabLog> logs);
}
