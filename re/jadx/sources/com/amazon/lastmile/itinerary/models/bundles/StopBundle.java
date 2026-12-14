package com.amazon.lastmile.itinerary.models.bundles;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.Stop;
import com.amazon.lastmile.itinerary.models.Stop$$serializer;
import com.amazon.lastmile.itinerary.models.WorkflowConstruct;
import com.amazon.lastmile.itinerary.models.WorkflowConstruct$$serializer;
import com.amazon.majixplatform.external.MajixPlatformSDK$$ExternalSyntheticLambda0;
import com.amazon.meridian.compose.button.PreviewsKt$$ExternalSyntheticLambda10;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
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

/* JADX INFO: compiled from: ModelBundles.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J=\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006."}, d2 = {"Lcom/amazon/lastmile/itinerary/models/bundles/StopBundle;", "", "stop", "Lcom/amazon/lastmile/itinerary/models/Stop;", "addressBundle", "Lcom/amazon/lastmile/itinerary/models/bundles/AddressBundle;", "workflowConstructs", "", "Lcom/amazon/lastmile/itinerary/models/WorkflowConstruct;", "substopBundles", "Lcom/amazon/lastmile/itinerary/models/bundles/SubstopBundle;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/Stop;Lcom/amazon/lastmile/itinerary/models/bundles/AddressBundle;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/amazon/lastmile/itinerary/models/Stop;Lcom/amazon/lastmile/itinerary/models/bundles/AddressBundle;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStop", "()Lcom/amazon/lastmile/itinerary/models/Stop;", "getAddressBundle", "()Lcom/amazon/lastmile/itinerary/models/bundles/AddressBundle;", "getWorkflowConstructs", "()Ljava/util/List;", "getSubstopBundles", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$itinerary_models_public_release", "$serializer", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class StopBundle {
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AddressBundle addressBundle;
    private final Stop stop;
    private final List<SubstopBundle> substopBundles;
    private final List<WorkflowConstruct> workflowConstructs;

    /* JADX INFO: compiled from: ModelBundles.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/bundles/StopBundle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/models/bundles/StopBundle;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<StopBundle> serializer() {
            return StopBundle$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new PreviewsKt$$ExternalSyntheticLambda10(3)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new MajixPlatformSDK$$ExternalSyntheticLambda0(4))};
    }

    public /* synthetic */ StopBundle(int i2, Stop stop, AddressBundle addressBundle, List list, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        if (11 != (i2 & 11)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 11, StopBundle$$serializer.INSTANCE.getDescriptor());
        }
        this.stop = stop;
        this.addressBundle = addressBundle;
        if ((i2 & 4) == 0) {
            this.workflowConstructs = CollectionsKt__CollectionsKt.emptyList();
        } else {
            this.workflowConstructs = list;
        }
        this.substopBundles = list2;
    }

    public StopBundle(Stop stop, AddressBundle addressBundle, List<WorkflowConstruct> workflowConstructs, List<SubstopBundle> substopBundles) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(addressBundle, "addressBundle");
        Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
        Intrinsics.checkNotNullParameter(substopBundles, "substopBundles");
        this.stop = stop;
        this.addressBundle = addressBundle;
        this.workflowConstructs = workflowConstructs;
        this.substopBundles = substopBundles;
    }

    public /* synthetic */ StopBundle(Stop stop, AddressBundle addressBundle, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(stop, addressBundle, (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(WorkflowConstruct$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(SubstopBundle$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StopBundle copy$default(StopBundle stopBundle, Stop stop, AddressBundle addressBundle, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stop = stopBundle.stop;
        }
        if ((i2 & 2) != 0) {
            addressBundle = stopBundle.addressBundle;
        }
        if ((i2 & 4) != 0) {
            list = stopBundle.workflowConstructs;
        }
        if ((i2 & 8) != 0) {
            list2 = stopBundle.substopBundles;
        }
        return stopBundle.copy(stop, addressBundle, list, list2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$itinerary_models_public_release(StopBundle self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, Stop$$serializer.INSTANCE, self.stop);
        output.encodeSerializableElement(serialDesc, 1, AddressBundle$$serializer.INSTANCE, self.addressBundle);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.workflowConstructs, CollectionsKt__CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.workflowConstructs);
        }
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.substopBundles);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Stop getStop() {
        return this.stop;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AddressBundle getAddressBundle() {
        return this.addressBundle;
    }

    public final List<WorkflowConstruct> component3() {
        return this.workflowConstructs;
    }

    public final List<SubstopBundle> component4() {
        return this.substopBundles;
    }

    public final StopBundle copy(Stop stop, AddressBundle addressBundle, List<WorkflowConstruct> workflowConstructs, List<SubstopBundle> substopBundles) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(addressBundle, "addressBundle");
        Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
        Intrinsics.checkNotNullParameter(substopBundles, "substopBundles");
        return new StopBundle(stop, addressBundle, workflowConstructs, substopBundles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopBundle)) {
            return false;
        }
        StopBundle stopBundle = (StopBundle) other;
        return Intrinsics.areEqual(this.stop, stopBundle.stop) && Intrinsics.areEqual(this.addressBundle, stopBundle.addressBundle) && Intrinsics.areEqual(this.workflowConstructs, stopBundle.workflowConstructs) && Intrinsics.areEqual(this.substopBundles, stopBundle.substopBundles);
    }

    public final AddressBundle getAddressBundle() {
        return this.addressBundle;
    }

    public final Stop getStop() {
        return this.stop;
    }

    public final List<SubstopBundle> getSubstopBundles() {
        return this.substopBundles;
    }

    public final List<WorkflowConstruct> getWorkflowConstructs() {
        return this.workflowConstructs;
    }

    public int hashCode() {
        return this.substopBundles.hashCode() + B$$ExternalSyntheticOutline0.m((this.addressBundle.hashCode() + (this.stop.hashCode() * 31)) * 31, 31, this.workflowConstructs);
    }

    public String toString() {
        Stop stop = this.stop;
        AddressBundle addressBundle = this.addressBundle;
        List<WorkflowConstruct> list = this.workflowConstructs;
        List<SubstopBundle> list2 = this.substopBundles;
        StringBuilder sb = new StringBuilder("StopBundle(stop=");
        sb.append(stop);
        sb.append(", addressBundle=");
        sb.append(addressBundle);
        sb.append(", workflowConstructs=");
        return ArraySet$$ExternalSyntheticOutline0.m(sb, list, ", substopBundles=", list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
