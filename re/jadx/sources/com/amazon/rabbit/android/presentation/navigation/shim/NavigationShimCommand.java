package com.amazon.rabbit.android.presentation.navigation.shim;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.now.NavigationContract;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationShimInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/navigation/shim/NavigationShimCommand;", "", "<init>", "()V", "LoadData", "AttachGoToLocationBric", "Lcom/amazon/rabbit/android/presentation/navigation/shim/NavigationShimCommand$AttachGoToLocationBric;", "Lcom/amazon/rabbit/android/presentation/navigation/shim/NavigationShimCommand$LoadData;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NavigationShimCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: NavigationShimInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/navigation/shim/NavigationShimCommand$AttachGoToLocationBric;", "Lcom/amazon/rabbit/android/presentation/navigation/shim/NavigationShimCommand;", "navigationContract", "Lcom/amazon/rabbit/returns/business/now/NavigationContract;", "<init>", "(Lcom/amazon/rabbit/returns/business/now/NavigationContract;)V", "getNavigationContract", "()Lcom/amazon/rabbit/returns/business/now/NavigationContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachGoToLocationBric extends NavigationShimCommand {
        public static final int $stable = 8;
        private final NavigationContract navigationContract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachGoToLocationBric(NavigationContract navigationContract) {
            super(null);
            Intrinsics.checkNotNullParameter(navigationContract, "navigationContract");
            this.navigationContract = navigationContract;
        }

        public static /* synthetic */ AttachGoToLocationBric copy$default(AttachGoToLocationBric attachGoToLocationBric, NavigationContract navigationContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                navigationContract = attachGoToLocationBric.navigationContract;
            }
            return attachGoToLocationBric.copy(navigationContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigationContract getNavigationContract() {
            return this.navigationContract;
        }

        public final AttachGoToLocationBric copy(NavigationContract navigationContract) {
            Intrinsics.checkNotNullParameter(navigationContract, "navigationContract");
            return new AttachGoToLocationBric(navigationContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachGoToLocationBric) && Intrinsics.areEqual(this.navigationContract, ((AttachGoToLocationBric) other).navigationContract);
        }

        public final NavigationContract getNavigationContract() {
            return this.navigationContract;
        }

        public int hashCode() {
            return this.navigationContract.hashCode();
        }

        public String toString() {
            return "AttachGoToLocationBric(navigationContract=" + this.navigationContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NavigationShimInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/navigation/shim/NavigationShimCommand$LoadData;", "Lcom/amazon/rabbit/android/presentation/navigation/shim/NavigationShimCommand;", Workflow.CURRENT_STOP, "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "contextRef", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "<init>", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;Ljava/lang/ref/WeakReference;)V", "getCurrentStop", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getContextRef", "()Ljava/lang/ref/WeakReference;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadData extends NavigationShimCommand {
        public static final int $stable = 8;
        private final WeakReference<Context> contextRef;
        private final Stop currentStop;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadData(Stop currentStop, WeakReference<Context> weakReference) {
            super(null);
            Intrinsics.checkNotNullParameter(currentStop, "currentStop");
            this.currentStop = currentStop;
            this.contextRef = weakReference;
        }

        public /* synthetic */ LoadData(Stop stop, WeakReference weakReference, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(stop, (i2 & 2) != 0 ? null : weakReference);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LoadData copy$default(LoadData loadData, Stop stop, WeakReference weakReference, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stop = loadData.currentStop;
            }
            if ((i2 & 2) != 0) {
                weakReference = loadData.contextRef;
            }
            return loadData.copy(stop, weakReference);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Stop getCurrentStop() {
            return this.currentStop;
        }

        public final WeakReference<Context> component2() {
            return this.contextRef;
        }

        public final LoadData copy(Stop currentStop, WeakReference<Context> contextRef) {
            Intrinsics.checkNotNullParameter(currentStop, "currentStop");
            return new LoadData(currentStop, contextRef);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadData)) {
                return false;
            }
            LoadData loadData = (LoadData) other;
            return Intrinsics.areEqual(this.currentStop, loadData.currentStop) && Intrinsics.areEqual(this.contextRef, loadData.contextRef);
        }

        public final WeakReference<Context> getContextRef() {
            return this.contextRef;
        }

        public final Stop getCurrentStop() {
            return this.currentStop;
        }

        public int hashCode() {
            int iHashCode = this.currentStop.hashCode() * 31;
            WeakReference<Context> weakReference = this.contextRef;
            return iHashCode + (weakReference == null ? 0 : weakReference.hashCode());
        }

        public String toString() {
            return "LoadData(currentStop=" + this.currentStop + ", contextRef=" + this.contextRef + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private NavigationShimCommand() {
    }

    public /* synthetic */ NavigationShimCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
