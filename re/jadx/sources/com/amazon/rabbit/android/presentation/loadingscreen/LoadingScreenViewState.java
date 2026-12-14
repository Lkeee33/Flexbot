package com.amazon.rabbit.android.presentation.loadingscreen;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingScreenInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenViewState;", "", "<init>", "()V", "Idle", "UpdateProgress", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenViewState$Idle;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenViewState$UpdateProgress;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingScreenViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenViewState$Idle;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenViewState;", "loadingMessage", "", "backgroundStyle", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenBackground;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenBackground;)V", "getLoadingMessage", "()Ljava/lang/String;", "getBackgroundStyle", "()Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenBackground;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends LoadingScreenViewState {
        public static final int $stable = 0;
        private final LoadingScreenBackground backgroundStyle;
        private final String loadingMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Idle(String str, LoadingScreenBackground backgroundStyle) {
            super(null);
            Intrinsics.checkNotNullParameter(backgroundStyle, "backgroundStyle");
            this.loadingMessage = str;
            this.backgroundStyle = backgroundStyle;
        }

        public static /* synthetic */ Idle copy$default(Idle idle, String str, LoadingScreenBackground loadingScreenBackground, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = idle.loadingMessage;
            }
            if ((i2 & 2) != 0) {
                loadingScreenBackground = idle.backgroundStyle;
            }
            return idle.copy(str, loadingScreenBackground);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLoadingMessage() {
            return this.loadingMessage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LoadingScreenBackground getBackgroundStyle() {
            return this.backgroundStyle;
        }

        public final Idle copy(String loadingMessage, LoadingScreenBackground backgroundStyle) {
            Intrinsics.checkNotNullParameter(backgroundStyle, "backgroundStyle");
            return new Idle(loadingMessage, backgroundStyle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) other;
            return Intrinsics.areEqual(this.loadingMessage, idle.loadingMessage) && this.backgroundStyle == idle.backgroundStyle;
        }

        public final LoadingScreenBackground getBackgroundStyle() {
            return this.backgroundStyle;
        }

        public final String getLoadingMessage() {
            return this.loadingMessage;
        }

        public int hashCode() {
            String str = this.loadingMessage;
            return this.backgroundStyle.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return "Idle(loadingMessage=" + this.loadingMessage + ", backgroundStyle=" + this.backgroundStyle + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenViewState$UpdateProgress;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenViewState;", "progress", "", "<init>", "(I)V", "getProgress", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateProgress extends LoadingScreenViewState {
        public static final int $stable = 0;
        private final int progress;

        public UpdateProgress(int i2) {
            super(null);
            this.progress = i2;
        }

        public static /* synthetic */ UpdateProgress copy$default(UpdateProgress updateProgress, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = updateProgress.progress;
            }
            return updateProgress.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        public final UpdateProgress copy(int progress) {
            return new UpdateProgress(progress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateProgress) && this.progress == ((UpdateProgress) other).progress;
        }

        public final int getProgress() {
            return this.progress;
        }

        public int hashCode() {
            return Integer.hashCode(this.progress);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.progress, "UpdateProgress(progress=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LoadingScreenViewState() {
    }

    public /* synthetic */ LoadingScreenViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
