package io.swagger.client.infrastructure;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ApplicationDelegates.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/swagger/client/infrastructure/ApplicationDelegates;", "", "<init>", "()V", "SetOnce", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApplicationDelegates {
    public static final ApplicationDelegates INSTANCE = new ApplicationDelegates();

    /* JADX INFO: compiled from: ApplicationDelegates.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0004"}, d2 = {"Lio/swagger/client/infrastructure/ApplicationDelegates$SetOnce;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/properties/ReadWriteProperty;", "", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SetOnce<T> implements ReadWriteProperty<Object, T> {
        public boolean isSet;
        public T value;

        public SetOnce() {
            this(null);
        }

        public SetOnce(T t2) {
            this.value = t2;
        }

        @Override // kotlin.properties.ReadOnlyProperty
        public final T getValue(Object obj, KProperty<?> property) {
            Intrinsics.checkNotNullParameter(property, "property");
            T t2 = this.value;
            if (t2 != null) {
                return t2;
            }
            throw new IllegalStateException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(property.getName(), " not initialized"));
        }

        @Override // kotlin.properties.ReadWriteProperty
        public final void setValue(Object obj, KProperty<?> property, T t2) {
            Intrinsics.checkNotNullParameter(property, "property");
            synchronized (this) {
                try {
                    if (!this.isSet) {
                        this.value = t2;
                        this.isSet = true;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private ApplicationDelegates() {
    }

    public static ReadWriteProperty setOnce$default(ApplicationDelegates applicationDelegates, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = null;
        }
        applicationDelegates.getClass();
        return new SetOnce(obj);
    }
}
