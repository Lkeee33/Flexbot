package com.amazon.rabbit.platform.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PlatformHelpExtension.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction;", "", "<init>", "()V", "HelpClicked", "Disconnected", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction$Disconnected;", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction$HelpClicked;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PlatformHelpListenerAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PlatformHelpExtension.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction$Disconnected;", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction;", "<init>", "()V", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Disconnected extends PlatformHelpListenerAction {
        public static final int $stable = 0;
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PlatformHelpExtension.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction$HelpClicked;", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction;", "<init>", "()V", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HelpClicked extends PlatformHelpListenerAction {
        public static final int $stable = 0;
        public static final HelpClicked INSTANCE = new HelpClicked();

        private HelpClicked() {
            super(null);
        }
    }

    private PlatformHelpListenerAction() {
    }

    public /* synthetic */ PlatformHelpListenerAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
