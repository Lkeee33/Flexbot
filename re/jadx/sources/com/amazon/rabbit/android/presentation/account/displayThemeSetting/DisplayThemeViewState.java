package com.amazon.rabbit.android.presentation.account.displayThemeSetting;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayThemeInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeViewState;", "", "<init>", "()V", "Empty", "Setup", "Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeViewState$Empty;", "Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeViewState$Setup;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayThemeViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DisplayThemeInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeViewState$Empty;", "Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends DisplayThemeViewState {
        public static final int $stable = 0;
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayThemeInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeViewState;", "optionSelected", "Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeOptions;", "<init>", "(Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeOptions;)V", "getOptionSelected", "()Lcom/amazon/rabbit/android/presentation/account/displayThemeSetting/DisplayThemeOptions;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends DisplayThemeViewState {
        public static final int $stable = 0;
        private final DisplayThemeOptions optionSelected;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(DisplayThemeOptions optionSelected) {
            super(null);
            Intrinsics.checkNotNullParameter(optionSelected, "optionSelected");
            this.optionSelected = optionSelected;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, DisplayThemeOptions displayThemeOptions, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                displayThemeOptions = setup.optionSelected;
            }
            return setup.copy(displayThemeOptions);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DisplayThemeOptions getOptionSelected() {
            return this.optionSelected;
        }

        public final Setup copy(DisplayThemeOptions optionSelected) {
            Intrinsics.checkNotNullParameter(optionSelected, "optionSelected");
            return new Setup(optionSelected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && this.optionSelected == ((Setup) other).optionSelected;
        }

        public final DisplayThemeOptions getOptionSelected() {
            return this.optionSelected;
        }

        public int hashCode() {
            return this.optionSelected.hashCode();
        }

        public String toString() {
            return "Setup(optionSelected=" + this.optionSelected + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private DisplayThemeViewState() {
    }

    public /* synthetic */ DisplayThemeViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
