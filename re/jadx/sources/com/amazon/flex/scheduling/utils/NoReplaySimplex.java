package com.amazon.flex.scheduling.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.offers.utils.OneTimeEvent;
import com.amazon.flex.scheduling.offers.utils.OneTimeEventKt;
import com.amazon.simplex.Simplex;
import com.withpersona.sdk2.inquiry.ui.UiWorkflow$$ExternalSyntheticLambda5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoReplaySimplex.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u0001*\u0006\b\u0002\u0010\u0003 \u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JD\u0010\u000e\u001a\u00020\u000f2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000f0\u0011j\b\u0012\u0004\u0012\u00028\u0001`\u00122\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u000f0\u0011j\b\u0012\u0004\u0012\u00028\u0002`\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u000fH\u0096\u0001J\u0016\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0018J\t\u0010\u0019\u001a\u00020\u000fH\u0096\u0001R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/utils/NoReplaySimplex;", "E", "VS", "C", "Lcom/amazon/simplex/Simplex;", "delegate", "<init>", "(Lcom/amazon/simplex/Simplex;)V", "getDelegate", "()Lcom/amazon/simplex/Simplex;", "disposable", "Lcom/amazon/flex/scheduling/offers/utils/OneTimeEvent;", "", "isFirstBindOneTimeEvent", "bind", "", "render", "Lkotlin/Function1;", "Lcom/amazon/flex/scheduling/utils/Render;", "commandObserver", "Lcom/amazon/flex/scheduling/utils/CommandObserver;", "destroy", "dispatchEvent", "event", "(Ljava/lang/Object;)V", "unbind", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoReplaySimplex<E, VS, C> implements Simplex<E, VS, C> {
    public static final int $stable = 8;
    private final Simplex<E, VS, C> delegate;
    private OneTimeEvent<Boolean> disposable;
    private OneTimeEvent<Boolean> isFirstBindOneTimeEvent;

    /* JADX WARN: Multi-variable type inference failed */
    public NoReplaySimplex(Simplex<? super E, ? extends VS, ? extends C> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        Boolean bool = Boolean.TRUE;
        this.disposable = OneTimeEventKt.toOneTimeEvent(bool);
        this.isFirstBindOneTimeEvent = OneTimeEventKt.toOneTimeEvent(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$0(NoReplaySimplex noReplaySimplex, Function1 function1, Object obj) {
        if (noReplaySimplex.disposable.getValue$FlexScheduling_Kotlin_release() == null) {
            function1.invoke(obj);
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // com.amazon.simplex.Simplex
    public void bind(Function1<? super VS, Unit> render, Function1<? super C, Unit> commandObserver) {
        Intrinsics.checkNotNullParameter(render, "render");
        Intrinsics.checkNotNullParameter(commandObserver, "commandObserver");
        Boolean value$FlexScheduling_Kotlin_release = this.isFirstBindOneTimeEvent.getValue$FlexScheduling_Kotlin_release();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value$FlexScheduling_Kotlin_release, bool)) {
            this.delegate.bind(render, commandObserver);
        } else {
            this.disposable = OneTimeEventKt.toOneTimeEvent(bool);
            this.delegate.bind(new UiWorkflow$$ExternalSyntheticLambda5(1, this, render), commandObserver);
        }
    }

    @Override // com.amazon.simplex.Simplex
    public void destroy() {
        this.delegate.destroy();
    }

    @Override // com.amazon.simplex.Simplex, com.amazon.simplex.EventDispatcher
    public void dispatchEvent(E event) {
        this.delegate.dispatchEvent(event);
    }

    public final Simplex<E, VS, C> getDelegate() {
        return this.delegate;
    }

    @Override // com.amazon.simplex.Simplex
    public void unbind() {
        this.delegate.unbind();
    }
}
