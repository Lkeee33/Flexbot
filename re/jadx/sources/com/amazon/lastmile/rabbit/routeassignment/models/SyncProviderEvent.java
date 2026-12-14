package com.amazon.lastmile.rabbit.routeassignment.models;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseProviderModel.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/SyncProviderEvent;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderEvent;", "ForceSync", "Lcom/amazon/lastmile/rabbit/routeassignment/models/SyncProviderEvent$ForceSync;", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SyncProviderEvent extends BaseProviderEvent {

    /* JADX INFO: compiled from: BaseProviderModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/SyncProviderEvent$ForceSync;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/SyncProviderEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ForceSync implements SyncProviderEvent {
        public static final int $stable = 0;
        public static final ForceSync INSTANCE = new ForceSync();

        private ForceSync() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ForceSync);
        }

        public int hashCode() {
            return -244953688;
        }

        public String toString() {
            return "ForceSync";
        }
    }
}
