package com.amazon.rabbit.android.presentation.presenttimeoutdialog;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogViewState;", "", "<init>", "()V", "resources", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;", "getResources", "()Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;", "Setup", "UpdateTimeRemaining", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogViewState$UpdateTimeRemaining;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PresentTimeOutDialogViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogViewState;", "resources", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;", "<init>", "(Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;)V", "getResources", "()Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends PresentTimeOutDialogViewState {
        public static final int $stable = 0;
        private final PresentTimeOutDialogResources resources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(PresentTimeOutDialogResources resources) {
            super(null);
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.resources = resources;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, PresentTimeOutDialogResources presentTimeOutDialogResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                presentTimeOutDialogResources = setup.resources;
            }
            return setup.copy(presentTimeOutDialogResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PresentTimeOutDialogResources getResources() {
            return this.resources;
        }

        public final Setup copy(PresentTimeOutDialogResources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new Setup(resources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.resources, ((Setup) other).resources);
        }

        @Override // com.amazon.rabbit.android.presentation.presenttimeoutdialog.PresentTimeOutDialogViewState
        public PresentTimeOutDialogResources getResources() {
            return this.resources;
        }

        public int hashCode() {
            return this.resources.hashCode();
        }

        public String toString() {
            return "Setup(resources=" + this.resources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogViewState$UpdateTimeRemaining;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogViewState;", "resources", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;", "<init>", "(Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;)V", "getResources", "()Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogResources;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateTimeRemaining extends PresentTimeOutDialogViewState {
        public static final int $stable = 0;
        private final PresentTimeOutDialogResources resources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateTimeRemaining(PresentTimeOutDialogResources resources) {
            super(null);
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.resources = resources;
        }

        public static /* synthetic */ UpdateTimeRemaining copy$default(UpdateTimeRemaining updateTimeRemaining, PresentTimeOutDialogResources presentTimeOutDialogResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                presentTimeOutDialogResources = updateTimeRemaining.resources;
            }
            return updateTimeRemaining.copy(presentTimeOutDialogResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PresentTimeOutDialogResources getResources() {
            return this.resources;
        }

        public final UpdateTimeRemaining copy(PresentTimeOutDialogResources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new UpdateTimeRemaining(resources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateTimeRemaining) && Intrinsics.areEqual(this.resources, ((UpdateTimeRemaining) other).resources);
        }

        @Override // com.amazon.rabbit.android.presentation.presenttimeoutdialog.PresentTimeOutDialogViewState
        public PresentTimeOutDialogResources getResources() {
            return this.resources;
        }

        public int hashCode() {
            return this.resources.hashCode();
        }

        public String toString() {
            return "UpdateTimeRemaining(resources=" + this.resources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PresentTimeOutDialogViewState() {
    }

    public /* synthetic */ PresentTimeOutDialogViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract PresentTimeOutDialogResources getResources();
}
