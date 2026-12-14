package com.amazon.simplex;

import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommandHandler.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003J#\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\fH&¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/simplex/CommandHandler;", "C", "E", "", "simplexScheduler", "Lcom/amazon/simplex/SimplexScheduler;", "getSimplexScheduler", "()Lcom/amazon/simplex/SimplexScheduler;", "handleCommand", "", LocationCadenceMessageParser.KEY_COMMAND, "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "(Ljava/lang/Object;Lcom/amazon/simplex/EventDispatcher;)V", "onDestroy", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CommandHandler<C, E> {

    /* JADX INFO: compiled from: CommandHandler.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <C, E> SimplexScheduler getSimplexScheduler(CommandHandler<? super C, ? extends E> commandHandler) {
            return CommandHandler.super.getSimplexScheduler();
        }

        @Deprecated
        public static <C, E> void onDestroy(CommandHandler<? super C, ? extends E> commandHandler) {
            CommandHandler.super.onDestroy();
        }
    }

    default SimplexScheduler getSimplexScheduler() {
        return SimplexSchedulers.INSTANCE.immediate();
    }

    void handleCommand(C command, EventDispatcher<? super E> dispatcher);

    default void onDestroy() {
    }
}
