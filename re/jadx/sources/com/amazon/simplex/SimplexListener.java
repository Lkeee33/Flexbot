package com.amazon.simplex;

import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import kotlin.Metadata;

/* JADX INFO: compiled from: SimplexListener.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u0000*\u0006\b\u0002\u0010\u0003 \u00002\u00020\u0004J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/simplex/SimplexListener;", "E", "VS", "C", "", "onEvent", "", "event", "(Ljava/lang/Object;)V", "onViewState", "viewState", "onCommand", LocationCadenceMessageParser.KEY_COMMAND, "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SimplexListener<E, VS, C> {

    /* JADX INFO: compiled from: SimplexListener.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <E, VS, C> void onCommand(SimplexListener<? super E, ? super VS, ? super C> simplexListener, C c2) {
            SimplexListener.super.onCommand(c2);
        }

        @Deprecated
        public static <E, VS, C> void onEvent(SimplexListener<? super E, ? super VS, ? super C> simplexListener, E e2) {
            SimplexListener.super.onEvent(e2);
        }

        @Deprecated
        public static <E, VS, C> void onViewState(SimplexListener<? super E, ? super VS, ? super C> simplexListener, VS vs) {
            SimplexListener.super.onViewState(vs);
        }
    }

    default void onCommand(C command) {
    }

    default void onEvent(E event) {
    }

    default void onViewState(VS viewState) {
    }
}
