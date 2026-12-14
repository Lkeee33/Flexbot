package com.amazon.rabbit.android.shared.brics;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParentView.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/shared/brics/ParentView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/shared/brics/Event;", "getDispatcher", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher", "(Lcom/amazon/simplex/EventDispatcher;)V", "render", "", "state", "Lcom/amazon/rabbit/android/shared/brics/State;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ParentView extends FrameLayout {
    public static final int $stable = 8;
    private EventDispatcher<? super Event> dispatcher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final EventDispatcher<Event> getDispatcher() {
        return this.dispatcher;
    }

    public final void render(State state) {
        EventDispatcher<? super Event> eventDispatcher;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof State.Idle) || (eventDispatcher = this.dispatcher) == null) {
            return;
        }
        eventDispatcher.dispatchEvent(Event.ExecutionStarted.INSTANCE);
    }

    public final void setDispatcher(EventDispatcher<? super Event> eventDispatcher) {
        this.dispatcher = eventDispatcher;
    }
}
