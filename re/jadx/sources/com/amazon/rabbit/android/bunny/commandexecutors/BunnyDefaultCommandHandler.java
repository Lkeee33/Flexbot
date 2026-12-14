package com.amazon.rabbit.android.bunny.commandexecutors;

import com.amazon.bivis.middleware.messaging.ExecutionCommand;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: BunnyDefaultCommandHandler.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/bunny/commandexecutors/BunnyDefaultCommandHandler;", "", "handle", "", LocationCadenceMessageParser.KEY_COMMAND, "Lcom/amazon/bivis/middleware/messaging/ExecutionCommand;", "(Lcom/amazon/bivis/middleware/messaging/ExecutionCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BunnyDefaultCommandHandler {
    Object handle(ExecutionCommand executionCommand, Continuation<? super Unit> continuation);
}
