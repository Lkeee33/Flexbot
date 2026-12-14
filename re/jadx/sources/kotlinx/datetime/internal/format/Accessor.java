package kotlinx.datetime.internal.format;

import kotlinx.datetime.internal.format.parser.AssignableField;

/* JADX INFO: compiled from: FieldSpec.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Accessor<Object, Field> extends AssignableField<Object, Field> {

    /* JADX INFO: compiled from: FieldSpec.kt */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static <Object, Field> Field getterNotNull(Accessor<? super Object, Field> accessor, Object object) {
            Field field = accessor.getter(object);
            if (field != null) {
                return field;
            }
            throw new IllegalStateException("Field " + accessor.getName() + " is not set");
        }
    }

    Field getter(Object object);

    Field getterNotNull(Object object);
}
