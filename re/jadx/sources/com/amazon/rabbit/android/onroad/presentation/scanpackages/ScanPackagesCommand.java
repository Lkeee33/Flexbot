package com.amazon.rabbit.android.onroad.presentation.scanpackages;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.scanpackages.ButtonState;
import com.amazon.rabbit.android.onroad.core.scanpackages.ButtonStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackagesInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand;", "", "<init>", "()V", "UpdateButton", "RefreshPackageTree", "ShowHelpMenuView", "HideHelpMenuView", "Complete", "LaunchDogHazardFeedback", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$HideHelpMenuView;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$LaunchDogHazardFeedback;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$RefreshPackageTree;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$ShowHelpMenuView;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$UpdateButton;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanPackagesCommand {

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Complete extends ScanPackagesCommand {
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$HideHelpMenuView;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HideHelpMenuView extends ScanPackagesCommand {
        public static final HideHelpMenuView INSTANCE = new HideHelpMenuView();

        private HideHelpMenuView() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$LaunchDogHazardFeedback;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchDogHazardFeedback extends ScanPackagesCommand {
        public static final LaunchDogHazardFeedback INSTANCE = new LaunchDogHazardFeedback();

        private LaunchDogHazardFeedback() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$RefreshPackageTree;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshPackageTree extends ScanPackagesCommand {
        public static final RefreshPackageTree INSTANCE = new RefreshPackageTree();

        private RefreshPackageTree() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$ShowHelpMenuView;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowHelpMenuView extends ScanPackagesCommand {
        public static final ShowHelpMenuView INSTANCE = new ShowHelpMenuView();

        private ShowHelpMenuView() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand$UpdateButton;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesCommand;", "text", "", "buttonState", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonState;", "buttonStyle", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonStyle;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonState;Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonStyle;)V", "getText", "()Ljava/lang/String;", "getButtonState", "()Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonState;", "getButtonStyle", "()Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonStyle;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateButton extends ScanPackagesCommand {
        private final ButtonState buttonState;
        private final ButtonStyle buttonStyle;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateButton(String str, ButtonState buttonState, ButtonStyle buttonStyle) {
            super(null);
            Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
            this.text = str;
            this.buttonState = buttonState;
            this.buttonStyle = buttonStyle;
        }

        public static /* synthetic */ UpdateButton copy$default(UpdateButton updateButton, String str, ButtonState buttonState, ButtonStyle buttonStyle, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = updateButton.text;
            }
            if ((i2 & 2) != 0) {
                buttonState = updateButton.buttonState;
            }
            if ((i2 & 4) != 0) {
                buttonStyle = updateButton.buttonStyle;
            }
            return updateButton.copy(str, buttonState, buttonStyle);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ButtonState getButtonState() {
            return this.buttonState;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ButtonStyle getButtonStyle() {
            return this.buttonStyle;
        }

        public final UpdateButton copy(String text, ButtonState buttonState, ButtonStyle buttonStyle) {
            Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
            return new UpdateButton(text, buttonState, buttonStyle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateButton)) {
                return false;
            }
            UpdateButton updateButton = (UpdateButton) other;
            return Intrinsics.areEqual(this.text, updateButton.text) && this.buttonState == updateButton.buttonState && this.buttonStyle == updateButton.buttonStyle;
        }

        public final ButtonState getButtonState() {
            return this.buttonState;
        }

        public final ButtonStyle getButtonStyle() {
            return this.buttonStyle;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ButtonState buttonState = this.buttonState;
            return this.buttonStyle.hashCode() + ((iHashCode + (buttonState != null ? buttonState.hashCode() : 0)) * 31);
        }

        public String toString() {
            return "UpdateButton(text=" + this.text + ", buttonState=" + this.buttonState + ", buttonStyle=" + this.buttonStyle + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanPackagesCommand() {
    }

    public /* synthetic */ ScanPackagesCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
