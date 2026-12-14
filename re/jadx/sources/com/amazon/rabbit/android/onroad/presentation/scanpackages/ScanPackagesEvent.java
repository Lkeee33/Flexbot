package com.amazon.rabbit.android.onroad.presentation.scanpackages;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.scanpackages.ButtonState;
import com.amazon.rabbit.android.onroad.core.scanpackages.ButtonStyle;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackagesInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "", "<init>", "()V", "Initialize", "UpdateButton", "RefreshPackageTree", "PrimaryButtonClicked", "LocalHelpMenuSelected", "LocalHelpMenuCompleted", "ReportDogHazardSelected", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$Initialize;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$LocalHelpMenuCompleted;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$LocalHelpMenuSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$RefreshPackageTree;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$ReportDogHazardSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$UpdateButton;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanPackagesEvent {

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$Initialize;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "root", "Lcom/amazon/treeadapter/TreeNode;", "isCardless", "", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Z)V", "getRoot", "()Lcom/amazon/treeadapter/TreeNode;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends ScanPackagesEvent {
        private final boolean isCardless;
        private final TreeNode root;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(TreeNode root, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(root, "root");
            this.root = root;
            this.isCardless = z2;
        }

        public static /* synthetic */ Initialize copy$default(Initialize initialize, TreeNode treeNode, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = initialize.root;
            }
            if ((i2 & 2) != 0) {
                z2 = initialize.isCardless;
            }
            return initialize.copy(treeNode, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TreeNode getRoot() {
            return this.root;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsCardless() {
            return this.isCardless;
        }

        public final Initialize copy(TreeNode root, boolean isCardless) {
            Intrinsics.checkNotNullParameter(root, "root");
            return new Initialize(root, isCardless);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initialize)) {
                return false;
            }
            Initialize initialize = (Initialize) other;
            return Intrinsics.areEqual(this.root, initialize.root) && this.isCardless == initialize.isCardless;
        }

        public final TreeNode getRoot() {
            return this.root;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isCardless) + (this.root.hashCode() * 31);
        }

        public final boolean isCardless() {
            return this.isCardless;
        }

        public String toString() {
            return "Initialize(root=" + this.root + ", isCardless=" + this.isCardless + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$LocalHelpMenuCompleted;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LocalHelpMenuCompleted extends ScanPackagesEvent {
        public static final LocalHelpMenuCompleted INSTANCE = new LocalHelpMenuCompleted();

        private LocalHelpMenuCompleted() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$LocalHelpMenuSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LocalHelpMenuSelected extends ScanPackagesEvent {
        public static final LocalHelpMenuSelected INSTANCE = new LocalHelpMenuSelected();

        private LocalHelpMenuSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends ScanPackagesEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$RefreshPackageTree;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshPackageTree extends ScanPackagesEvent {
        public static final RefreshPackageTree INSTANCE = new RefreshPackageTree();

        private RefreshPackageTree() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$ReportDogHazardSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReportDogHazardSelected extends ScanPackagesEvent {
        public static final ReportDogHazardSelected INSTANCE = new ReportDogHazardSelected();

        private ReportDogHazardSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent$UpdateButton;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesEvent;", "text", "", "buttonState", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonState;", "buttonStyle", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonStyle;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonState;Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonStyle;)V", "getText", "()Ljava/lang/String;", "getButtonState", "()Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonState;", "getButtonStyle", "()Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonStyle;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateButton extends ScanPackagesEvent {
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

    private ScanPackagesEvent() {
    }

    public /* synthetic */ ScanPackagesEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
