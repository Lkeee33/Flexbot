package io.ktor.utils.io.jvm.javaio;

import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: Blocking.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OutputAdapter$loop$1 extends BlockingAdapter {
    public final /* synthetic */ OutputAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutputAdapter$loop$1(Job job, OutputAdapter outputAdapter) {
        super(job);
        this.this$0 = outputAdapter;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:24:0x0043, B:26:0x0053, B:29:0x0059, B:39:0x007c, B:41:0x0082, B:44:0x0098, B:45:0x0099, B:47:0x009d, B:20:0x003b), top: B:64:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[Catch: all -> 0x002e, PHI: r7 r8
      0x0059: PHI (r7v5 'this' io.ktor.utils.io.jvm.javaio.OutputAdapter$loop$1) = 
      (r7v10 'this' io.ktor.utils.io.jvm.javaio.OutputAdapter$loop$1)
      (r7v11 'this' io.ktor.utils.io.jvm.javaio.OutputAdapter$loop$1)
     binds: [B:27:0x0056, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r8v4 java.lang.Object) = (r8v16 java.lang.Object), (r8v1 java.lang.Object) binds: [B:27:0x0056, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:24:0x0043, B:26:0x0053, B:29:0x0059, B:39:0x007c, B:41:0x0082, B:44:0x0098, B:45:0x0099, B:47:0x009d, B:20:0x003b), top: B:64:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007c A[Catch: all -> 0x002e, TRY_ENTER, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:24:0x0043, B:26:0x0053, B:29:0x0059, B:39:0x007c, B:41:0x0082, B:44:0x0098, B:45:0x0099, B:47:0x009d, B:20:0x003b), top: B:64:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:24:0x0043, B:26:0x0053, B:29:0x0059, B:39:0x007c, B:41:0x0082, B:44:0x0098, B:45:0x0099, B:47:0x009d, B:20:0x003b), top: B:64:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:24:0x0043, B:26:0x0053, B:29:0x0059, B:39:0x007c, B:41:0x0082, B:44:0x0098, B:45:0x0099, B:47:0x009d, B:20:0x003b), top: B:64:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0099 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:24:0x0043, B:26:0x0053, B:29:0x0059, B:39:0x007c, B:41:0x0082, B:44:0x0098, B:45:0x0099, B:47:0x009d, B:20:0x003b), top: B:64:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x009d A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:24:0x0043, B:26:0x0053, B:29:0x0059, B:39:0x007c, B:41:0x0082, B:44:0x0098, B:45:0x0099, B:47:0x009d, B:20:0x003b), top: B:64:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0097 -> B:23:0x0042). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x009b -> B:23:0x0042). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b1 -> B:23:0x0042). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.io.jvm.javaio.BlockingAdapter
    public final java.lang.Object loop(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.javaio.OutputAdapter$loop$1.loop(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
