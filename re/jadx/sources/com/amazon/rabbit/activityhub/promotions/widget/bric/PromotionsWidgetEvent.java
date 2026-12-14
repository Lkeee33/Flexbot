package com.amazon.rabbit.activityhub.promotions.widget.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PromotionsWidgetInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/activityhub/promotions/widget/bric/PromotionsWidgetEvent;", "", "<init>", "()V", "PromotionsDetailsClicked", "Lcom/amazon/rabbit/activityhub/promotions/widget/bric/PromotionsWidgetEvent$PromotionsDetailsClicked;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PromotionsWidgetEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PromotionsWidgetInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/activityhub/promotions/widget/bric/PromotionsWidgetEvent$PromotionsDetailsClicked;", "Lcom/amazon/rabbit/activityhub/promotions/widget/bric/PromotionsWidgetEvent;", "<init>", "()V", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PromotionsDetailsClicked extends PromotionsWidgetEvent {
        public static final int $stable = 0;
        public static final PromotionsDetailsClicked INSTANCE = new PromotionsDetailsClicked();

        private PromotionsDetailsClicked() {
            super(null);
        }
    }

    private PromotionsWidgetEvent() {
    }

    public /* synthetic */ PromotionsWidgetEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
