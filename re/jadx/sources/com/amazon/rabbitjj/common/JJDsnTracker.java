package com.amazon.rabbitjj.common;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: JJDsnTracker.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&R\u001a\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/common/JJDsnTracker;", "", "update", "", "dsn", "", "dsnFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getDsnFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JJDsnTracker {
    StateFlow<String> getDsnFlow();

    void update(String dsn);
}
