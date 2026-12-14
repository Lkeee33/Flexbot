package com.withpersona.sdk2.inquiry.shared;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* JADX INFO: compiled from: AdapterHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ViewTypeManager;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicInteger;", "viewTypeGeneratorCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ViewTypeManager {
    public static final ViewTypeManager INSTANCE = new ViewTypeManager();
    private static AtomicInteger viewTypeGeneratorCount = new AtomicInteger(0);

    private ViewTypeManager() {
    }

    public static ViewTypeGenerator create() {
        return new ViewTypeGenerator((viewTypeGeneratorCount.getAndIncrement() * 4096) + 268435456);
    }
}
