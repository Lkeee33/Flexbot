package aws.smithy.kotlin.runtime.net;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DefaultHostResolverJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/net/DefaultHostResolver;", "Laws/smithy/kotlin/runtime/net/HostResolver;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultHostResolver implements HostResolver {
    public static final DefaultHostResolver INSTANCE = new DefaultHostResolver();

    /* JADX INFO: renamed from: aws.smithy.kotlin.runtime.net.DefaultHostResolver$resolve$2, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultHostResolverJVM.kt */
    @DebugMetadata(c = "aws.smithy.kotlin.runtime.net.DefaultHostResolver$resolve$2", f = "DefaultHostResolverJVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends HostAddress>>, Object> {
        public final /* synthetic */ String $hostname;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$hostname = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$hostname, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends HostAddress>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws UnknownHostException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            InetAddress[] allByName = InetAddress.getAllByName(this.$hostname);
            Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(...)");
            ArrayList arrayList = new ArrayList(allByName.length);
            for (InetAddress inetAddress : allByName) {
                Intrinsics.checkNotNull(inetAddress);
                arrayList.add(DefaultHostResolverJVMKt.toHostAddress(inetAddress));
            }
            return arrayList;
        }
    }

    private DefaultHostResolver() {
    }

    @Override // aws.smithy.kotlin.runtime.net.HostResolver
    public final void reportFailure(HostAddress addr) {
        Intrinsics.checkNotNullParameter(addr, "addr");
    }

    @Override // aws.smithy.kotlin.runtime.net.HostResolver
    public final Object resolve(String str, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuationImpl);
    }
}
