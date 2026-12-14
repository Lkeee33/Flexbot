package aws.smithy.kotlin.runtime.operation;

import aws.smithy.kotlin.runtime.collections.AttributeKey;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.collections.MutableAttributes;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: ExecutionContext.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Laws/smithy/kotlin/runtime/operation/ExecutionContext;", "Laws/smithy/kotlin/runtime/collections/MutableAttributes;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "Companion", "ExecutionContextBuilder", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExecutionContext implements MutableAttributes, CoroutineScope {
    public final /* synthetic */ MutableAttributes $$delegate_0;
    public final MutableAttributes attributes;
    public final CompletableJob coroutineContext;

    /* JADX INFO: compiled from: ExecutionContext.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/operation/ExecutionContext$ExecutionContextBuilder;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ExecutionContextBuilder {
        public final MutableAttributes attributes = AttributesKt.mutableAttributes();
    }

    public ExecutionContext() {
        ExecutionContextBuilder executionContextBuilder = new ExecutionContextBuilder();
        this.$$delegate_0 = executionContextBuilder.attributes;
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.attributes = executionContextBuilder.attributes;
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final boolean contains(AttributeKey<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_0.contains(key);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final Set<AttributeKey<?>> getKeys() {
        return this.$$delegate_0.getKeys();
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final <T> T getOrNull(AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.$$delegate_0.getOrNull(key);
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final boolean isEmpty() {
        return this.$$delegate_0.isEmpty();
    }

    @Override // aws.smithy.kotlin.runtime.collections.MutableAttributes
    public final <T> void remove(AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.$$delegate_0.remove(key);
    }

    @Override // aws.smithy.kotlin.runtime.collections.MutableAttributes
    public final <T> void set(AttributeKey<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.$$delegate_0.set(key, value);
    }
}
