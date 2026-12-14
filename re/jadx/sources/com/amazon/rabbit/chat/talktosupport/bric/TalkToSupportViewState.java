package com.amazon.rabbit.chat.talktosupport.bric;

import com.amazon.rabbit.android.guidance.GuidanceActions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TalkToSupportInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState;", "", "<init>", "()V", "Empty", "LoadingSDSWebView", GuidanceActions.DISMISSED, "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState$Dismissed;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState$Empty;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState$LoadingSDSWebView;", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TalkToSupportViewState {

    /* JADX INFO: compiled from: TalkToSupportInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState$Dismissed;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState;", "<init>", "()V", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Dismissed extends TalkToSupportViewState {
        public static final Dismissed INSTANCE = new Dismissed();

        private Dismissed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TalkToSupportInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState$Empty;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState;", "<init>", "()V", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends TalkToSupportViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TalkToSupportInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState$LoadingSDSWebView;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportViewState;", "<init>", "()V", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadingSDSWebView extends TalkToSupportViewState {
        public static final LoadingSDSWebView INSTANCE = new LoadingSDSWebView();

        private LoadingSDSWebView() {
            super(null);
        }
    }

    private TalkToSupportViewState() {
    }

    public /* synthetic */ TalkToSupportViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
