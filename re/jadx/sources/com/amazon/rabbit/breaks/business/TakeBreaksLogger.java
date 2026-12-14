package com.amazon.rabbit.breaks.business;

import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import com.amazon.simplex.SimplexListener;
import io.ktor.utils.io.charsets.UTFKt$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeBreaksLogger.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/breaks/business/TakeBreaksLogger;", "Lcom/amazon/simplex/SimplexListener;", "Lcom/amazon/rabbit/breaks/business/TakeBreaksEvent;", "Lcom/amazon/rabbit/breaks/business/TakeBreaksViewState;", "Lcom/amazon/rabbit/breaks/business/TakeBreaksCommand;", "<init>", "()V", "previousViewState", "onCommand", "", LocationCadenceMessageParser.KEY_COMMAND, "onEvent", "event", "onViewState", "viewState", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TakeBreaksLogger implements SimplexListener<TakeBreaksEvent, TakeBreaksViewState, TakeBreaksCommand> {
    private TakeBreaksViewState previousViewState;

    @Inject
    public TakeBreaksLogger() {
    }

    @Override // com.amazon.simplex.SimplexListener
    public void onCommand(TakeBreaksCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        RLog.i("TakeBreaksLogger", "Dispatched command: " + command, (Throwable) null);
    }

    @Override // com.amazon.simplex.SimplexListener
    public void onEvent(TakeBreaksEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof TakeBreaksEvent.TimerTicked) {
            return;
        }
        if (event instanceof TakeBreaksEvent.FatalError) {
            RLog.wtf("TakeBreaksLogger", "Cannot show breaks page", ((TakeBreaksEvent.FatalError) event).getError());
            return;
        }
        if (event instanceof TakeBreaksEvent.InstructionDataLoaded) {
            Instruction instruction = ((TakeBreaksEvent.InstructionDataLoaded) event).getInstruction();
            UTFKt$$ExternalSyntheticOutline0.m("Received InstructionDataLoaded event: ", instruction != null ? instruction.getId() : null, "TakeBreaksLogger", (Throwable) null);
        } else {
            RLog.i("TakeBreaksLogger", "Received event: " + event, (Throwable) null);
        }
    }

    @Override // com.amazon.simplex.SimplexListener
    public void onViewState(TakeBreaksViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (!(this.previousViewState instanceof TakeBreaksViewState.PunchingAvailable.OnBreak) || !(viewState instanceof TakeBreaksViewState.PunchingAvailable.OnBreak)) {
            RLog.i("TakeBreaksLogger", "Current view state: " + viewState, (Throwable) null);
        }
        this.previousViewState = viewState;
    }
}
