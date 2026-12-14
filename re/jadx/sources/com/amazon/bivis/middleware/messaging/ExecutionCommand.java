package com.amazon.bivis.middleware.messaging;

import com.amazon.bunny.datamodels.commands.Commands;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CommandExecutor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/messaging/ExecutionCommand;", "", LocationCadenceMessageParser.KEY_COMMAND, "Lcom/amazon/bunny/datamodels/commands/Commands$Command;", "getCommand", "()Lcom/amazon/bunny/datamodels/commands/Commands$Command;", "succeed", "Lkotlin/Function1;", "Lcom/amazon/bunny/datamodels/commands/Commands$Result;", "", "getSucceed", "()Lkotlin/jvm/functions/Function1;", "fail", "", "getFail", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ExecutionCommand {
    Commands.Command getCommand();

    Function1<String, Unit> getFail();

    Function1<Commands.Result, Unit> getSucceed();
}
