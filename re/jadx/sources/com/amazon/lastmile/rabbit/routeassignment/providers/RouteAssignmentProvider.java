package com.amazon.lastmile.rabbit.routeassignment.providers;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.lastmile.rabbit.routeassignment.models.BaseProviderModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RouteAssignmentProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\u00020\u0003:\u0001\u000fR\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderModel;", "", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider$RefreshFrequency;", "refreshFrequency", "getRefreshFrequency", "()Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider$RefreshFrequency;", "setRefreshFrequency", "(Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider$RefreshFrequency;)V", "RefreshFrequency", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteAssignmentProvider<T extends BaseProviderModel> {

    /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <T extends BaseProviderModel> RefreshFrequency getRefreshFrequency(RouteAssignmentProvider<T> routeAssignmentProvider) {
            return RouteAssignmentProvider.super.getRefreshFrequency();
        }

        @Deprecated
        public static <T extends BaseProviderModel> void setRefreshFrequency(RouteAssignmentProvider<T> routeAssignmentProvider, RefreshFrequency value) {
            Intrinsics.checkNotNullParameter(value, "value");
            RouteAssignmentProvider.super.setRefreshFrequency(value);
        }
    }

    /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider$RefreshFrequency;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD", "ACCELERATED", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RefreshFrequency {
        STANDARD,
        ACCELERATED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RefreshFrequency> getEntries() {
            return $ENTRIES;
        }
    }

    StateFlow<T> getModel();

    default RefreshFrequency getRefreshFrequency() {
        return RefreshFrequency.STANDARD;
    }

    default void setRefreshFrequency(RefreshFrequency value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
