package com.amazon.rabbit.remoteconfig.evaluator;

import com.amazon.lastmile.itinerary.models.Address$$ExternalSyntheticLambda0;
import e.X0$$ExternalSyntheticLambda3;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaluatorRegistry.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0006R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/EvaluatorRegistry;", "", "<init>", "()V", "factories", "", "", "Lkotlin/Function0;", "Lcom/amazon/rabbit/remoteconfig/evaluator/ConfigEvaluator;", "register", "", "evaluatorId", "factory", "getEvaluator", "hasEvaluator", "", "Companion", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EvaluatorRegistry {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, Function0<ConfigEvaluator>> factories = new LinkedHashMap();

    /* JADX INFO: compiled from: EvaluatorRegistry.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/EvaluatorRegistry$Companion;", "", "<init>", "()V", "withDefaults", "Lcom/amazon/rabbit/remoteconfig/evaluator/EvaluatorRegistry;", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EvaluatorRegistry withDefaults() {
            return new EvaluatorRegistry();
        }
    }

    public EvaluatorRegistry() {
        register(EvaluatorIds.RULE_BASED, new X0$$ExternalSyntheticLambda3(6));
        register(EvaluatorIds.SIMPLE_BOOLEAN, new Address$$ExternalSyntheticLambda0(7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigEvaluator _init_$lambda$0() {
        return new RuleBasedEvaluator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigEvaluator _init_$lambda$1() {
        return new SimpleBooleanEvaluator();
    }

    public final ConfigEvaluator getEvaluator(String evaluatorId) {
        Intrinsics.checkNotNullParameter(evaluatorId, "evaluatorId");
        Function0<ConfigEvaluator> function0 = this.factories.get(evaluatorId);
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public final boolean hasEvaluator(String evaluatorId) {
        Intrinsics.checkNotNullParameter(evaluatorId, "evaluatorId");
        return this.factories.containsKey(evaluatorId);
    }

    public final void register(String evaluatorId, Function0<? extends ConfigEvaluator> factory) {
        Intrinsics.checkNotNullParameter(evaluatorId, "evaluatorId");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.factories.put(evaluatorId, factory);
    }
}
