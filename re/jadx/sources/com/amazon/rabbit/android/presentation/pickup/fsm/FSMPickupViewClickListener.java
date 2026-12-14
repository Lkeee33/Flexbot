package com.amazon.rabbit.android.presentation.pickup.fsm;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.simplex.EventDispatcher;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FSMPickupView.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupViewClickListener;", "Landroid/view/View$OnClickListener;", "event", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;Lcom/amazon/simplex/EventDispatcher;)V", "getEvent", "()Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "setEvent", "(Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;)V", "getDispatcher", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher", "(Lcom/amazon/simplex/EventDispatcher;)V", ViewProps.ON_CLICK, "", "v", "Landroid/view/View;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FSMPickupViewClickListener implements View.OnClickListener {
    public static final int $stable = 8;
    private EventDispatcher<? super FSMPickupEvent> dispatcher;
    private FSMPickupEvent event;

    /* JADX WARN: Multi-variable type inference failed */
    public FSMPickupViewClickListener() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public FSMPickupViewClickListener(FSMPickupEvent fSMPickupEvent, EventDispatcher<? super FSMPickupEvent> eventDispatcher) {
        this.event = fSMPickupEvent;
        this.dispatcher = eventDispatcher;
    }

    public /* synthetic */ FSMPickupViewClickListener(FSMPickupEvent fSMPickupEvent, EventDispatcher eventDispatcher, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : fSMPickupEvent, (i2 & 2) != 0 ? null : eventDispatcher);
    }

    public final EventDispatcher<FSMPickupEvent> getDispatcher() {
        return this.dispatcher;
    }

    public final FSMPickupEvent getEvent() {
        return this.event;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        EventDispatcher<? super FSMPickupEvent> eventDispatcher;
        Intrinsics.checkNotNullParameter(v2, "v");
        FSMPickupEvent fSMPickupEvent = this.event;
        if (fSMPickupEvent == null || (eventDispatcher = this.dispatcher) == null) {
            return;
        }
        eventDispatcher.dispatchEvent(fSMPickupEvent);
    }

    public final void setDispatcher(EventDispatcher<? super FSMPickupEvent> eventDispatcher) {
        this.dispatcher = eventDispatcher;
    }

    public final void setEvent(FSMPickupEvent fSMPickupEvent) {
        this.event = fSMPickupEvent;
    }
}
