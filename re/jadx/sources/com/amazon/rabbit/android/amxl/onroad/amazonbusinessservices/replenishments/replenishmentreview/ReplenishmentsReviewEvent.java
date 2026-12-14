package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentreview;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReplenishmentsReviewInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentreview/ReplenishmentsReviewEvent;", "", "<init>", "()V", "Initialize", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentreview/ReplenishmentsReviewEvent$Initialize;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReplenishmentsReviewEvent {

    /* JADX INFO: compiled from: ReplenishmentsReviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentreview/ReplenishmentsReviewEvent$Initialize;", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentreview/ReplenishmentsReviewEvent;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends ReplenishmentsReviewEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    private ReplenishmentsReviewEvent() {
    }

    public /* synthetic */ ReplenishmentsReviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
