package com.amazon.bivis.middleware.utils;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: SubjectFlow.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0006J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002@\u0002X\u0083.¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/bivis/middleware/utils/BufferedSubjectFlow;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/bivis/middleware/utils/SubjectFlow;", "<init>", "()V", "initialValue", "(Ljava/lang/Object;)V", "currentValue", "Lcom/amazon/bivis/middleware/utils/ValueHolder;", "sharedFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "lock", "", "value", "getValue", "()Ljava/lang/Object;", "offer", "", WeightUnit.TONS, "(Ljava/lang/Object;)Z", "asFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class BufferedSubjectFlow<T> implements SubjectFlow<T> {
    private ValueHolder<T> currentValue;
    private final Object lock;
    private final MutableSharedFlow<T> sharedFlow;

    public BufferedSubjectFlow() {
        this.sharedFlow = SharedFlowKt.MutableSharedFlow$default(1, 64, null, 4, null);
        this.lock = new Object();
    }

    public BufferedSubjectFlow(T t2) {
        this();
        synchronized (this.lock) {
            ValueHolder<T> valueHolder = new ValueHolder<>(t2);
            this.currentValue = valueHolder;
            this.sharedFlow.tryEmit(valueHolder.getValue());
        }
    }

    @Override // com.amazon.bivis.middleware.utils.SubjectFlow
    public SharedFlow<T> asFlow() {
        return FlowKt.asSharedFlow(this.sharedFlow);
    }

    @Override // com.amazon.bivis.middleware.utils.SubjectFlow
    public T getValue() {
        T value;
        synchronized (this.lock) {
            try {
                ValueHolder<T> valueHolder = this.currentValue;
                if (valueHolder == null) {
                    throw new IllegalStateException("No value");
                }
                if (valueHolder == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentValue");
                    valueHolder = null;
                }
                value = valueHolder.getValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return value;
    }

    @Override // com.amazon.bivis.middleware.utils.SubjectFlow
    public boolean offer(T t2) {
        boolean zTryEmit;
        synchronized (this.lock) {
            zTryEmit = this.sharedFlow.tryEmit(t2);
            if (zTryEmit) {
                this.currentValue = new ValueHolder<>(t2);
            }
        }
        return zTryEmit;
    }
}
