package com.amazon.rabbit.android.onroad.presentation.watchvideo;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WatchVideoInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent;", "", "<init>", "()V", "LoadVideo", "ReplayVideoRequested", "PrimaryButtonClicked", "VideoPaused", "OnViewPaused", "OnViewResumed", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$LoadVideo;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$OnViewPaused;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$OnViewResumed;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$ReplayVideoRequested;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$VideoPaused;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WatchVideoEvent {

    /* JADX INFO: compiled from: WatchVideoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$LoadVideo;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadVideo extends WatchVideoEvent {
        public static final LoadVideo INSTANCE = new LoadVideo();

        private LoadVideo() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WatchVideoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$OnViewPaused;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewPaused extends WatchVideoEvent {
        public static final OnViewPaused INSTANCE = new OnViewPaused();

        private OnViewPaused() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WatchVideoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$OnViewResumed;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewResumed extends WatchVideoEvent {
        public static final OnViewResumed INSTANCE = new OnViewResumed();

        private OnViewResumed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WatchVideoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends WatchVideoEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WatchVideoInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$ReplayVideoRequested;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReplayVideoRequested extends WatchVideoEvent {
        public static final ReplayVideoRequested INSTANCE = new ReplayVideoRequested();

        private ReplayVideoRequested() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WatchVideoInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent$VideoPaused;", "Lcom/amazon/rabbit/android/onroad/presentation/watchvideo/WatchVideoEvent;", ViewProps.POSITION, "", "<init>", "(I)V", "getPosition", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VideoPaused extends WatchVideoEvent {
        private final int position;

        public VideoPaused(int i2) {
            super(null);
            this.position = i2;
        }

        public static /* synthetic */ VideoPaused copy$default(VideoPaused videoPaused, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = videoPaused.position;
            }
            return videoPaused.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public final VideoPaused copy(int position) {
            return new VideoPaused(position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VideoPaused) && this.position == ((VideoPaused) other).position;
        }

        public final int getPosition() {
            return this.position;
        }

        public int hashCode() {
            return Integer.hashCode(this.position);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.position, "VideoPaused(position=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private WatchVideoEvent() {
    }

    public /* synthetic */ WatchVideoEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
