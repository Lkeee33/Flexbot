package com.amazon.rabbit.android.presentation.selectsingleoption;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent;", "", "<init>", "()V", "GetOptions", "OptionSelected", "HideAllExcept", "MoreOptionClicked", "ClearAllItems", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$ClearAllItems;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$GetOptions;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$HideAllExcept;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$MoreOptionClicked;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$OptionSelected;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectSingleOptionEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$ClearAllItems;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearAllItems extends SelectSingleOptionEvent {
        public static final int $stable = 0;
        public static final ClearAllItems INSTANCE = new ClearAllItems();

        private ClearAllItems() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$GetOptions;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetOptions extends SelectSingleOptionEvent {
        public static final int $stable = 0;
        public static final GetOptions INSTANCE = new GetOptions();

        private GetOptions() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$HideAllExcept;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent;", "option", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "<init>", "(Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;)V", "getOption$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HideAllExcept extends SelectSingleOptionEvent {
        public static final int $stable = 8;
        private final SelectSingleOption option;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HideAllExcept(SelectSingleOption option) {
            super(null);
            Intrinsics.checkNotNullParameter(option, "option");
            this.option = option;
        }

        public static /* synthetic */ HideAllExcept copy$default(HideAllExcept hideAllExcept, SelectSingleOption selectSingleOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectSingleOption = hideAllExcept.option;
            }
            return hideAllExcept.copy(selectSingleOption);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final SelectSingleOption getOption() {
            return this.option;
        }

        public final HideAllExcept copy(SelectSingleOption option) {
            Intrinsics.checkNotNullParameter(option, "option");
            return new HideAllExcept(option);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HideAllExcept) && Intrinsics.areEqual(this.option, ((HideAllExcept) other).option);
        }

        public final SelectSingleOption getOption$RabbitAndroidCommon_release() {
            return this.option;
        }

        public int hashCode() {
            return this.option.hashCode();
        }

        public String toString() {
            return "HideAllExcept(option=" + this.option + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$MoreOptionClicked;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MoreOptionClicked extends SelectSingleOptionEvent {
        public static final int $stable = 0;
        public static final MoreOptionClicked INSTANCE = new MoreOptionClicked();

        private MoreOptionClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent$OptionSelected;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionEvent;", ViewProps.POSITION, "", "<init>", "(I)V", "getPosition$RabbitAndroidCommon_release", "()I", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OptionSelected extends SelectSingleOptionEvent {
        public static final int $stable = 0;
        private final int position;

        public OptionSelected(int i2) {
            super(null);
            this.position = i2;
        }

        public static /* synthetic */ OptionSelected copy$default(OptionSelected optionSelected, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = optionSelected.position;
            }
            return optionSelected.copy(i2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public final OptionSelected copy(int position) {
            return new OptionSelected(position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OptionSelected) && this.position == ((OptionSelected) other).position;
        }

        public final int getPosition$RabbitAndroidCommon_release() {
            return this.position;
        }

        public int hashCode() {
            return Integer.hashCode(this.position);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.position, "OptionSelected(position=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SelectSingleOptionEvent() {
    }

    public /* synthetic */ SelectSingleOptionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
