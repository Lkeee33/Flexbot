package com.amazon.eva.core.interfaces;

import a.F$$ExternalSyntheticOutline1;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: EVAEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 0*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002/0B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0012J\r\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003JB\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\f\b\u0002\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\rHÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004JE\u0010%\u001a\u00020&\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u0002H\u00010-H\u0001¢\u0006\u0002\b.R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u00061"}, d2 = {"Lcom/amazon/eva/core/interfaces/EVAEvent;", ExifInterface.GPS_DIRECTION_TRUE, "", "value", "eventValueClass", "Lkotlin/reflect/KClass;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "filterDuplicateEvents", "", "<init>", "(Ljava/lang/Object;Lkotlin/reflect/KClass;JZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Object;Lkotlin/reflect/KClass;JZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getEventValueClass", "()Lkotlin/reflect/KClass;", "getTimestamp", "()J", "getFilterDuplicateEvents", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Object;Lkotlin/reflect/KClass;JZ)Lcom/amazon/eva/core/interfaces/EVAEvent;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "write$Self$eva_core_interfaces_public_release", "$serializer", "Companion", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class EVAEvent<T> {
    private static final SerialDescriptor $cachedDescriptor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final KClass<?> eventValueClass;
    private final boolean filterDuplicateEvents;
    private final long timestamp;
    private final T value;

    /* JADX INFO: compiled from: EVAEvent.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0001\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005¨\u0006\t"}, d2 = {"Lcom/amazon/eva/core/interfaces/EVAEvent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/eva/core/interfaces/EVAEvent;", ExifInterface.GPS_DIRECTION_TRUE, "typeSerial0", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> KSerializer<EVAEvent<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new EVAEvent$$serializer(typeSerial0);
        }
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.amazon.eva.core.interfaces.EVAEvent", null, 4);
        pluginGeneratedSerialDescriptor.addElement("value", false);
        pluginGeneratedSerialDescriptor.addElement("eventValueClass", false);
        pluginGeneratedSerialDescriptor.addElement(KirchhoffDaoConstants.COLUMN_TIMESTAMP, false);
        pluginGeneratedSerialDescriptor.addElement("filterDuplicateEvents", true);
        $cachedDescriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EVAEvent(int i2, Object obj, KClass kClass, long j2, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, $cachedDescriptor);
        }
        this.value = obj;
        this.eventValueClass = kClass;
        this.timestamp = j2;
        if ((i2 & 8) == 0) {
            this.filterDuplicateEvents = true;
        } else {
            this.filterDuplicateEvents = z2;
        }
        if (obj != 0 && !kClass.isInstance(obj)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public EVAEvent(T t2, KClass<?> eventValueClass, long j2, boolean z2) {
        Intrinsics.checkNotNullParameter(eventValueClass, "eventValueClass");
        this.value = t2;
        this.eventValueClass = eventValueClass;
        this.timestamp = j2;
        this.filterDuplicateEvents = z2;
        if (t2 != null && !eventValueClass.isInstance(t2)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public /* synthetic */ EVAEvent(Object obj, KClass kClass, long j2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, kClass, j2, (i2 & 8) != 0 ? true : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EVAEvent copy$default(EVAEvent eVAEvent, Object obj, KClass kClass, long j2, boolean z2, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = eVAEvent.value;
        }
        if ((i2 & 2) != 0) {
            kClass = eVAEvent.eventValueClass;
        }
        if ((i2 & 4) != 0) {
            j2 = eVAEvent.timestamp;
        }
        if ((i2 & 8) != 0) {
            z2 = eVAEvent.filterDuplicateEvents;
        }
        boolean z3 = z2;
        return eVAEvent.copy(obj, kClass, j2, z3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$eva_core_interfaces_public_release(EVAEvent self, CompositeEncoder output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
        output.encodeNullableSerializableElement(serialDesc, 0, typeSerial0, self.value);
        output.encodeSerializableElement(serialDesc, 1, new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(KClass.class), new Annotation[0]), self.eventValueClass);
        output.encodeLongElement(serialDesc, 2, self.timestamp);
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.filterDuplicateEvents) {
            return;
        }
        output.encodeBooleanElement(serialDesc, 3, self.filterDuplicateEvents);
    }

    public final T component1() {
        return this.value;
    }

    public final KClass<?> component2() {
        return this.eventValueClass;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFilterDuplicateEvents() {
        return this.filterDuplicateEvents;
    }

    public final EVAEvent<T> copy(T value, KClass<?> eventValueClass, long timestamp, boolean filterDuplicateEvents) {
        Intrinsics.checkNotNullParameter(eventValueClass, "eventValueClass");
        return new EVAEvent<>(value, eventValueClass, timestamp, filterDuplicateEvents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EVAEvent)) {
            return false;
        }
        EVAEvent eVAEvent = (EVAEvent) other;
        return Intrinsics.areEqual(this.value, eVAEvent.value) && Intrinsics.areEqual(this.eventValueClass, eVAEvent.eventValueClass) && this.timestamp == eVAEvent.timestamp && this.filterDuplicateEvents == eVAEvent.filterDuplicateEvents;
    }

    public final KClass<?> getEventValueClass() {
        return this.eventValueClass;
    }

    public final boolean getFilterDuplicateEvents() {
        return this.filterDuplicateEvents;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final T getValue() {
        return this.value;
    }

    public int hashCode() {
        T t2 = this.value;
        return Boolean.hashCode(this.filterDuplicateEvents) + F$$ExternalSyntheticOutline1.m((this.eventValueClass.hashCode() + ((t2 == null ? 0 : t2.hashCode()) * 31)) * 31, 31, this.timestamp);
    }

    public String toString() {
        return "EVAEvent(value=" + this.value + ", eventValueClass=" + this.eventValueClass + ", timestamp=" + this.timestamp + ", filterDuplicateEvents=" + this.filterDuplicateEvents + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
