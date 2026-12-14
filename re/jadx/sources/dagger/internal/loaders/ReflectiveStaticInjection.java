package dagger.internal.loaders;

import dagger.internal.Binding;
import dagger.internal.Keys;
import dagger.internal.Linker;
import dagger.internal.StaticInjection;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes19.dex */
public final class ReflectiveStaticInjection extends StaticInjection {
    private Binding<?>[] bindings;
    private final Field[] fields;
    private final ClassLoader loader;

    private ReflectiveStaticInjection(ClassLoader classLoader, Field[] fieldArr) {
        this.fields = fieldArr;
        this.loader = classLoader;
    }

    public static StaticInjection create(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers()) && field.isAnnotationPresent(Inject.class)) {
                field.setAccessible(true);
                arrayList.add(field);
            }
        }
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("No static injections: ".concat(cls.getName()));
        }
        return new ReflectiveStaticInjection(cls.getClassLoader(), (Field[]) arrayList.toArray(new Field[arrayList.size()]));
    }

    @Override // dagger.internal.StaticInjection
    public void attach(Linker linker) {
        this.bindings = new Binding[this.fields.length];
        int i2 = 0;
        while (true) {
            Field[] fieldArr = this.fields;
            if (i2 >= fieldArr.length) {
                return;
            }
            Field field = fieldArr[i2];
            this.bindings[i2] = linker.requestBinding(Keys.get(field.getGenericType(), field.getAnnotations(), field), field, this.loader);
            i2++;
        }
    }

    @Override // dagger.internal.StaticInjection
    public void inject() {
        int i2 = 0;
        while (true) {
            try {
                Field[] fieldArr = this.fields;
                if (i2 >= fieldArr.length) {
                    return;
                }
                fieldArr[i2].set(null, this.bindings[i2].get());
                i2++;
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }
    }
}
