package com.amazon.rabbit.breaks.business;

import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import com.amazon.simplex.CommandHandler;
import com.amazon.simplex.EventDispatcher;
import com.amazon.simplex.SimplexScheduler;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeBreaksToggleTimerCommandHandler.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/breaks/business/TakeBreaksToggleTimerCommandHandler;", "Lcom/amazon/simplex/CommandHandler;", "Lcom/amazon/rabbit/breaks/business/TakeBreaksCommand;", "Lcom/amazon/rabbit/breaks/business/TakeBreaksEvent;", "intervalScheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "<init>", "(Lio/reactivex/rxjava3/core/Scheduler;)V", "disposable", "Lio/reactivex/rxjava3/disposables/Disposable;", "handleCommand", "", LocationCadenceMessageParser.KEY_COMMAND, "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Factory", "Companion", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TakeBreaksToggleTimerCommandHandler implements CommandHandler<TakeBreaksCommand, TakeBreaksEvent> {
    private static final String TAG = "TakeBreaksCommandHandlers";
    private Disposable disposable;
    private final Scheduler intervalScheduler;

    /* JADX INFO: compiled from: TakeBreaksToggleTimerCommandHandler.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/breaks/business/TakeBreaksToggleTimerCommandHandler$Factory;", "", "<init>", "()V", "create", "Lcom/amazon/rabbit/breaks/business/TakeBreaksToggleTimerCommandHandler;", "scheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        @Inject
        public Factory() {
        }

        public final TakeBreaksToggleTimerCommandHandler create(Scheduler scheduler) {
            Intrinsics.checkNotNullParameter(scheduler, "scheduler");
            return new TakeBreaksToggleTimerCommandHandler(scheduler);
        }
    }

    public TakeBreaksToggleTimerCommandHandler(Scheduler intervalScheduler) {
        Intrinsics.checkNotNullParameter(intervalScheduler, "intervalScheduler");
        this.intervalScheduler = intervalScheduler;
    }

    @Override // com.amazon.simplex.CommandHandler
    public /* bridge */ SimplexScheduler getSimplexScheduler() {
        return super.getSimplexScheduler();
    }

    @Override // com.amazon.simplex.CommandHandler
    public void handleCommand(TakeBreaksCommand command, final EventDispatcher<? super TakeBreaksEvent> dispatcher) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        if (Intrinsics.areEqual(command, TakeBreaksCommand.StartTimer.INSTANCE)) {
            if (this.disposable != null) {
                return;
            }
            this.disposable = Observable.interval(0L, 1L, TimeUnit.SECONDS, this.intervalScheduler).subscribe(new Consumer() { // from class: com.amazon.rabbit.breaks.business.TakeBreaksToggleTimerCommandHandler.handleCommand.1
                @Override // io.reactivex.rxjava3.functions.Consumer
                public final void accept(Long it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    dispatcher.dispatchEvent(TakeBreaksEvent.TimerTicked.INSTANCE);
                }
            });
        } else if (Intrinsics.areEqual(command, TakeBreaksCommand.StopTimer.INSTANCE)) {
            Disposable disposable = this.disposable;
            if (disposable != null) {
                disposable.dispose();
            }
            this.disposable = null;
        }
    }

    @Override // com.amazon.simplex.CommandHandler
    public /* bridge */ void onDestroy() {
        super.onDestroy();
    }
}
