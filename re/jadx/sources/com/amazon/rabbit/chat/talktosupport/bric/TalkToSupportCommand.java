package com.amazon.rabbit.chat.talktosupport.bric;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TalkToSupportInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportCommand;", "", "<init>", "()V", "DismissBottomSheet", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportCommand$DismissBottomSheet;", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TalkToSupportCommand {

    /* JADX INFO: compiled from: TalkToSupportInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportCommand$DismissBottomSheet;", "Lcom/amazon/rabbit/chat/talktosupport/bric/TalkToSupportCommand;", "<init>", "()V", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissBottomSheet extends TalkToSupportCommand {
        public static final DismissBottomSheet INSTANCE = new DismissBottomSheet();

        private DismissBottomSheet() {
            super(null);
        }
    }

    private TalkToSupportCommand() {
    }

    public /* synthetic */ TalkToSupportCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
