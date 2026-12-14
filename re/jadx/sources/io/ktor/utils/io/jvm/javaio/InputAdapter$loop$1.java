package io.ktor.utils.io.jvm.javaio;

import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: Blocking.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class InputAdapter$loop$1 extends BlockingAdapter {
    public final /* synthetic */ InputAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputAdapter$loop$1(Job job, InputAdapter inputAdapter) {
        super(job);
        this.this$0 = inputAdapter;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056 A[PHI: r7 r8
      0x0056: PHI (r7v1 'this' io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1) = 
      (r7v2 'this' io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1)
      (r7v5 'this' io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1)
     binds: [B:20:0x0053, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0056: PHI (r8v3 java.lang.Object) = (r8v7 java.lang.Object), (r8v1 java.lang.Object) binds: [B:20:0x0053, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006f -> B:25:0x0072). Please report as a decompilation issue!!! */
    @Override // io.ktor.utils.io.jvm.javaio.BlockingAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loop(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1 r0 = (io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1 r0 = new io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1 r7 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1 r7 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L56
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 0
        L40:
            r7.result = r8
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = io.ktor.utils.io.jvm.javaio.BlockingAdapter.access$rendezvousBlock(r7, r0)
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r2) goto L53
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L53:
            if (r8 != r1) goto L56
            goto L71
        L56:
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.ByteArray"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r2)
            byte[] r8 = (byte[]) r8
            io.ktor.utils.io.jvm.javaio.InputAdapter r2 = r7.this$0
            io.ktor.utils.io.ByteReadChannel r2 = io.ktor.utils.io.jvm.javaio.InputAdapter.access$getChannel$p(r2)
            int r5 = r7.offset
            int r6 = r7.length
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = r2.readAvailable(r8, r5, r6, r0)
            if (r8 != r1) goto L72
        L71:
            return r1
        L72:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r2 = -1
            if (r8 != r2) goto L40
            io.ktor.utils.io.jvm.javaio.InputAdapter r0 = r7.this$0
            kotlinx.coroutines.CompletableJob r0 = io.ktor.utils.io.jvm.javaio.InputAdapter.access$getContext$p(r0)
            r0.complete()
            r7.result = r8
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1.loop(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
