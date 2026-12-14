package kotlinx.coroutines.test.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.internal.MainDispatcherFactory;
import kotlinx.coroutines.internal.MainDispatchersKt;
import kotlinx.coroutines.internal.MissingMainCoroutineDispatcherFactory;

/* JADX INFO: compiled from: TestMainDispatcherJvm.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/test/internal/TestMainDispatcherFactory;", "Lkotlinx/coroutines/internal/MainDispatcherFactory;", "<init>", "()V", "kotlinx-coroutines-test"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TestMainDispatcherFactory implements MainDispatcherFactory {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineDispatcher createDispatcher$lambda$4(MainDispatcherFactory mainDispatcherFactory, List list, TestMainDispatcherFactory testMainDispatcherFactory) {
        Object objM21538constructorimpl;
        try {
            MainCoroutineDispatcher mainCoroutineDispatcherTryCreateDispatcher = MainDispatchersKt.tryCreateDispatcher(mainDispatcherFactory, list);
            if (!MainDispatchersKt.isMissing(mainCoroutineDispatcherTryCreateDispatcher)) {
                return mainCoroutineDispatcherTryCreateDispatcher;
            }
            try {
                Result.Companion companion = Result.Companion;
                mainCoroutineDispatcherTryCreateDispatcher.dispatch(mainCoroutineDispatcherTryCreateDispatcher, new TestMainDispatcherFactory$$ExternalSyntheticLambda0());
                objM21538constructorimpl = Result.m21538constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
            }
            TestMainDispatcherJvmKt.reportMissingMainCoroutineDispatcher(Result.m21541exceptionOrNullimpl(objM21538constructorimpl));
            throw new KotlinNothingValueException();
        } catch (Throwable th2) {
            TestMainDispatcherJvmKt.reportMissingMainCoroutineDispatcher(th2);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createDispatcher$lambda$4$lambda$3$lambda$2() {
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [kotlinx.coroutines.test.internal.TestMainDispatcherFactory$$ExternalSyntheticLambda1] */
    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public final MainCoroutineDispatcher createDispatcher(List<? extends MainDispatcherFactory> list) {
        Object obj;
        final ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((MainDispatcherFactory) obj2) != this) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int loadPriority = ((MainDispatcherFactory) next).getLoadPriority();
                do {
                    Object next2 = it.next();
                    int loadPriority2 = ((MainDispatcherFactory) next2).getLoadPriority();
                    if (loadPriority < loadPriority2) {
                        next = next2;
                        loadPriority = loadPriority2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        final MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) obj;
        if (mainDispatcherFactory == null) {
            mainDispatcherFactory = MissingMainCoroutineDispatcherFactory.INSTANCE;
        }
        return new TestMainDispatcher(new Function0() { // from class: kotlinx.coroutines.test.internal.TestMainDispatcherFactory$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TestMainDispatcherFactory.createDispatcher$lambda$4(mainDispatcherFactory, arrayList, this);
            }
        });
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public final int getLoadPriority() {
        return Integer.MAX_VALUE;
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public final String hintOnError() {
        return MainDispatcherFactory.DefaultImpls.hintOnError(this);
    }
}
