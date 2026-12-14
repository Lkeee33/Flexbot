package com.amazon.flex.rabbit.sentinel.statemachine.states.instructionLoader.bric;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.R;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstructionLoaderView.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/InstructionLoaderView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/InstructionLoaderEvent;", "getDispatcher$RabbitSentinelAndroid_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitSentinelAndroid_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "render", "", "viewState", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/InstructionLoaderViewState;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstructionLoaderView extends FrameLayout {
    public static final int $stable = 8;
    public EventDispatcher<? super InstructionLoaderEvent> dispatcher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstructionLoaderView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.backend_communication_waiting_screen, this);
    }

    public final EventDispatcher<InstructionLoaderEvent> getDispatcher$RabbitSentinelAndroid_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final void render(InstructionLoaderViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        getDispatcher$RabbitSentinelAndroid_release().dispatchEvent(InstructionLoaderEvent.UiDisplayed.INSTANCE);
    }

    public final void setDispatcher$RabbitSentinelAndroid_release(EventDispatcher<? super InstructionLoaderEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}
