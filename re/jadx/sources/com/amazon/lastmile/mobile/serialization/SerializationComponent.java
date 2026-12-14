package com.amazon.lastmile.mobile.serialization;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuilder;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: compiled from: SerializationComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\u0004H\u0017J\b\u0010\b\u001a\u00020\u0004H\u0017R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/serialization/SerializationComponent;", "", "serializersModules", "", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModules", "()Ljava/util/Set;", "provideEmptySerializersModule", "provideSerializersModule", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SerializationComponent {

    /* JADX INFO: compiled from: SerializationComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static SerializersModule provideEmptySerializersModule(SerializationComponent serializationComponent) {
            return SerializationComponent.super.provideEmptySerializersModule();
        }

        @Deprecated
        public static SerializersModule provideSerializersModule(SerializationComponent serializationComponent) {
            return SerializationComponent.super.provideSerializersModule();
        }
    }

    Set<SerializersModule> getSerializersModules();

    default SerializersModule provideEmptySerializersModule() {
        return SerializersModuleBuildersKt.EmptySerializersModule();
    }

    default SerializersModule provideSerializersModule() {
        SerializersModuleBuilder serializersModuleBuilder = new SerializersModuleBuilder();
        for (SerializersModule module : getSerializersModules()) {
            Intrinsics.checkNotNullParameter(module, "module");
            module.dumpTo(serializersModuleBuilder);
        }
        return serializersModuleBuilder.build();
    }
}
