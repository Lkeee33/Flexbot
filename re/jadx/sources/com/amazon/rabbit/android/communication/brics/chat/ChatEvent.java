package com.amazon.rabbit.android.communication.brics.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChatInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent;", "", "<init>", "()V", "CallButtonClicked", "AddressClicked", "UpdateReadTime", "HelpButtonClicked", "MessageButtonClicked", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$AddressClicked;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$CallButtonClicked;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$HelpButtonClicked;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$MessageButtonClicked;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$UpdateReadTime;", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChatEvent {

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$AddressClicked;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AddressClicked extends ChatEvent {
        public static final AddressClicked INSTANCE = new AddressClicked();

        private AddressClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$CallButtonClicked;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CallButtonClicked extends ChatEvent {
        public static final CallButtonClicked INSTANCE = new CallButtonClicked();

        private CallButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$HelpButtonClicked;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HelpButtonClicked extends ChatEvent {
        public static final HelpButtonClicked INSTANCE = new HelpButtonClicked();

        private HelpButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$MessageButtonClicked;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MessageButtonClicked extends ChatEvent {
        public static final MessageButtonClicked INSTANCE = new MessageButtonClicked();

        private MessageButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent$UpdateReadTime;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatEvent;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateReadTime extends ChatEvent {
        public static final UpdateReadTime INSTANCE = new UpdateReadTime();

        private UpdateReadTime() {
            super(null);
        }
    }

    private ChatEvent() {
    }

    public /* synthetic */ ChatEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
