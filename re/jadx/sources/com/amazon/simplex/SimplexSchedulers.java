package com.amazon.simplex;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimplexSchedulers.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/simplex/SimplexSchedulers;", "", "<init>", "()V", "immediate", "Lcom/amazon/simplex/SimplexScheduler;", "io", "computation", "main", "executor", "Ljava/util/concurrent/Executor;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimplexSchedulers {
    public static final SimplexSchedulers INSTANCE = new SimplexSchedulers();

    private SimplexSchedulers() {
    }

    public final SimplexScheduler computation() {
        return new SimplexScheduler.ComputationScheduler();
    }

    public final SimplexScheduler executor(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        return new SimplexScheduler.ExecutorScheduler(executor);
    }

    public final SimplexScheduler immediate() {
        return new SimplexScheduler.ImmediateScheduler();
    }

    public final SimplexScheduler io() {
        return new SimplexScheduler.IoScheduler();
    }

    public final SimplexScheduler main() {
        return new SimplexScheduler.MainScheduler();
    }
}
