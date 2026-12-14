package com.amazon.flex.scheduling.offers.presentation.footerbuttonsview;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsCommand;", "", "<init>", "()V", "AttachFooterButtons", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsCommand$AttachFooterButtons;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ODFooterButtonsCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsCommand$AttachFooterButtons;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsCommand;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachFooterButtons extends ODFooterButtonsCommand {
        public static final int $stable = 0;
        public static final AttachFooterButtons INSTANCE = new AttachFooterButtons();

        private AttachFooterButtons() {
            super(null);
        }
    }

    private ODFooterButtonsCommand() {
    }

    public /* synthetic */ ODFooterButtonsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
