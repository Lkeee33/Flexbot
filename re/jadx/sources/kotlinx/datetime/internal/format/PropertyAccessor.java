package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty1;

/* JADX INFO: compiled from: FieldSpec.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class PropertyAccessor<Object, Field> implements Accessor<Object, Field> {
    public final KMutableProperty1<Object, Field> property;

    public PropertyAccessor(KMutableProperty1<Object, Field> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.property = property;
    }

    @Override // kotlinx.datetime.internal.format.parser.AssignableField
    public final String getName() {
        return this.property.getName();
    }

    @Override // kotlinx.datetime.internal.format.Accessor
    public final Field getter(Object object) {
        return this.property.get(object);
    }

    @Override // kotlinx.datetime.internal.format.Accessor
    public final Field getterNotNull(Object object) {
        return (Field) Accessor.DefaultImpls.getterNotNull(this, object);
    }

    @Override // kotlinx.datetime.internal.format.parser.AssignableField
    public final Field trySetWithoutReassigning(Object object, Field field) {
        KMutableProperty1<Object, Field> kMutableProperty1 = this.property;
        Field field2 = kMutableProperty1.get(object);
        if (field2 == null) {
            kMutableProperty1.set(object, field);
            return null;
        }
        if (Intrinsics.areEqual(field2, field)) {
            return null;
        }
        return field2;
    }
}
