package com.amazon.rabbit.android.bunny;

import com.amazon.bivis.middleware.messaging.ExecutionError;
import com.amazon.bivis.middleware.messaging.ExecutionTimeout;
import com.amazon.bivis.middleware.messaging.InvalidCommand;
import com.amazon.bunny.client.android.service.InvalidSessionException;
import com.amazon.bunny.datamodels.commands.Commands;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CommandExecutor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/bunny/CommandExecutor;", "", "executeCommand", "Lcom/amazon/bunny/datamodels/commands/Commands$Result;", LocationCadenceMessageParser.KEY_COMMAND, "Lcom/amazon/bunny/datamodels/commands/Commands$Command;", "timeoutInMillis", "", "(Lcom/amazon/bunny/datamodels/commands/Commands$Command;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CommandExecutor {

    /* JADX INFO: compiled from: CommandExecutor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object executeCommand$default(CommandExecutor commandExecutor, Commands.Command command, long j2, Continuation continuation, int i2, Object obj) throws ExecutionError, InvalidSessionException, ExecutionTimeout, InvalidCommand {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeCommand");
        }
        if ((i2 & 2) != 0) {
            j2 = 10000;
        }
        return commandExecutor.executeCommand(command, j2, continuation);
    }

    Object executeCommand(Commands.Command command, long j2, Continuation<? super Commands.Result> continuation) throws ExecutionError, InvalidSessionException, ExecutionTimeout, InvalidCommand;
}
