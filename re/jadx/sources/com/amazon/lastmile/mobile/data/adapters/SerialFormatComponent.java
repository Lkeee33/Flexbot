package com.amazon.lastmile.mobile.data.adapters;

import aws.smithy.kotlin.runtime.net.url.UserInfo$Companion$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import com.swmansion.rnscreens.bottomsheet.SheetDelegate$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.BinaryFormat;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.protobuf.ProtoBufBuilder;
import kotlinx.serialization.protobuf.ProtoBufKt;

/* JADX INFO: compiled from: SerialFormatComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/data/adapters/SerialFormatComponent;", "", "providesSerialFormat", "Lcom/amazon/lastmile/mobile/data/adapters/SerialFormatProvider;", SandboxScenarioBroadcastReceiver.EXTRA_MODULE, "Lkotlinx/serialization/modules/SerializersModule;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SerialFormatComponent {

    /* JADX INFO: compiled from: SerialFormatComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static SerialFormatProvider providesSerialFormat(SerialFormatComponent serialFormatComponent, SerializersModule module) {
            Intrinsics.checkNotNullParameter(module, "module");
            return SerialFormatComponent.super.providesSerialFormat(module);
        }
    }

    /* JADX INFO: renamed from: com.amazon.lastmile.mobile.data.adapters.SerialFormatComponent$providesSerialFormat$1, reason: invalid class name */
    /* JADX INFO: compiled from: SerialFormatComponent.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/amazon/lastmile/mobile/data/adapters/SerialFormatComponent$providesSerialFormat$1", "Lcom/amazon/lastmile/mobile/data/adapters/SerialFormatProvider;", "stringFormat", "Lkotlinx/serialization/StringFormat;", "getStringFormat", "()Lkotlinx/serialization/StringFormat;", "binaryFormat", "Lkotlinx/serialization/BinaryFormat;", "getBinaryFormat$annotations", "()V", "getBinaryFormat", "()Lkotlinx/serialization/BinaryFormat;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements SerialFormatProvider {
        private final BinaryFormat binaryFormat;
        private final StringFormat stringFormat;

        public AnonymousClass1(SerializersModule serializersModule) {
            this.stringFormat = JsonKt.Json$default(null, new UserInfo$Companion$$ExternalSyntheticLambda0(serializersModule, 1), 1, null);
            this.binaryFormat = ProtoBufKt.ProtoBuf$default(null, new SheetDelegate$$ExternalSyntheticLambda0(serializersModule, 5), 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit binaryFormat$lambda$1(SerializersModule serializersModule, ProtoBufBuilder ProtoBuf) {
            Intrinsics.checkNotNullParameter(ProtoBuf, "$this$ProtoBuf");
            ProtoBuf.getClass();
            Intrinsics.checkNotNullParameter(serializersModule, "<set-?>");
            ProtoBuf.serializersModule = serializersModule;
            return Unit.INSTANCE;
        }

        public static /* synthetic */ void getBinaryFormat$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit stringFormat$lambda$0(SerializersModule serializersModule, JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.getClass();
            Intrinsics.checkNotNullParameter(serializersModule, "<set-?>");
            Json.serializersModule = serializersModule;
            Json.ignoreUnknownKeys = true;
            return Unit.INSTANCE;
        }

        @Override // com.amazon.lastmile.mobile.data.adapters.SerialFormatProvider
        public BinaryFormat getBinaryFormat() {
            return this.binaryFormat;
        }

        @Override // com.amazon.lastmile.mobile.data.adapters.SerialFormatProvider
        public StringFormat getStringFormat() {
            return this.stringFormat;
        }
    }

    default SerialFormatProvider providesSerialFormat(SerializersModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return new AnonymousClass1(module);
    }
}
