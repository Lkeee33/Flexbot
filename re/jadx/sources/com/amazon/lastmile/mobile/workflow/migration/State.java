package com.amazon.lastmile.mobile.workflow.migration;

import com.amazon.lastmile.mobile.workflow.migration.State.Context;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: State.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\b\b\u0002\u0010\u0003*\u00020\u00042\u00020\u0005:\u0001\u0010J\u0016\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0002H¦@¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\n\u001a\u00028\u0001H¦@¢\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000f¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/State;", "InputT", "OutputT", "ContextT", "Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;", "", "before", "context", "(Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "after", "element", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "error", "throwable", "", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Context", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface State<InputT, OutputT, ContextT extends Context> {

    /* JADX INFO: compiled from: State.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J4\u0010\t\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\n2\n\u0010\u000b\u001a\u00060\u0001j\u0002`\n2\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\nH¦@¢\u0006\u0002\u0010\rJ0\u0010\t\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\n2\u0006\u0010\u000b\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\nH¦@¢\u0006\u0002\u0010\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;", "", "taskRegistry", "Lcom/amazon/lastmile/mobile/workflow/migration/TaskRegistry;", "getTaskRegistry", "()Lcom/amazon/lastmile/mobile/workflow/migration/TaskRegistry;", "getChild", "id", "", "getParameterValue", "Lcom/amazon/lastmile/mobile/workflow/migration/JsonElement;", "value", "context", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Context {

        /* JADX INFO: compiled from: State.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static Context getChild(Context context, String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return Context.super.getChild(id);
            }
        }

        static /* synthetic */ Object getParameterValue$default(Context context, Object obj, Object obj2, Continuation continuation, int i2, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getParameterValue");
            }
            if ((i2 & 2) != 0) {
                obj2 = null;
            }
            return context.getParameterValue(obj, obj2, (Continuation<Object>) continuation);
        }

        static /* synthetic */ Object getParameterValue$default(Context context, String str, Object obj, Continuation continuation, int i2, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getParameterValue");
            }
            if ((i2 & 2) != 0) {
                obj = null;
            }
            return context.getParameterValue(str, obj, (Continuation<Object>) continuation);
        }

        default Context getChild(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            throw new NotImplementedError(0);
        }

        Object getParameterValue(Object obj, Object obj2, Continuation<Object> continuation);

        Object getParameterValue(String str, Object obj, Continuation<Object> continuation);

        TaskRegistry getTaskRegistry();
    }

    /* JADX INFO: compiled from: State.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <InputT, OutputT, ContextT extends Context> Object error(State<InputT, OutputT, ContextT> state, Throwable th, Continuation<? super State<?, ?, ?>> continuation) {
            return State.super.error(th, continuation);
        }
    }

    static /* synthetic */ <InputT, OutputT, ContextT extends Context> Object error$suspendImpl(State<InputT, OutputT, ContextT> state, Throwable th, Continuation<? super State<?, ?, ?>> continuation) throws Throwable {
        throw th;
    }

    Object after(OutputT outputt, Continuation<? super State<?, ?, ?>> continuation);

    Object before(ContextT contextt, Continuation<? super InputT> continuation);

    default Object error(Throwable th, Continuation<? super State<?, ?, ?>> continuation) {
        return error$suspendImpl(this, th, continuation);
    }
}
