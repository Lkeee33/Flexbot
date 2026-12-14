package com.amazon.lastmile.mobile.services;

import com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceLayerStatus.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus;", "", "<init>", "()V", "NotStarted", "Started", "Stopped", "Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus$NotStarted;", "Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus$Started;", "Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus$Stopped;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ServiceLayerStatus {

    /* JADX INFO: compiled from: ServiceLayerStatus.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus$NotStarted;", "Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotStarted extends ServiceLayerStatus {
        public static final NotStarted INSTANCE = new NotStarted();

        private NotStarted() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotStarted);
        }

        public int hashCode() {
            return -2004902620;
        }

        public String toString() {
            return "NotStarted";
        }
    }

    /* JADX INFO: compiled from: ServiceLayerStatus.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus$Started;", "Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus;", "<init>", "()V", "toString", "", "equals", "", "other", "", "hashCode", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Started extends ServiceLayerStatus {
        public static final Started INSTANCE = new Started();

        private Started() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Started);
        }

        public int hashCode() {
            return 811229515;
        }

        public String toString() {
            return MultiCyclePickupMetricsDelegate.METRICS_DESCRIPTION_TYPE.STARTED;
        }
    }

    /* JADX INFO: compiled from: ServiceLayerStatus.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus$Stopped;", "Lcom/amazon/lastmile/mobile/services/ServiceLayerStatus;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "toString", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Stopped extends ServiceLayerStatus {
        private final Throwable throwable;

        /* JADX WARN: Multi-variable type inference failed */
        public Stopped() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Stopped(Throwable th) {
            super(null);
            this.throwable = th;
        }

        public /* synthetic */ Stopped(Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : th);
        }

        public static /* synthetic */ Stopped copy$default(Stopped stopped, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = stopped.throwable;
            }
            return stopped.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final Stopped copy(Throwable throwable) {
            return new Stopped(throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Stopped) && Intrinsics.areEqual(this.throwable, ((Stopped) other).throwable);
        }

        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            Throwable th = this.throwable;
            if (th == null) {
                return 0;
            }
            return th.hashCode();
        }

        public String toString() {
            return "STOPPED";
        }
    }

    private ServiceLayerStatus() {
    }

    public /* synthetic */ ServiceLayerStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
