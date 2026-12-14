package com.amazon.rabbit.android.presentation.scan.spoo;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.view.Toolbar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpooVerifyInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyViewState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyViewState$Setup;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SpooVerifyViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SpooVerifyInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyViewState;", "titleText", "", "helpOptions", "", "Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitleText", "()Ljava/lang/String;", "getHelpOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends SpooVerifyViewState {
        public static final int $stable = 8;
        private final List<Toolbar.HelpOption> helpOptions;
        private final String titleText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(String titleText, List<Toolbar.HelpOption> helpOptions) {
            super(null);
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(helpOptions, "helpOptions");
            this.titleText = titleText;
            this.helpOptions = helpOptions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Setup copy$default(Setup setup, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.titleText;
            }
            if ((i2 & 2) != 0) {
                list = setup.helpOptions;
            }
            return setup.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        public final List<Toolbar.HelpOption> component2() {
            return this.helpOptions;
        }

        public final Setup copy(String titleText, List<Toolbar.HelpOption> helpOptions) {
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(helpOptions, "helpOptions");
            return new Setup(titleText, helpOptions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.titleText, setup.titleText) && Intrinsics.areEqual(this.helpOptions, setup.helpOptions);
        }

        public final List<Toolbar.HelpOption> getHelpOptions() {
            return this.helpOptions;
        }

        public final String getTitleText() {
            return this.titleText;
        }

        public int hashCode() {
            return this.helpOptions.hashCode() + (this.titleText.hashCode() * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("Setup(titleText=", this.titleText, ", helpOptions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.helpOptions);
        }
    }

    private SpooVerifyViewState() {
    }

    public /* synthetic */ SpooVerifyViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
