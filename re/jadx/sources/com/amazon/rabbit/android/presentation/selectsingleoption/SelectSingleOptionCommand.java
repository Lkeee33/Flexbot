package com.amazon.rabbit.android.presentation.selectsingleoption;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand;", "", "<init>", "()V", "NotifyOptionSelected", "Complete", "NotifyMoreOptionClicked", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand$NotifyMoreOptionClicked;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand$NotifyOptionSelected;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectSingleOptionCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand;", "option", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "<init>", "(Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;)V", "getOption$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends SelectSingleOptionCommand {
        public static final int $stable = 8;
        private final SelectSingleOption option;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(SelectSingleOption option) {
            super(null);
            Intrinsics.checkNotNullParameter(option, "option");
            this.option = option;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, SelectSingleOption selectSingleOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectSingleOption = complete.option;
            }
            return complete.copy(selectSingleOption);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final SelectSingleOption getOption() {
            return this.option;
        }

        public final Complete copy(SelectSingleOption option) {
            Intrinsics.checkNotNullParameter(option, "option");
            return new Complete(option);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.option, ((Complete) other).option);
        }

        public final SelectSingleOption getOption$RabbitAndroidCommon_release() {
            return this.option;
        }

        public int hashCode() {
            return this.option.hashCode();
        }

        public String toString() {
            return "Complete(option=" + this.option + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand$NotifyMoreOptionClicked;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand;", "option", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "<init>", "(Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;)V", "getOption", "()Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotifyMoreOptionClicked extends SelectSingleOptionCommand {
        public static final int $stable = 8;
        private final SelectSingleOption option;

        public NotifyMoreOptionClicked(SelectSingleOption selectSingleOption) {
            super(null);
            this.option = selectSingleOption;
        }

        public static /* synthetic */ NotifyMoreOptionClicked copy$default(NotifyMoreOptionClicked notifyMoreOptionClicked, SelectSingleOption selectSingleOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectSingleOption = notifyMoreOptionClicked.option;
            }
            return notifyMoreOptionClicked.copy(selectSingleOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelectSingleOption getOption() {
            return this.option;
        }

        public final NotifyMoreOptionClicked copy(SelectSingleOption option) {
            return new NotifyMoreOptionClicked(option);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotifyMoreOptionClicked) && Intrinsics.areEqual(this.option, ((NotifyMoreOptionClicked) other).option);
        }

        public final SelectSingleOption getOption() {
            return this.option;
        }

        public int hashCode() {
            SelectSingleOption selectSingleOption = this.option;
            if (selectSingleOption == null) {
                return 0;
            }
            return selectSingleOption.hashCode();
        }

        public String toString() {
            return "NotifyMoreOptionClicked(option=" + this.option + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand$NotifyOptionSelected;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionCommand;", "option", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "<init>", "(Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;)V", "getOption", "()Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotifyOptionSelected extends SelectSingleOptionCommand {
        public static final int $stable = 8;
        private final SelectSingleOption option;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotifyOptionSelected(SelectSingleOption option) {
            super(null);
            Intrinsics.checkNotNullParameter(option, "option");
            this.option = option;
        }

        public static /* synthetic */ NotifyOptionSelected copy$default(NotifyOptionSelected notifyOptionSelected, SelectSingleOption selectSingleOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectSingleOption = notifyOptionSelected.option;
            }
            return notifyOptionSelected.copy(selectSingleOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelectSingleOption getOption() {
            return this.option;
        }

        public final NotifyOptionSelected copy(SelectSingleOption option) {
            Intrinsics.checkNotNullParameter(option, "option");
            return new NotifyOptionSelected(option);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotifyOptionSelected) && Intrinsics.areEqual(this.option, ((NotifyOptionSelected) other).option);
        }

        public final SelectSingleOption getOption() {
            return this.option;
        }

        public int hashCode() {
            return this.option.hashCode();
        }

        public String toString() {
            return "NotifyOptionSelected(option=" + this.option + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SelectSingleOptionCommand() {
    }

    public /* synthetic */ SelectSingleOptionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
