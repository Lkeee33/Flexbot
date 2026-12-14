package com.squareup.workflow1.ui.modal;

import a.c$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AlertScreen {
    public final Map<Button, String> buttons;
    public final boolean cancelable;
    public final String message;
    public final Function1<Event, Unit> onEvent;
    public final String title;

    /* JADX INFO: compiled from: AlertScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/squareup/workflow1/ui/modal/AlertScreen$Button;", "", "(Ljava/lang/String;I)V", "POSITIVE", "NEGATIVE", "NEUTRAL", "wf1-container-common"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum Button {
        POSITIVE,
        NEGATIVE,
        NEUTRAL
    }

    /* JADX INFO: compiled from: AlertScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/squareup/workflow1/ui/modal/AlertScreen$Event;", "", "()V", "ButtonClicked", "Canceled", "Lcom/squareup/workflow1/ui/modal/AlertScreen$Event$ButtonClicked;", "Lcom/squareup/workflow1/ui/modal/AlertScreen$Event$Canceled;", "wf1-container-common"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class Event {

        /* JADX INFO: compiled from: AlertScreen.kt */
        public static final class ButtonClicked extends Event {
            public final Button button;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ButtonClicked(Button button) {
                super(0);
                Intrinsics.checkNotNullParameter(button, "button");
                this.button = button;
            }

            public static ButtonClicked copy$default(ButtonClicked buttonClicked, Button button, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    button = buttonClicked.button;
                }
                buttonClicked.getClass();
                Intrinsics.checkNotNullParameter(button, "button");
                return new ButtonClicked(button);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ButtonClicked) && this.button == ((ButtonClicked) obj).button;
            }

            public final int hashCode() {
                return this.button.hashCode();
            }

            public final String toString() {
                return "ButtonClicked(button=" + this.button + ')';
            }
        }

        /* JADX INFO: compiled from: AlertScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/squareup/workflow1/ui/modal/AlertScreen$Event$Canceled;", "Lcom/squareup/workflow1/ui/modal/AlertScreen$Event;", "()V", "wf1-container-common"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Canceled extends Event {
            public static final Canceled INSTANCE = new Canceled();

            private Canceled() {
                super(0);
            }
        }

        private Event() {
        }

        public /* synthetic */ Event(int i2) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AlertScreen(Map<Button, String> buttons, String message, String title, boolean z2, Function1<? super Event, Unit> onEvent) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        this.buttons = buttons;
        this.message = message;
        this.title = title;
        this.cancelable = z2;
        this.onEvent = onEvent;
    }

    public static AlertScreen copy$default(AlertScreen alertScreen, Map buttons, String message, String title, boolean z2, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            buttons = alertScreen.buttons;
        }
        if ((i2 & 2) != 0) {
            message = alertScreen.message;
        }
        if ((i2 & 4) != 0) {
            title = alertScreen.title;
        }
        if ((i2 & 8) != 0) {
            z2 = alertScreen.cancelable;
        }
        if ((i2 & 16) != 0) {
            function1 = alertScreen.onEvent;
        }
        Function1 onEvent = function1;
        alertScreen.getClass();
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        String str = title;
        return new AlertScreen(buttons, message, str, z2, onEvent);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(AlertScreen.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.squareup.workflow1.ui.modal.AlertScreen");
        }
        AlertScreen alertScreen = (AlertScreen) obj;
        return Intrinsics.areEqual(this.buttons, alertScreen.buttons) && Intrinsics.areEqual(this.message, alertScreen.message) && Intrinsics.areEqual(this.title, alertScreen.title) && this.cancelable == alertScreen.cancelable;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.cancelable) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.buttons.hashCode() * 31, 31, this.message), 31, this.title);
    }

    public final String toString() {
        return "AlertScreen(buttons=" + this.buttons + ", message=" + this.message + ", title=" + this.title + ", cancelable=" + this.cancelable + ", onEvent=" + this.onEvent + ')';
    }
}
