package com.amazon.rabbit.platform.messagebus;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Processor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \t*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0002\t\nJ*\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/Processor;", ExifInterface.GPS_DIRECTION_TRUE, "R", "", "process", HistoryManagerImpl.INPUT_KEY, "chain", "Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;", "(Ljava/lang/Object;Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Chain", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Processor<T, R> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Processor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bf\u0018\u0000 \b*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003:\u0002\u0007\bJ\u0016\u0010\u0004\u001a\u00028\u00032\u0006\u0010\u0005\u001a\u00028\u0002H¦@¢\u0006\u0002\u0010\u0006¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;", ExifInterface.GPS_DIRECTION_TRUE, "R", "", "proceed", HistoryManagerImpl.INPUT_KEY, "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Builder", "Companion", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Chain<T, R> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: Processor.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0004\u0010\u0001*\u0004\b\u0005\u0010\u00022\u00020\u0003J)\u0010\b\u001a\u00020\u00072\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJE\u0010\u000e\u001a\u00020\u000724\u0010\r\u001a0\b\u0001\u0012\u0004\u0012\u00028\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00050\f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\nH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/Processor$Chain$Builder;", ExifInterface.GPS_DIRECTION_TRUE, "R", "", "Lkotlin/Function0;", "Lcom/amazon/rabbit/platform/messagebus/Processor;", "init", "", "processor", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function3;", "Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;", "Lkotlin/coroutines/Continuation;", "block", "process", "(Lkotlin/jvm/functions/Function3;)V", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public interface Builder<T, R> {
            void process(Function3<? super T, ? super Chain<T, R>, ? super Continuation<? super R>, ? extends Object> block);

            void processor(Function0<? extends Processor<T, R>> init);
        }

        /* JADX INFO: compiled from: Processor.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0004\u0010\u0006\"\u0004\b\u0005\u0010\u00072*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\n0\t\"\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\n¢\u0006\u0002\u0010\u000bJ8\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0004\u0010\u0006\"\u0004\b\u0005\u0010\u00072\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\n0\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/Processor$Chain$Companion;", "", "<init>", "()V", "of", "Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;", ExifInterface.GPS_DIRECTION_TRUE, "R", "processors", "", "Lcom/amazon/rabbit/platform/messagebus/Processor;", "([Lcom/amazon/rabbit/platform/messagebus/Processor;)Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;", "", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final <T, R> Chain<T, R> of(List<? extends Processor<T, R>> processors) {
                Intrinsics.checkNotNullParameter(processors, "processors");
                final Chain<T, R> chain = new Chain<T, R>() { // from class: com.amazon.rabbit.platform.messagebus.Processor$Chain$Companion$of$last$1
                    @Override // com.amazon.rabbit.platform.messagebus.Processor.Chain
                    public Object proceed(T t2, Continuation<? super R> continuation) {
                        throw new IllegalStateException("Reached end of processor chain");
                    }
                };
                if (!processors.isEmpty()) {
                    ListIterator<? extends Processor<T, R>> listIterator = processors.listIterator(processors.size());
                    while (listIterator.hasPrevious()) {
                        final Processor<T, R> processorPrevious = listIterator.previous();
                        chain = new Chain<T, R>() { // from class: com.amazon.rabbit.platform.messagebus.Processor$Chain$Companion$of$1$1
                            @Override // com.amazon.rabbit.platform.messagebus.Processor.Chain
                            public Object proceed(T t2, Continuation<? super R> continuation) {
                                return processorPrevious.process(t2, chain, continuation);
                            }
                        };
                    }
                }
                return chain;
            }

            public final <T, R> Chain<T, R> of(Processor<T, R>... processors) {
                Intrinsics.checkNotNullParameter(processors, "processors");
                return of(ArraysKt___ArraysKt.toList(processors));
            }
        }

        Object proceed(T t2, Continuation<? super R> continuation);
    }

    /* JADX INFO: compiled from: Processor.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u000524\u0010\t\u001a0\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/Processor$Companion;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlin/Function3;", "Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;", "Lkotlin/coroutines/Continuation;", "block", "Lcom/amazon/rabbit/platform/messagebus/Processor;", "of", "(Lkotlin/jvm/functions/Function3;)Lcom/amazon/rabbit/platform/messagebus/Processor;", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final <T, R> Processor<T, R> of(final Function3<? super T, ? super Chain<T, R>, ? super Continuation<? super R>, ? extends Object> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return new Processor<T, R>() { // from class: com.amazon.rabbit.platform.messagebus.Processor$Companion$of$1
                @Override // com.amazon.rabbit.platform.messagebus.Processor
                public Object process(T t2, Processor.Chain<T, R> chain, Continuation<? super R> continuation) {
                    return block.invoke(t2, chain, continuation);
                }
            };
        }
    }

    Object process(T t2, Chain<T, R> chain, Continuation<? super R> continuation);
}
