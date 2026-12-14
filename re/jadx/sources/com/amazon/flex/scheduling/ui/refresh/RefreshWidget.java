package com.amazon.flex.scheduling.ui.refresh;

import com.amazon.rabbit.platform.metrics.StateEventScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RefreshWidget.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/ui/refresh/RefreshWidget;", "", "setOnRefreshListener", "", "listener", "Lkotlin/Function0;", "setRefreshState", "refreshState", "Lcom/amazon/flex/scheduling/ui/refresh/RefreshWidget$State;", StateEventScope.eventScopeName, "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RefreshWidget {

    /* JADX INFO: compiled from: RefreshWidget.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setOnRefreshListener(RefreshWidget refreshWidget, Function0<Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            RefreshWidget.super.setOnRefreshListener(listener);
        }
    }

    /* JADX INFO: compiled from: RefreshWidget.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/ui/refresh/RefreshWidget$State;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "READY", "REFRESHING", "DISABLED", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum State {
        LOADING,
        READY,
        REFRESHING,
        DISABLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    default void setOnRefreshListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    void setRefreshState(State refreshState);
}
