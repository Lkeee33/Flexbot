package com.amazon.simplex;

import a.x$$ExternalSyntheticLambda60;
import com.amazon.simplex.internal.SimplexInternal;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Simplex.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u0001*\u0006\b\u0002\u0010\u0003 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0004:\u0001\u0011JF\u0010\u0005\u001a\u00020\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\bj\b\u0012\u0004\u0012\u00028\u0001`\t2\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00060\bj\b\u0012\u0004\u0012\u00028\u0002`\u000bH&J\b\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u0006H&J\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0010¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/simplex/Simplex;", "E", "VS", "C", "Lcom/amazon/simplex/EventDispatcher;", "bind", "", "render", "Lkotlin/Function1;", "Lcom/amazon/simplex/Render;", "commandObserver", "Lcom/amazon/simplex/CommandObserver;", "unbind", "destroy", "dispatchEvent", "event", "(Ljava/lang/Object;)V", "Builder", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Simplex<E, VS, C> extends EventDispatcher<E> {

    /* JADX INFO: compiled from: Simplex.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0004\b\u0005\u0010\u00032\u00020\u0004B)\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0004¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00030\u0015\"\u00028\u0003¢\u0006\u0002\u0010\u0016JI\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002*\u0010\r\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u00030\u000e0\u0015\"\u000e\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u00030\u000e¢\u0006\u0002\u0010\u0017J \u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\u0006\u0010\u000f\u001a\u00020\u0010J \u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\u0006\u0010\u0011\u001a\u00020\u0010J2\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0014J\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u001bR \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00028\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00030\fX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u00030\u000e0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/simplex/Simplex$Builder;", "E", "VS", "C", "", "binder", "Lcom/amazon/simplex/SimplexBinder;", "initialViewState", "<init>", "(Lcom/amazon/simplex/SimplexBinder;Ljava/lang/Object;)V", "Ljava/lang/Object;", "initialEvents", "", "commandHandlers", "Lcom/amazon/simplex/CommandHandler;", "binderScheduler", "Lcom/amazon/simplex/SimplexScheduler;", "observerScheduler", "listeners", "", "Lcom/amazon/simplex/SimplexListener;", "", "([Ljava/lang/Object;)Lcom/amazon/simplex/Simplex$Builder;", "([Lcom/amazon/simplex/CommandHandler;)Lcom/amazon/simplex/Simplex$Builder;", "addListener", "listener", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/simplex/Simplex;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder<E, VS, C> {
        private final SimplexBinder<E, VS, C> binder;
        private SimplexScheduler binderScheduler;
        private List<? extends CommandHandler<? super C, ? extends E>> commandHandlers;
        private List<? extends E> initialEvents;
        private final VS initialViewState;
        private final List<SimplexListener<E, VS, C>> listeners;
        private SimplexScheduler observerScheduler;

        public Builder(SimplexBinder<E, VS, C> binder, VS vs) {
            Intrinsics.checkNotNullParameter(binder, "binder");
            this.binder = binder;
            this.initialViewState = vs;
            this.initialEvents = CollectionsKt__CollectionsKt.emptyList();
            this.commandHandlers = CollectionsKt__CollectionsKt.emptyList();
            SimplexSchedulers simplexSchedulers = SimplexSchedulers.INSTANCE;
            this.binderScheduler = simplexSchedulers.main();
            this.observerScheduler = simplexSchedulers.main();
            this.listeners = new ArrayList();
        }

        public final Builder<E, VS, C> addListener(SimplexListener<? super E, ? super VS, ? super C> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listeners.add(listener);
            return this;
        }

        public final Builder<E, VS, C> binderScheduler(SimplexScheduler binderScheduler) {
            Intrinsics.checkNotNullParameter(binderScheduler, "binderScheduler");
            this.binderScheduler = binderScheduler;
            return this;
        }

        public final Simplex<E, VS, C> build() {
            return new SimplexInternal(this.binder, this.initialViewState, this.initialEvents, this.commandHandlers, this.binderScheduler, this.observerScheduler, this.listeners);
        }

        public final Builder<E, VS, C> commandHandlers(CommandHandler<? super C, ? extends E>... commandHandlers) {
            Intrinsics.checkNotNullParameter(commandHandlers, "commandHandlers");
            this.commandHandlers = ArraysKt___ArraysKt.toList(commandHandlers);
            return this;
        }

        public final Builder<E, VS, C> initialEvents(E... initialEvents) {
            Intrinsics.checkNotNullParameter(initialEvents, "initialEvents");
            this.initialEvents = ArraysKt___ArraysKt.toList(initialEvents);
            return this;
        }

        public final Builder<E, VS, C> observerScheduler(SimplexScheduler observerScheduler) {
            Intrinsics.checkNotNullParameter(observerScheduler, "observerScheduler");
            this.observerScheduler = observerScheduler;
            return this;
        }
    }

    /* JADX INFO: compiled from: Simplex.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void bind$default(Simplex simplex, Function1 function1, Function1 function2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bind");
        }
        if ((i2 & 2) != 0) {
            function2 = new x$$ExternalSyntheticLambda60(5);
        }
        simplex.bind(function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Unit bind$lambda$0(Object obj) {
        return Unit.INSTANCE;
    }

    void bind(Function1<? super VS, Unit> render, Function1<? super C, Unit> commandObserver);

    void destroy();

    @Override // com.amazon.simplex.EventDispatcher
    void dispatchEvent(E event);

    void unbind();
}
