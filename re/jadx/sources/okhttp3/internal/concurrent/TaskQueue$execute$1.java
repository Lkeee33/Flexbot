package okhttp3.internal.concurrent;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: TaskQueue.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class TaskQueue$execute$1 extends Task {
    public final /* synthetic */ Function0 $block;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskQueue$execute$1(String str, boolean z2, Function0 function0) {
        super(str, z2);
        this.$block = function0;
    }

    @Override // okhttp3.internal.concurrent.Task
    public final long runOnce() {
        this.$block.invoke();
        return -1L;
    }
}
