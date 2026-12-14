package com.amazon.simplex;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: SimplexBinder.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004J)\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016R,\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00000\u00070\u00068VX\u0097\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/simplex/SimplexBinder;", "E", "VS", "C", "", "commandHandlers", "", "Lcom/amazon/simplex/CommandHandler;", "getCommandHandlers$annotations", "()V", "getCommandHandlers", "()Ljava/util/List;", "onEvent", "Lcom/amazon/simplex/SimplexResult;", "event", "viewState", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/amazon/simplex/SimplexResult;", "onDestroy", "", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SimplexBinder<E, VS, C> {

    /* JADX INFO: compiled from: SimplexBinder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <E, VS, C> List<CommandHandler<C, E>> getCommandHandlers(SimplexBinder<E, VS, C> simplexBinder) {
            return SimplexBinder.super.getCommandHandlers();
        }

        @Deprecated
        public static /* synthetic */ void getCommandHandlers$annotations() {
        }

        @Deprecated
        public static <E, VS, C> void onDestroy(SimplexBinder<E, VS, C> simplexBinder) {
            SimplexBinder.super.onDestroy();
        }
    }

    default List<CommandHandler<C, E>> getCommandHandlers() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    default void onDestroy() {
    }

    SimplexResult<VS, C> onEvent(E event, VS viewState);
}
