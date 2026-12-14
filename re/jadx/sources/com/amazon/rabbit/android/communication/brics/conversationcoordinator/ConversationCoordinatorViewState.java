package com.amazon.rabbit.android.communication.brics.conversationcoordinator;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConversationCoordinatorInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState;", "", "<init>", "()V", "DefaultLoading", "ChatLoading", "NoLoading", "Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState$ChatLoading;", "Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState$DefaultLoading;", "Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState$NoLoading;", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConversationCoordinatorViewState {

    /* JADX INFO: compiled from: ConversationCoordinatorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState$ChatLoading;", "Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ChatLoading extends ConversationCoordinatorViewState {
        public static final ChatLoading INSTANCE = new ChatLoading();

        private ChatLoading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConversationCoordinatorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState$DefaultLoading;", "Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultLoading extends ConversationCoordinatorViewState {
        public static final DefaultLoading INSTANCE = new DefaultLoading();

        private DefaultLoading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConversationCoordinatorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState$NoLoading;", "Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorViewState;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoLoading extends ConversationCoordinatorViewState {
        public static final NoLoading INSTANCE = new NoLoading();

        private NoLoading() {
            super(null);
        }
    }

    private ConversationCoordinatorViewState() {
    }

    public /* synthetic */ ConversationCoordinatorViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
