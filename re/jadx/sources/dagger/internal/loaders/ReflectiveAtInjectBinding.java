package dagger.internal.loaders;

import dagger.internal.Binding;
import dagger.internal.Keys;
import dagger.internal.Linker;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes19.dex */
public final class ReflectiveAtInjectBinding<T> extends Binding<T> {
    private final Constructor<T> constructor;
    private final Binding<?>[] fieldBindings;
    private final Field[] fields;
    private final String[] keys;
    private final ClassLoader loader;
    private final Binding<?>[] parameterBindings;
    private final Class<?> supertype;
    private Binding<? super T> supertypeBinding;

    private ReflectiveAtInjectBinding(String str, String str2, boolean z2, Class<?> cls, Field[] fieldArr, Constructor<T> constructor, int i2, Class<?> cls2, String[] strArr) {
        super(str, str2, z2, cls);
        this.constructor = constructor;
        this.fields = fieldArr;
        this.supertype = cls2;
        this.keys = strArr;
        this.parameterBindings = new Binding[i2];
        this.fieldBindings = new Binding[fieldArr.length];
        this.loader = cls.getClassLoader();
    }

    public static <T> Binding<T> create(Class<T> cls, boolean z2) {
        String str;
        Class<? super T> cls2;
        boolean zIsAnnotationPresent = cls.isAnnotationPresent(Singleton.class);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Class<T> superclass = cls;
        while (true) {
            int i2 = 0;
            if (superclass == Object.class) {
                Constructor<T> declaredConstructor = null;
                for (Constructor<T> constructor : getConstructorsForType(cls)) {
                    if (constructor.isAnnotationPresent(Inject.class)) {
                        if (declaredConstructor != null) {
                            throw new Binding.InvalidBindingException(cls.getName(), "has too many injectable constructors");
                        }
                        declaredConstructor = constructor;
                    }
                }
                if (declaredConstructor == null) {
                    if (!arrayList2.isEmpty()) {
                        try {
                            declaredConstructor = cls.getDeclaredConstructor(null);
                        } catch (NoSuchMethodException unused) {
                        }
                    } else if (z2) {
                        throw new Binding.InvalidBindingException(cls.getName(), "has no injectable members. Do you want to add an injectable constructor?");
                    }
                }
                if (declaredConstructor != null) {
                    if ((declaredConstructor.getModifiers() & 2) != 0) {
                        throw new IllegalStateException("Can't inject private constructor: " + declaredConstructor);
                    }
                    String str2 = Keys.get(cls);
                    declaredConstructor.setAccessible(true);
                    Type[] genericParameterTypes = declaredConstructor.getGenericParameterTypes();
                    int length = genericParameterTypes.length;
                    if (length != 0) {
                        Annotation[][] parameterAnnotations = declaredConstructor.getParameterAnnotations();
                        while (i2 < genericParameterTypes.length) {
                            arrayList.add(Keys.get(genericParameterTypes[i2], parameterAnnotations[i2], declaredConstructor));
                            i2++;
                        }
                    }
                    str = str2;
                    i2 = length;
                } else {
                    if (zIsAnnotationPresent) {
                        throw new IllegalArgumentException("No injectable constructor on @Singleton ".concat(cls.getName()));
                    }
                    str = null;
                }
                Class<? super T> superclass2 = cls.getSuperclass();
                if (superclass2 == null) {
                    cls2 = superclass2;
                } else if (Keys.isPlatformType(superclass2.getName())) {
                    cls2 = null;
                } else {
                    arrayList.add(Keys.getMembersKey(superclass2));
                    cls2 = superclass2;
                }
                return new ReflectiveAtInjectBinding(str, Keys.getMembersKey(cls), zIsAnnotationPresent, cls, (Field[]) arrayList2.toArray(new Field[arrayList2.size()]), declaredConstructor, i2, cls2, (String[]) arrayList.toArray(new String[arrayList.size()]));
            }
            Field[] declaredFields = superclass.getDeclaredFields();
            int length2 = declaredFields.length;
            while (i2 < length2) {
                Field field = declaredFields[i2];
                if (field.isAnnotationPresent(Inject.class) && !Modifier.isStatic(field.getModifiers())) {
                    if ((field.getModifiers() & 2) != 0) {
                        throw new IllegalStateException("Can't inject private field: " + field);
                    }
                    field.setAccessible(true);
                    arrayList2.add(field);
                    arrayList.add(Keys.get(field.getGenericType(), field.getAnnotations(), field));
                }
                i2++;
            }
            superclass = superclass.getSuperclass();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> Constructor<T>[] getConstructorsForType(Class<T> cls) {
        return (Constructor<T>[]) cls.getDeclaredConstructors();
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            Field[] fieldArr = this.fields;
            if (i3 >= fieldArr.length) {
                break;
            }
            Binding<?>[] bindingArr = this.fieldBindings;
            if (bindingArr[i3] == null) {
                bindingArr[i3] = linker.requestBinding(this.keys[i4], fieldArr[i3], this.loader);
            }
            i4++;
            i3++;
        }
        if (this.constructor != null) {
            while (true) {
                Binding<?>[] bindingArr2 = this.parameterBindings;
                if (i2 >= bindingArr2.length) {
                    break;
                }
                if (bindingArr2[i2] == null) {
                    bindingArr2[i2] = linker.requestBinding(this.keys[i4], this.constructor, this.loader);
                }
                i4++;
                i2++;
            }
        }
        if (this.supertype == null || this.supertypeBinding != null) {
            return;
        }
        this.supertypeBinding = (Binding<? super T>) linker.requestBinding(this.keys[i4], this.membersKey, this.loader, false, true);
    }

    @Override // dagger.internal.Binding, javax.inject.Provider
    public T get() {
        if (this.constructor == null) {
            throw new UnsupportedOperationException();
        }
        Object[] objArr = new Object[this.parameterBindings.length];
        int i2 = 0;
        while (true) {
            Binding<?>[] bindingArr = this.parameterBindings;
            if (i2 >= bindingArr.length) {
                try {
                    T tNewInstance = this.constructor.newInstance(objArr);
                    injectMembers(tNewInstance);
                    return tNewInstance;
                } catch (IllegalAccessException e2) {
                    throw new AssertionError(e2);
                } catch (InstantiationException e3) {
                    throw new RuntimeException(e3);
                } catch (InvocationTargetException e4) {
                    Throwable cause = e4.getCause();
                    if (cause instanceof RuntimeException) {
                        throw ((RuntimeException) cause);
                    }
                    throw new RuntimeException(cause);
                }
            }
            objArr[i2] = bindingArr[i2].get();
            i2++;
        }
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        Binding<?>[] bindingArr = this.parameterBindings;
        if (bindingArr != null) {
            Collections.addAll(set, bindingArr);
        }
        Collections.addAll(set2, this.fieldBindings);
        Binding<? super T> binding = this.supertypeBinding;
        if (binding != null) {
            set2.add(binding);
        }
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(T t2) {
        int i2 = 0;
        while (true) {
            try {
                Field[] fieldArr = this.fields;
                if (i2 >= fieldArr.length) {
                    break;
                }
                fieldArr[i2].set(t2, this.fieldBindings[i2].get());
                i2++;
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }
        Binding<? super T> binding = this.supertypeBinding;
        if (binding != null) {
            binding.injectMembers(t2);
        }
    }

    @Override // dagger.internal.Binding
    public String toString() {
        String str = this.provideKey;
        return str != null ? str : this.membersKey;
    }
}
