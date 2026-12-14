package com.amazon.rabbit.android.presentation.autoassign.grocery;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignRouteReadyStage.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH'R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage;", "", "<init>", "()V", "completionState", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$CompletionState;", "getCompletionState", "()Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$CompletionState;", "setCompletionState", "(Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$CompletionState;)V", "getTitle", "", "CompletionState", "WaitingForRoute", "PrepareRoute", "ReadyForPickup", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$PrepareRoute;", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$ReadyForPickup;", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$WaitingForRoute;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoAssignRouteReadyStage {
    public static final int $stable = 8;
    private CompletionState completionState;

    /* JADX INFO: compiled from: AutoAssignRouteReadyStage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$CompletionState;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "PENDING", "COMPLETED", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CompletionState {
        PENDING("PENDING"),
        COMPLETED("COMPLETED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        CompletionState(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<CompletionState> getEntries() {
            return $ENTRIES;
        }

        public final String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyStage.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$PrepareRoute;", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage;", "<init>", "()V", "getTitle", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrepareRoute extends AutoAssignRouteReadyStage {
        public static final PrepareRoute INSTANCE = new PrepareRoute();
        public static final int $stable = 8;

        private PrepareRoute() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignRouteReadyStage
        public int getTitle() {
            return R.string.gsf_aa_wait_screen_progress_prepare_route;
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyStage.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$ReadyForPickup;", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage;", "<init>", "()V", "getTitle", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReadyForPickup extends AutoAssignRouteReadyStage {
        public static final ReadyForPickup INSTANCE = new ReadyForPickup();
        public static final int $stable = 8;

        private ReadyForPickup() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignRouteReadyStage
        public int getTitle() {
            return R.string.gsf_aa_wait_screen_progress_ready_pickup;
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyStage.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage$WaitingForRoute;", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/AutoAssignRouteReadyStage;", "<init>", "()V", "getTitle", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WaitingForRoute extends AutoAssignRouteReadyStage {
        public static final WaitingForRoute INSTANCE = new WaitingForRoute();
        public static final int $stable = 8;

        private WaitingForRoute() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignRouteReadyStage
        public int getTitle() {
            return R.string.gsf_aa_wait_screen_progress_find_route;
        }
    }

    private AutoAssignRouteReadyStage() {
        this.completionState = CompletionState.PENDING;
    }

    public /* synthetic */ AutoAssignRouteReadyStage(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final CompletionState getCompletionState() {
        return this.completionState;
    }

    @StringRes
    public abstract int getTitle();

    public final void setCompletionState(CompletionState completionState) {
        Intrinsics.checkNotNullParameter(completionState, "<set-?>");
        this.completionState = completionState;
    }
}
