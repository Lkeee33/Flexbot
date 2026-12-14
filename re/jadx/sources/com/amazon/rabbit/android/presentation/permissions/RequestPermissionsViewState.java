package com.amazon.rabbit.android.presentation.permissions;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState;", "", "<init>", "()V", "RequestPermissions", "LaunchSettings", "ShowRationaleDialog", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState$LaunchSettings;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState$RequestPermissions;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState$ShowRationaleDialog;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RequestPermissionsViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState$LaunchSettings;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState;", "deniedPermissions", "", "", "<init>", "(Ljava/util/List;)V", "getDeniedPermissions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchSettings extends RequestPermissionsViewState {
        public static final int $stable = 8;
        private final List<String> deniedPermissions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LaunchSettings(List<String> deniedPermissions) {
            super(null);
            Intrinsics.checkNotNullParameter(deniedPermissions, "deniedPermissions");
            this.deniedPermissions = deniedPermissions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LaunchSettings copy$default(LaunchSettings launchSettings, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = launchSettings.deniedPermissions;
            }
            return launchSettings.copy(list);
        }

        public final List<String> component1() {
            return this.deniedPermissions;
        }

        public final LaunchSettings copy(List<String> deniedPermissions) {
            Intrinsics.checkNotNullParameter(deniedPermissions, "deniedPermissions");
            return new LaunchSettings(deniedPermissions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchSettings) && Intrinsics.areEqual(this.deniedPermissions, ((LaunchSettings) other).deniedPermissions);
        }

        public final List<String> getDeniedPermissions() {
            return this.deniedPermissions;
        }

        public int hashCode() {
            return this.deniedPermissions.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("LaunchSettings(deniedPermissions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.deniedPermissions);
        }
    }

    /* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState$RequestPermissions;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState;", "requiredPermissions", "", "", "missingPermissions", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getRequiredPermissions", "()Ljava/util/List;", "getMissingPermissions", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RequestPermissions extends RequestPermissionsViewState {
        public static final int $stable = 8;
        private final List<String> missingPermissions;
        private final List<String> requiredPermissions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestPermissions(List<String> requiredPermissions, List<String> missingPermissions) {
            super(null);
            Intrinsics.checkNotNullParameter(requiredPermissions, "requiredPermissions");
            Intrinsics.checkNotNullParameter(missingPermissions, "missingPermissions");
            this.requiredPermissions = requiredPermissions;
            this.missingPermissions = missingPermissions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestPermissions copy$default(RequestPermissions requestPermissions, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = requestPermissions.requiredPermissions;
            }
            if ((i2 & 2) != 0) {
                list2 = requestPermissions.missingPermissions;
            }
            return requestPermissions.copy(list, list2);
        }

        public final List<String> component1() {
            return this.requiredPermissions;
        }

        public final List<String> component2() {
            return this.missingPermissions;
        }

        public final RequestPermissions copy(List<String> requiredPermissions, List<String> missingPermissions) {
            Intrinsics.checkNotNullParameter(requiredPermissions, "requiredPermissions");
            Intrinsics.checkNotNullParameter(missingPermissions, "missingPermissions");
            return new RequestPermissions(requiredPermissions, missingPermissions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestPermissions)) {
                return false;
            }
            RequestPermissions requestPermissions = (RequestPermissions) other;
            return Intrinsics.areEqual(this.requiredPermissions, requestPermissions.requiredPermissions) && Intrinsics.areEqual(this.missingPermissions, requestPermissions.missingPermissions);
        }

        public final List<String> getMissingPermissions() {
            return this.missingPermissions;
        }

        public final List<String> getRequiredPermissions() {
            return this.requiredPermissions;
        }

        public int hashCode() {
            return this.missingPermissions.hashCode() + (this.requiredPermissions.hashCode() * 31);
        }

        public String toString() {
            return CascadingMenuPopup$$ExternalSyntheticOutline0.m("RequestPermissions(requiredPermissions=", ", missingPermissions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.requiredPermissions, this.missingPermissions);
        }
    }

    /* JADX INFO: compiled from: RequestPermissionsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState$ShowRationaleDialog;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsViewState;", "requiredPermissions", "", "", "missingPermissions", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getRequiredPermissions", "()Ljava/util/List;", "getMissingPermissions", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowRationaleDialog extends RequestPermissionsViewState {
        public static final int $stable = 8;
        private final List<String> missingPermissions;
        private final List<String> requiredPermissions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowRationaleDialog(List<String> requiredPermissions, List<String> missingPermissions) {
            super(null);
            Intrinsics.checkNotNullParameter(requiredPermissions, "requiredPermissions");
            Intrinsics.checkNotNullParameter(missingPermissions, "missingPermissions");
            this.requiredPermissions = requiredPermissions;
            this.missingPermissions = missingPermissions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowRationaleDialog copy$default(ShowRationaleDialog showRationaleDialog, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = showRationaleDialog.requiredPermissions;
            }
            if ((i2 & 2) != 0) {
                list2 = showRationaleDialog.missingPermissions;
            }
            return showRationaleDialog.copy(list, list2);
        }

        public final List<String> component1() {
            return this.requiredPermissions;
        }

        public final List<String> component2() {
            return this.missingPermissions;
        }

        public final ShowRationaleDialog copy(List<String> requiredPermissions, List<String> missingPermissions) {
            Intrinsics.checkNotNullParameter(requiredPermissions, "requiredPermissions");
            Intrinsics.checkNotNullParameter(missingPermissions, "missingPermissions");
            return new ShowRationaleDialog(requiredPermissions, missingPermissions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowRationaleDialog)) {
                return false;
            }
            ShowRationaleDialog showRationaleDialog = (ShowRationaleDialog) other;
            return Intrinsics.areEqual(this.requiredPermissions, showRationaleDialog.requiredPermissions) && Intrinsics.areEqual(this.missingPermissions, showRationaleDialog.missingPermissions);
        }

        public final List<String> getMissingPermissions() {
            return this.missingPermissions;
        }

        public final List<String> getRequiredPermissions() {
            return this.requiredPermissions;
        }

        public int hashCode() {
            return this.missingPermissions.hashCode() + (this.requiredPermissions.hashCode() * 31);
        }

        public String toString() {
            return CascadingMenuPopup$$ExternalSyntheticOutline0.m("ShowRationaleDialog(requiredPermissions=", ", missingPermissions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.requiredPermissions, this.missingPermissions);
        }
    }

    private RequestPermissionsViewState() {
    }

    public /* synthetic */ RequestPermissionsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
