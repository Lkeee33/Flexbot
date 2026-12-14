package androidx.constraintlayout.compose;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MotionLayout.kt */
/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B;\u0012\"\b\u0002\u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR1\u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/InvalidationStrategy;", "", "Lkotlin/Function3;", "Landroidx/constraintlayout/compose/InvalidationStrategySpecification;", "Landroidx/compose/ui/unit/Constraints;", "", "onIncomingConstraints", "Lkotlin/Function0;", "", "onObservedStateChange", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function3;", "getOnIncomingConstraints", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function0;", "getOnObservedStateChange", "()Lkotlin/jvm/functions/Function0;", "scope", "Landroidx/constraintlayout/compose/InvalidationStrategySpecification;", "Landroidx/constraintlayout/compose/ShouldInvalidateCallback;", "shouldInvalidate", "Landroidx/constraintlayout/compose/ShouldInvalidateCallback;", "getShouldInvalidate$constraintlayout_compose_release", "()Landroidx/constraintlayout/compose/ShouldInvalidateCallback;", "Companion", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InvalidationStrategy {
    private final Function3<InvalidationStrategySpecification, Constraints, Constraints, Boolean> onIncomingConstraints;
    private final Function0<Unit> onObservedStateChange;
    private final InvalidationStrategySpecification scope;
    private final ShouldInvalidateCallback shouldInvalidate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final InvalidationStrategy DefaultInvalidationStrategy = new InvalidationStrategy(null, null);

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/constraintlayout/compose/InvalidationStrategy$Companion;", "", "()V", "DefaultInvalidationStrategy", "Landroidx/constraintlayout/compose/InvalidationStrategy;", "getDefaultInvalidationStrategy", "()Landroidx/constraintlayout/compose/InvalidationStrategy;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InvalidationStrategy getDefaultInvalidationStrategy() {
            return InvalidationStrategy.DefaultInvalidationStrategy;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InvalidationStrategy(Function3<? super InvalidationStrategySpecification, ? super Constraints, ? super Constraints, Boolean> function3, Function0<Unit> function0) {
        this.onIncomingConstraints = function3;
        this.onObservedStateChange = function0;
        this.scope = new InvalidationStrategySpecification();
        this.shouldInvalidate = function3 == 0 ? null : new ShouldInvalidateCallback() { // from class: androidx.constraintlayout.compose.InvalidationStrategy$shouldInvalidate$1$1
            @Override // androidx.constraintlayout.compose.ShouldInvalidateCallback
            /* JADX INFO: renamed from: invoke-N9IONVI, reason: not valid java name */
            public final boolean mo9883invokeN9IONVI(long j2, long j3) {
                return this.this$0.getOnIncomingConstraints().invoke(this.this$0.scope, Constraints.m9445boximpl(j2), Constraints.m9445boximpl(j3)).booleanValue();
            }
        };
    }

    public /* synthetic */ InvalidationStrategy(Function3 function3, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : function3, function0);
    }

    public final Function3<InvalidationStrategySpecification, Constraints, Constraints, Boolean> getOnIncomingConstraints() {
        return this.onIncomingConstraints;
    }

    public final Function0<Unit> getOnObservedStateChange() {
        return this.onObservedStateChange;
    }

    /* JADX INFO: renamed from: getShouldInvalidate$constraintlayout_compose_release, reason: from getter */
    public final ShouldInvalidateCallback getShouldInvalidate() {
        return this.shouldInvalidate;
    }
}
