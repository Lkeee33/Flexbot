package com.amazon.rabbit.android.presentation.multiturn.waiting;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand;", "", "<init>", "()V", "UpdateToolbarTitle", "OnCheckOut", "OnFailure", "OnNoRouteAfterRetries", "OnRouteAssigned", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$OnCheckOut;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$OnFailure;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$OnNoRouteAfterRetries;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$OnRouteAssigned;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$UpdateToolbarTitle;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MultiTurnWaitingCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$OnCheckOut;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnCheckOut extends MultiTurnWaitingCommand {
        public static final int $stable = 0;
        public static final OnCheckOut INSTANCE = new OnCheckOut();

        private OnCheckOut() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$OnFailure;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnFailure extends MultiTurnWaitingCommand {
        public static final int $stable = 0;
        public static final OnFailure INSTANCE = new OnFailure();

        private OnFailure() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$OnNoRouteAfterRetries;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnNoRouteAfterRetries extends MultiTurnWaitingCommand {
        public static final int $stable = 0;
        public static final OnNoRouteAfterRetries INSTANCE = new OnNoRouteAfterRetries();

        private OnNoRouteAfterRetries() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$OnRouteAssigned;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnRouteAssigned extends MultiTurnWaitingCommand {
        public static final int $stable = 0;
        public static final OnRouteAssigned INSTANCE = new OnRouteAssigned();

        private OnRouteAssigned() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand$UpdateToolbarTitle;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingCommand;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateToolbarTitle extends MultiTurnWaitingCommand {
        public static final int $stable = 0;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateToolbarTitle(String title) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        public static /* synthetic */ UpdateToolbarTitle copy$default(UpdateToolbarTitle updateToolbarTitle, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = updateToolbarTitle.title;
            }
            return updateToolbarTitle.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final UpdateToolbarTitle copy(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new UpdateToolbarTitle(title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateToolbarTitle) && Intrinsics.areEqual(this.title, ((UpdateToolbarTitle) other).title);
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UpdateToolbarTitle(title=", this.title, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private MultiTurnWaitingCommand() {
    }

    public /* synthetic */ MultiTurnWaitingCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
