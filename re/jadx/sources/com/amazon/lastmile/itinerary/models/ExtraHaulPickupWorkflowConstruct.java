package com.amazon.lastmile.itinerary.models;

import androidx.activity.compose.ReportDrawnKt$$ExternalSyntheticLambda3;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.Interpreter$Companion$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkflowConstructTypeData.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006$"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupWorkflowConstruct;", "Lcom/amazon/lastmile/itinerary/models/WorkflowConstructTypeData;", "extraHaulPickups", "", "Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupResultPackage;", "exceptions", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getExtraHaulPickups", "()Ljava/util/List;", "getExceptions", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$itinerary_models_public_release", "$serializer", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ExtraHaulPickupWorkflowConstruct extends WorkflowConstructTypeData {
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<String> exceptions;
    private final List<ExtraHaulPickupResultPackage> extraHaulPickups;

    /* JADX INFO: compiled from: WorkflowConstructTypeData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupWorkflowConstruct$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupWorkflowConstruct;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ExtraHaulPickupWorkflowConstruct> serializer() {
            return ExtraHaulPickupWorkflowConstruct$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        int i2 = 1;
        $childSerializers = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new ReportDrawnKt$$ExternalSyntheticLambda3(i2)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Interpreter$Companion$$ExternalSyntheticLambda0(i2))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ExtraHaulPickupWorkflowConstruct(int i2, List list, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        super(i2, serializationConstructorMarker);
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, ExtraHaulPickupWorkflowConstruct$$serializer.INSTANCE.getDescriptor());
        }
        this.extraHaulPickups = list;
        if ((i2 & 2) == 0) {
            this.exceptions = null;
        } else {
            this.exceptions = list2;
        }
    }

    public ExtraHaulPickupWorkflowConstruct(List<ExtraHaulPickupResultPackage> list, List<String> list2) {
        super(null);
        this.extraHaulPickups = list;
        this.exceptions = list2;
    }

    public /* synthetic */ ExtraHaulPickupWorkflowConstruct(List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ExtraHaulPickupResultPackage$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtraHaulPickupWorkflowConstruct copy$default(ExtraHaulPickupWorkflowConstruct extraHaulPickupWorkflowConstruct, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = extraHaulPickupWorkflowConstruct.extraHaulPickups;
        }
        if ((i2 & 2) != 0) {
            list2 = extraHaulPickupWorkflowConstruct.exceptions;
        }
        return extraHaulPickupWorkflowConstruct.copy(list, list2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$itinerary_models_public_release(ExtraHaulPickupWorkflowConstruct self, CompositeEncoder output, SerialDescriptor serialDesc) {
        WorkflowConstructTypeData.write$Self(self, output, serialDesc);
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.extraHaulPickups);
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.exceptions == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.exceptions);
    }

    public final List<ExtraHaulPickupResultPackage> component1() {
        return this.extraHaulPickups;
    }

    public final List<String> component2() {
        return this.exceptions;
    }

    public final ExtraHaulPickupWorkflowConstruct copy(List<ExtraHaulPickupResultPackage> extraHaulPickups, List<String> exceptions) {
        return new ExtraHaulPickupWorkflowConstruct(extraHaulPickups, exceptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraHaulPickupWorkflowConstruct)) {
            return false;
        }
        ExtraHaulPickupWorkflowConstruct extraHaulPickupWorkflowConstruct = (ExtraHaulPickupWorkflowConstruct) other;
        return Intrinsics.areEqual(this.extraHaulPickups, extraHaulPickupWorkflowConstruct.extraHaulPickups) && Intrinsics.areEqual(this.exceptions, extraHaulPickupWorkflowConstruct.exceptions);
    }

    public final List<String> getExceptions() {
        return this.exceptions;
    }

    public final List<ExtraHaulPickupResultPackage> getExtraHaulPickups() {
        return this.extraHaulPickups;
    }

    public int hashCode() {
        List<ExtraHaulPickupResultPackage> list = this.extraHaulPickups;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.exceptions;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("ExtraHaulPickupWorkflowConstruct(extraHaulPickups=", ", exceptions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.extraHaulPickups, this.exceptions);
    }
}
