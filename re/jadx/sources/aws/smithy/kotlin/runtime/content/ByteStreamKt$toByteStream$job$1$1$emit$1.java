package aws.smithy.kotlin.runtime.content;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ByteStream.kt */
/* JADX INFO: loaded from: classes22.dex */
@DebugMetadata(c = "aws.smithy.kotlin.runtime.content.ByteStreamKt$toByteStream$job$1$1", f = "ByteStream.kt", i = {0}, l = {142}, m = "emit", n = {"bytes"}, s = {"L$0"})
public final class ByteStreamKt$toByteStream$job$1$1$emit$1 extends ContinuationImpl {
    public byte[] L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ByteStreamKt$toByteStream$job$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteStreamKt$toByteStream$job$1$1$emit$1(ByteStreamKt$toByteStream$job$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super ByteStreamKt$toByteStream$job$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to aws.smithy.kotlin.runtime.content.ByteStreamKt$toByteStream$job$1$1$emit$1 for r1v2 'this'  kotlin.coroutines.Continuation
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
        /*
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            aws.smithy.kotlin.runtime.content.ByteStreamKt$toByteStream$job$1$1<T> r2 = r1.this$0
            r0 = 0
            java.lang.Object r1 = r2.emit(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: aws.smithy.kotlin.runtime.content.ByteStreamKt$toByteStream$job$1$1$emit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
