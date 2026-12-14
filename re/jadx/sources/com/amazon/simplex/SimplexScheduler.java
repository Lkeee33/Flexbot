package com.amazon.simplex;

import androidx.compose.foundation.IndicationKt$$ExternalSyntheticLambda0;
import androidx.compose.material.DrawerKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.AlertDialogKt$$ExternalSyntheticLambda5;
import coil3.network.okhttp.OkHttpNetworkFetcher$$ExternalSyntheticLambda2;
import com.amazon.maps.visualnav.poi.PoiManagerImpl$$ExternalSyntheticLambda0;
import com.amazon.weblab.metrics.MetricConstants;
import io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimplexSchedulers.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X \u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/simplex/SimplexScheduler;", "", "<init>", "()V", "scheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "getScheduler$Simplex_release", "()Lio/reactivex/rxjava3/core/Scheduler;", "ImmediateScheduler", "IoScheduler", "ComputationScheduler", "MainScheduler", "ExecutorScheduler", MetricConstants.Domain.TEST, "Lcom/amazon/simplex/SimplexScheduler$ComputationScheduler;", "Lcom/amazon/simplex/SimplexScheduler$ExecutorScheduler;", "Lcom/amazon/simplex/SimplexScheduler$ImmediateScheduler;", "Lcom/amazon/simplex/SimplexScheduler$IoScheduler;", "Lcom/amazon/simplex/SimplexScheduler$MainScheduler;", "Lcom/amazon/simplex/SimplexScheduler$Test;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SimplexScheduler {

    /* JADX INFO: compiled from: SimplexSchedulers.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058PX\u0090\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/simplex/SimplexScheduler$ComputationScheduler;", "Lcom/amazon/simplex/SimplexScheduler;", "<init>", "()V", "scheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "getScheduler$Simplex_release", "()Lio/reactivex/rxjava3/core/Scheduler;", "scheduler$delegate", "Lkotlin/Lazy;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ComputationScheduler extends SimplexScheduler {

        /* JADX INFO: renamed from: scheduler$delegate, reason: from kotlin metadata */
        private final Lazy scheduler;

        public ComputationScheduler() {
            super(null);
            this.scheduler = LazyKt.lazy(new OkHttpNetworkFetcher$$ExternalSyntheticLambda2(12));
        }

        @Override // com.amazon.simplex.SimplexScheduler
        /* JADX INFO: renamed from: getScheduler$Simplex_release */
        public Scheduler getScheduler() {
            Object value = this.scheduler.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Scheduler) value;
        }
    }

    /* JADX INFO: compiled from: SimplexSchedulers.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00078PX\u0090\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/simplex/SimplexScheduler$ExecutorScheduler;", "Lcom/amazon/simplex/SimplexScheduler;", "executor", "Ljava/util/concurrent/Executor;", "<init>", "(Ljava/util/concurrent/Executor;)V", "scheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "getScheduler$Simplex_release", "()Lio/reactivex/rxjava3/core/Scheduler;", "scheduler$delegate", "Lkotlin/Lazy;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExecutorScheduler extends SimplexScheduler {

        /* JADX INFO: renamed from: scheduler$delegate, reason: from kotlin metadata */
        private final Lazy scheduler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExecutorScheduler(Executor executor) {
            super(null);
            Intrinsics.checkNotNullParameter(executor, "executor");
            this.scheduler = LazyKt.lazy(new DrawerKt$$ExternalSyntheticLambda0(executor, 6));
        }

        @Override // com.amazon.simplex.SimplexScheduler
        /* JADX INFO: renamed from: getScheduler$Simplex_release */
        public Scheduler getScheduler() {
            Object value = this.scheduler.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Scheduler) value;
        }
    }

    /* JADX INFO: compiled from: SimplexSchedulers.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058PX\u0090\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/simplex/SimplexScheduler$ImmediateScheduler;", "Lcom/amazon/simplex/SimplexScheduler;", "<init>", "()V", "scheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "getScheduler$Simplex_release", "()Lio/reactivex/rxjava3/core/Scheduler;", "scheduler$delegate", "Lkotlin/Lazy;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ImmediateScheduler extends SimplexScheduler {

        /* JADX INFO: renamed from: scheduler$delegate, reason: from kotlin metadata */
        private final Lazy scheduler;

        public ImmediateScheduler() {
            super(null);
            this.scheduler = LazyKt.lazy(new AlertDialogKt$$ExternalSyntheticLambda5(9));
        }

        @Override // com.amazon.simplex.SimplexScheduler
        /* JADX INFO: renamed from: getScheduler$Simplex_release */
        public Scheduler getScheduler() {
            Object value = this.scheduler.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Scheduler) value;
        }
    }

    /* JADX INFO: compiled from: SimplexSchedulers.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058PX\u0090\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/simplex/SimplexScheduler$IoScheduler;", "Lcom/amazon/simplex/SimplexScheduler;", "<init>", "()V", "scheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "getScheduler$Simplex_release", "()Lio/reactivex/rxjava3/core/Scheduler;", "scheduler$delegate", "Lkotlin/Lazy;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class IoScheduler extends SimplexScheduler {

        /* JADX INFO: renamed from: scheduler$delegate, reason: from kotlin metadata */
        private final Lazy scheduler;

        public IoScheduler() {
            super(null);
            this.scheduler = LazyKt.lazy(new PoiManagerImpl$$ExternalSyntheticLambda0(13));
        }

        @Override // com.amazon.simplex.SimplexScheduler
        /* JADX INFO: renamed from: getScheduler$Simplex_release */
        public Scheduler getScheduler() {
            Object value = this.scheduler.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Scheduler) value;
        }
    }

    /* JADX INFO: compiled from: SimplexSchedulers.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058PX\u0090\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/simplex/SimplexScheduler$MainScheduler;", "Lcom/amazon/simplex/SimplexScheduler;", "<init>", "()V", "scheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "getScheduler$Simplex_release", "()Lio/reactivex/rxjava3/core/Scheduler;", "scheduler$delegate", "Lkotlin/Lazy;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MainScheduler extends SimplexScheduler {

        /* JADX INFO: renamed from: scheduler$delegate, reason: from kotlin metadata */
        private final Lazy scheduler;

        public MainScheduler() {
            super(null);
            this.scheduler = LazyKt.lazy(new IndicationKt$$ExternalSyntheticLambda0(11));
        }

        @Override // com.amazon.simplex.SimplexScheduler
        /* JADX INFO: renamed from: getScheduler$Simplex_release */
        public Scheduler getScheduler() {
            Object value = this.scheduler.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Scheduler) value;
        }
    }

    /* JADX INFO: compiled from: SimplexSchedulers.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/simplex/SimplexScheduler$Test;", "Lcom/amazon/simplex/SimplexScheduler;", "scheduler", "Lio/reactivex/rxjava3/core/Scheduler;", "<init>", "(Lio/reactivex/rxjava3/core/Scheduler;)V", "getScheduler$Simplex_release", "()Lio/reactivex/rxjava3/core/Scheduler;", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Test extends SimplexScheduler {
        private final Scheduler scheduler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Test(Scheduler scheduler) {
            super(null);
            Intrinsics.checkNotNullParameter(scheduler, "scheduler");
            this.scheduler = scheduler;
        }

        @Override // com.amazon.simplex.SimplexScheduler
        /* JADX INFO: renamed from: getScheduler$Simplex_release, reason: from getter */
        public Scheduler getScheduler() {
            return this.scheduler;
        }
    }

    private SimplexScheduler() {
    }

    public /* synthetic */ SimplexScheduler(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: getScheduler$Simplex_release */
    public abstract Scheduler getScheduler();
}
