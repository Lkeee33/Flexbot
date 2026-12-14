package org.jetbrains.kotlinx.multik.api;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Engine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lorg/jetbrains/kotlinx/multik/api/Engine;", "", "<init>", "()V", "Companion", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class Engine {
    private static EngineType defaultEngine;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final Map<EngineType, Engine> enginesProvider = EngineKt.enginesProvider();

    /* JADX INFO: compiled from: Engine.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lorg/jetbrains/kotlinx/multik/api/Engine$Companion;", "Lorg/jetbrains/kotlinx/multik/api/Engine;", "<init>", "()V", "", "Lorg/jetbrains/kotlinx/multik/api/EngineType;", "enginesProvider", "Ljava/util/Map;", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion extends Engine {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // org.jetbrains.kotlinx.multik.api.Engine
        public final void getMath() throws EngineMultikException {
            if (Engine.enginesProvider.isEmpty()) {
                Intrinsics.checkNotNullParameter("The map of engines is empty. Can not provide Math implementation.", "message");
                throw new EngineMultikException("The map of engines is empty. Can not provide Math implementation.");
            }
            if (Engine.defaultEngine == null) {
                Map map = Engine.enginesProvider;
                EngineType engineType = DefaultEngineType.INSTANCE;
                if (!map.containsKey(engineType)) {
                    engineType = !Engine.enginesProvider.isEmpty() ? (EngineType) ((Map.Entry) Engine.enginesProvider.entrySet().iterator().next()).getKey() : null;
                }
                Engine.defaultEngine = engineType;
            }
            Engine engine = (Engine) Engine.enginesProvider.get(Engine.defaultEngine);
            if (engine != null) {
                engine.getMath();
                throw null;
            }
            Intrinsics.checkNotNullParameter("The used engine type is not defined.", "message");
            throw new EngineMultikException("The used engine type is not defined.");
        }

        @Override // org.jetbrains.kotlinx.multik.api.Engine
        public final EngineType getType() throws EngineMultikException {
            Intrinsics.checkNotNullParameter("For a companion object, the type is undefined.", "message");
            throw new EngineMultikException("For a companion object, the type is undefined.");
        }
    }

    public abstract void getMath();

    public abstract EngineType getType();
}
