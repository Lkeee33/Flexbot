package com.amazon.flex.scheduling.validation.presentation.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewEvent;
import com.amazon.flex.scheduling.validation.ValidationActionSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationViewEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/validation/presentation/mvi/ValidationViewEvent;", "Lcom/amazon/flex/scheduling/mvi/ViewEvent;", "CancelActionClicked", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ValidationViewEvent extends ViewEvent {

    /* JADX INFO: compiled from: ValidationViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/validation/presentation/mvi/ValidationViewEvent$CancelActionClicked;", "Lcom/amazon/flex/scheduling/validation/presentation/mvi/ValidationViewEvent;", "actionSource", "Lcom/amazon/flex/scheduling/validation/ValidationActionSource;", "<init>", "(Lcom/amazon/flex/scheduling/validation/ValidationActionSource;)V", "getActionSource", "()Lcom/amazon/flex/scheduling/validation/ValidationActionSource;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CancelActionClicked implements ValidationViewEvent {
        public static final int $stable = 0;
        private final ValidationActionSource actionSource;

        public CancelActionClicked(ValidationActionSource actionSource) {
            Intrinsics.checkNotNullParameter(actionSource, "actionSource");
            this.actionSource = actionSource;
        }

        public final ValidationActionSource getActionSource() {
            return this.actionSource;
        }
    }
}
