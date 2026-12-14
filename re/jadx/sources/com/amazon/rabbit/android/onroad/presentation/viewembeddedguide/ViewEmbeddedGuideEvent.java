package com.amazon.rabbit.android.onroad.presentation.viewembeddedguide;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ViewEmbeddedGuideInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideEvent;", "", "<init>", "()V", "PrimaryButtonClicked", "SecondaryButtonClicked", "Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideEvent$SecondaryButtonClicked;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewEmbeddedGuideEvent {

    /* JADX INFO: compiled from: ViewEmbeddedGuideInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends ViewEmbeddedGuideEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ViewEmbeddedGuideInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideEvent$SecondaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecondaryButtonClicked extends ViewEmbeddedGuideEvent {
        public static final SecondaryButtonClicked INSTANCE = new SecondaryButtonClicked();

        private SecondaryButtonClicked() {
            super(null);
        }
    }

    private ViewEmbeddedGuideEvent() {
    }

    public /* synthetic */ ViewEmbeddedGuideEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
