package aws.smithy.kotlin.runtime.content;

import aws.smithy.kotlin.runtime.io.SdkByteChannel;
import aws.smithy.kotlin.runtime.io.SdkByteWriteChannelKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ByteStream.kt */
/* JADX INFO: loaded from: classes22.dex */
@DebugMetadata(c = "aws.smithy.kotlin.runtime.content.ByteStreamKt$toByteStream$job$1", f = "ByteStream.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
public final class ByteStreamKt$toByteStream$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SdkByteChannel $ch;
    public final /* synthetic */ Long $contentLength;
    public final /* synthetic */ Flow<byte[]> $this_toByteStream;
    public final /* synthetic */ Ref$LongRef $totalWritten;
    public int label;

    /* JADX INFO: renamed from: aws.smithy.kotlin.runtime.content.ByteStreamKt$toByteStream$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ByteStream.kt */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ SdkByteChannel $ch;
        public final /* synthetic */ Long $contentLength;
        public final /* synthetic */ Ref$LongRef $totalWritten;

        public AnonymousClass1(SdkByteChannel sdkByteChannel, Ref$LongRef ref$LongRef, Long l2) {
            this.$ch = sdkByteChannel;
            this.$totalWritten = ref$LongRef;
            this.$contentLength = l2;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((byte[]) obj, (Continuation<? super Unit>) continuation);
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        public final Object emit(byte[] bArr, Continuation<? super Unit> continuation) {
            ByteStreamKt$toByteStream$job$1$1$emit$1 byteStreamKt$toByteStream$job$1$1$emit$1;
            byte[] bArr2;
            if (continuation instanceof ByteStreamKt$toByteStream$job$1$1$emit$1) {
                byteStreamKt$toByteStream$job$1$1$emit$1 = (ByteStreamKt$toByteStream$job$1$1$emit$1) continuation;
                int i2 = byteStreamKt$toByteStream$job$1$1$emit$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    byteStreamKt$toByteStream$job$1$1$emit$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    byteStreamKt$toByteStream$job$1$1$emit$1 = new ByteStreamKt$toByteStream$job$1$1$emit$1(this, continuation);
                }
            } else {
                byteStreamKt$toByteStream$job$1$1$emit$1 = new ByteStreamKt$toByteStream$job$1$1$emit$1(this, continuation);
            }
            ByteStreamKt$toByteStream$job$1$1$emit$1 byteStreamKt$toByteStream$job$1$1$emit$2 = byteStreamKt$toByteStream$job$1$1$emit$1;
            Object obj = byteStreamKt$toByteStream$job$1$1$emit$2.result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = byteStreamKt$toByteStream$job$1$1$emit$2.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                byteStreamKt$toByteStream$job$1$1$emit$2.L$0 = bArr;
                byteStreamKt$toByteStream$job$1$1$emit$2.label = 1;
                if (SdkByteWriteChannelKt.write$default(this.$ch, bArr, 0, 0, byteStreamKt$toByteStream$job$1$1$emit$2, 6, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bArr2 = bArr;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bArr2 = byteStreamKt$toByteStream$job$1$1$emit$2.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Ref$LongRef ref$LongRef = this.$totalWritten;
            long length = ref$LongRef.element + ((long) bArr2.length);
            ref$LongRef.element = length;
            Long l2 = this.$contentLength;
            if (l2 == null || length <= l2.longValue()) {
                return Unit.INSTANCE;
            }
            throw new IllegalStateException((ref$LongRef.element + " bytes collected from flow exceeds reported content length of " + l2).toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteStreamKt$toByteStream$job$1(Flow<byte[]> flow, Long l2, Ref$LongRef ref$LongRef, SdkByteChannel sdkByteChannel, Continuation<? super ByteStreamKt$toByteStream$job$1> continuation) {
        super(2, continuation);
        this.$this_toByteStream = flow;
        this.$contentLength = l2;
        this.$totalWritten = ref$LongRef;
        this.$ch = sdkByteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ByteStreamKt$toByteStream$job$1(this.$this_toByteStream, this.$contentLength, this.$totalWritten, this.$ch, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ByteStreamKt$toByteStream$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        SdkByteChannel sdkByteChannel = this.$ch;
        Long l2 = this.$contentLength;
        Ref$LongRef ref$LongRef = this.$totalWritten;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(sdkByteChannel, ref$LongRef, l2);
            this.label = 1;
            if (this.$this_toByteStream.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (l2 == null || ref$LongRef.element == l2.longValue()) {
            sdkByteChannel.close();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException(("expected " + l2 + " bytes collected from flow, got " + ref$LongRef.element).toString());
    }
}
