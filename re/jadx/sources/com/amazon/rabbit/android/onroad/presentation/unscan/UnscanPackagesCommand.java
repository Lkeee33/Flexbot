package com.amazon.rabbit.android.onroad.presentation.unscan;

import a.L$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnscanPackagesInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand;", "", "<init>", "()V", "LoadData", "Dismiss", PickupPreReqMetricsDelegateImpl.FINISH, "Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand$Dismiss;", "Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand$Finish;", "Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand$LoadData;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UnscanPackagesCommand {

    /* JADX INFO: compiled from: UnscanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand$Dismiss;", "Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Dismiss extends UnscanPackagesCommand {
        public static final Dismiss INSTANCE = new Dismiss();

        private Dismiss() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UnscanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand$Finish;", "Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand;", "unscannedParcelIds", "", "", "<init>", "(Ljava/util/Set;)V", "getUnscannedParcelIds", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Finish extends UnscanPackagesCommand {
        private final Set<String> unscannedParcelIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Finish(Set<String> unscannedParcelIds) {
            super(null);
            Intrinsics.checkNotNullParameter(unscannedParcelIds, "unscannedParcelIds");
            this.unscannedParcelIds = unscannedParcelIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Finish copy$default(Finish finish, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                set = finish.unscannedParcelIds;
            }
            return finish.copy(set);
        }

        public final Set<String> component1() {
            return this.unscannedParcelIds;
        }

        public final Finish copy(Set<String> unscannedParcelIds) {
            Intrinsics.checkNotNullParameter(unscannedParcelIds, "unscannedParcelIds");
            return new Finish(unscannedParcelIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Finish) && Intrinsics.areEqual(this.unscannedParcelIds, ((Finish) other).unscannedParcelIds);
        }

        public final Set<String> getUnscannedParcelIds() {
            return this.unscannedParcelIds;
        }

        public int hashCode() {
            return this.unscannedParcelIds.hashCode();
        }

        public String toString() {
            return L$$ExternalSyntheticOutline0.m("Finish(unscannedParcelIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.unscannedParcelIds);
        }
    }

    /* JADX INFO: compiled from: UnscanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand$LoadData;", "Lcom/amazon/rabbit/android/onroad/presentation/unscan/UnscanPackagesCommand;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "<init>", "(Ljava/util/List;)V", "getSubstops", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadData extends UnscanPackagesCommand {
        private final List<Substop> substops;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LoadData(List<? extends Substop> substops) {
            super(null);
            Intrinsics.checkNotNullParameter(substops, "substops");
            this.substops = substops;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LoadData copy$default(LoadData loadData, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = loadData.substops;
            }
            return loadData.copy(list);
        }

        public final List<Substop> component1() {
            return this.substops;
        }

        public final LoadData copy(List<? extends Substop> substops) {
            Intrinsics.checkNotNullParameter(substops, "substops");
            return new LoadData(substops);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadData) && Intrinsics.areEqual(this.substops, ((LoadData) other).substops);
        }

        public final List<Substop> getSubstops() {
            return this.substops;
        }

        public int hashCode() {
            return this.substops.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("LoadData(substops=", CrashDetailKeys.CLOSED_PARENTHESIS, this.substops);
        }
    }

    private UnscanPackagesCommand() {
    }

    public /* synthetic */ UnscanPackagesCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
