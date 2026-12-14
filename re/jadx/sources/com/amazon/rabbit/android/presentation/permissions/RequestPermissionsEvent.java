package com.amazon.rabbit.android.presentation.permissions;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent;", "", "<init>", "()V", "LaunchRequestPermissionsView", "OnContinueButtonClicked", "OnLaunchSettingsClicked", "OnRequestPermissionsResult", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$LaunchRequestPermissionsView;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$OnContinueButtonClicked;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$OnLaunchSettingsClicked;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$OnRequestPermissionsResult;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RequestPermissionsEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$LaunchRequestPermissionsView;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchRequestPermissionsView extends RequestPermissionsEvent {
        public static final int $stable = 0;
        public static final LaunchRequestPermissionsView INSTANCE = new LaunchRequestPermissionsView();

        private LaunchRequestPermissionsView() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$OnContinueButtonClicked;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnContinueButtonClicked extends RequestPermissionsEvent {
        public static final int $stable = 0;
        public static final OnContinueButtonClicked INSTANCE = new OnContinueButtonClicked();

        private OnContinueButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$OnLaunchSettingsClicked;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnLaunchSettingsClicked extends RequestPermissionsEvent {
        public static final int $stable = 0;
        public static final OnLaunchSettingsClicked INSTANCE = new OnLaunchSettingsClicked();

        private OnLaunchSettingsClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J*\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0004HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$OnRequestPermissionsResult;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent;", "permissions", "", "", "grantResults", "", "<init>", "([Ljava/lang/String;[I)V", "getPermissions", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getGrantResults", "()[I", "component1", "component2", "copy", "([Ljava/lang/String;[I)Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsEvent$OnRequestPermissionsResult;", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnRequestPermissionsResult extends RequestPermissionsEvent {
        public static final int $stable = 8;
        private final int[] grantResults;
        private final String[] permissions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnRequestPermissionsResult(String[] permissions, int[] grantResults) {
            super(null);
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            this.permissions = permissions;
            this.grantResults = grantResults;
        }

        public static /* synthetic */ OnRequestPermissionsResult copy$default(OnRequestPermissionsResult onRequestPermissionsResult, String[] strArr, int[] iArr, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                strArr = onRequestPermissionsResult.permissions;
            }
            if ((i2 & 2) != 0) {
                iArr = onRequestPermissionsResult.grantResults;
            }
            return onRequestPermissionsResult.copy(strArr, iArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String[] getPermissions() {
            return this.permissions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int[] getGrantResults() {
            return this.grantResults;
        }

        public final OnRequestPermissionsResult copy(String[] permissions, int[] grantResults) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            return new OnRequestPermissionsResult(permissions, grantResults);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnRequestPermissionsResult)) {
                return false;
            }
            OnRequestPermissionsResult onRequestPermissionsResult = (OnRequestPermissionsResult) other;
            return Intrinsics.areEqual(this.permissions, onRequestPermissionsResult.permissions) && Intrinsics.areEqual(this.grantResults, onRequestPermissionsResult.grantResults);
        }

        public final int[] getGrantResults() {
            return this.grantResults;
        }

        public final String[] getPermissions() {
            return this.permissions;
        }

        public int hashCode() {
            return Arrays.hashCode(this.grantResults) + (Arrays.hashCode(this.permissions) * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("OnRequestPermissionsResult(permissions=", Arrays.toString(this.permissions), ", grantResults=", Arrays.toString(this.grantResults), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private RequestPermissionsEvent() {
    }

    public /* synthetic */ RequestPermissionsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
