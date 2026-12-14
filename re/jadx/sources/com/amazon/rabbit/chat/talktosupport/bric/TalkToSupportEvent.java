package com.amazon.rabbit.chat.talktosupport.bric;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TalkToSupportInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportEvent;", "", "<init>", "()V", "Initialize", "Dismiss", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportEvent$Dismiss;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportEvent$Initialize;", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TalkToSupportEvent {

    /* JADX INFO: compiled from: TalkToSupportInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportEvent$Dismiss;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportEvent;", "<init>", "()V", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Dismiss extends TalkToSupportEvent {
        public static final Dismiss INSTANCE = new Dismiss();

        private Dismiss() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TalkToSupportInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportEvent$Initialize;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportEvent;", "<init>", "()V", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends TalkToSupportEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    private TalkToSupportEvent() {
    }

    public /* synthetic */ TalkToSupportEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
