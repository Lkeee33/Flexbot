package com.squareup.workflow1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u0003*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/squareup/workflow1/Worker;", "OutputT", "", "Companion", "wf1-workflow-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface Worker<OutputT> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Worker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/squareup/workflow1/Worker$Companion;", "", "<init>", "()V", "Lkotlin/reflect/KType;", "TYPE_OF_NOTHING", "Lkotlin/reflect/KType;", "getTYPE_OF_NOTHING$annotations", "wf1-workflow-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final KType TYPE_OF_NOTHING = Reflection.typeOf(Void.class);

        private Companion() {
        }

        private static /* synthetic */ void getTYPE_OF_NOTHING$annotations() {
        }

        public static Worker timer$default(Companion companion, long j2, String key, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                key = "";
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            return new TimerWorker(j2, key);
        }
    }

    /* JADX INFO: compiled from: Worker.kt */
    public static final class DefaultImpls {
        public static <OutputT> boolean doesSameWorkAs(Worker<? extends OutputT> worker, Worker<?> otherWorker) {
            Intrinsics.checkNotNullParameter(worker, "this");
            Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
            return Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(otherWorker.getClass()), Reflection.getOrCreateKotlinClass(worker.getClass()));
        }
    }

    boolean doesSameWorkAs(Worker<?> worker);

    Flow<OutputT> run();
}
