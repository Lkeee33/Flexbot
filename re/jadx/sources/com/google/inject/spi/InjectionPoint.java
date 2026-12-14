package com.google.inject.spi;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.ObjectArrays;
import com.google.inject.ConfigurationException;
import com.google.inject.Key;
import com.google.inject.TypeLiteral;
import com.google.inject.internal.Annotations;
import com.google.inject.internal.DeclaredMembers;
import com.google.inject.internal.ErrorId;
import com.google.inject.internal.Errors;
import com.google.inject.internal.ErrorsException;
import com.google.inject.internal.KotlinSupport;
import com.google.inject.internal.MoreTypes;
import com.google.inject.internal.Nullability;
import com.google.inject.internal.util.Classes;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes15.dex */
public final class InjectionPoint {
    private static final Logger logger = Logger.getLogger(InjectionPoint.class.getName());
    public final TypeLiteral<?> declaringType;
    public final ImmutableList<Dependency<?>> dependencies;
    public final AccessibleObject member;

    public static class InjectableField extends InjectableMember {
        public final Field field;

        public InjectableField(TypeLiteral<?> typeLiteral, Field field, Annotation annotation) {
            super(typeLiteral, annotation);
            this.field = field;
        }

        @Override // com.google.inject.spi.InjectionPoint.InjectableMember
        public final InjectionPoint toInjectionPoint() {
            return new InjectionPoint(this.declaringType, this.field);
        }
    }

    public static abstract class InjectableMember {
        public final TypeLiteral<?> declaringType;
        public final boolean jsr330;
        public InjectableMember next;
        public final boolean optional;
        public InjectableMember previous;

        public InjectableMember(TypeLiteral<?> typeLiteral, Annotation annotation) {
            this.declaringType = typeLiteral;
            if (annotation.annotationType() == Inject.class) {
                this.optional = false;
                this.jsr330 = true;
            } else {
                this.jsr330 = false;
                this.optional = ((com.google.inject.Inject) annotation).optional();
            }
        }

        public abstract InjectionPoint toInjectionPoint();
    }

    public static class InjectableMembers {
        public InjectableMember head;
        public InjectableMember tail;

        public final void add(InjectableMember injectableMember) {
            if (this.head == null) {
                this.tail = injectableMember;
                this.head = injectableMember;
            } else {
                InjectableMember injectableMember2 = this.tail;
                injectableMember.previous = injectableMember2;
                injectableMember2.next = injectableMember;
                this.tail = injectableMember;
            }
        }
    }

    public static class InjectableMethod extends InjectableMember {
        public final Method method;
        public boolean overrodeGuiceInject;

        public InjectableMethod(TypeLiteral<?> typeLiteral, Method method, Annotation annotation) {
            super(typeLiteral, annotation);
            this.method = method;
        }

        @Override // com.google.inject.spi.InjectionPoint.InjectableMember
        public final InjectionPoint toInjectionPoint() {
            return new InjectionPoint(this.method, this.declaringType);
        }
    }

    public static class OverrideIndex {
        public HashMap bySignature;
        public final InjectableMembers injectableMembers;
        public Method lastMethod;
        public Signature lastSignature;
        public Position position = Position.TOP;

        public OverrideIndex(InjectableMembers injectableMembers) {
            this.injectableMembers = injectableMembers;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ List lambda$add$0(Signature signature) {
            return new ArrayList();
        }

        public final boolean removeIfOverriddenBy(Method method, boolean z2, InjectableMethod injectableMethod) {
            if (this.position != Position.TOP) {
                HashMap map = this.bySignature;
                InjectableMembers injectableMembers = this.injectableMembers;
                if (map == null) {
                    this.bySignature = new HashMap();
                    for (InjectableMember injectableMember = injectableMembers.head; injectableMember != null; injectableMember = injectableMember.next) {
                        if (injectableMember instanceof InjectableMethod) {
                            InjectableMethod injectableMethod2 = (InjectableMethod) injectableMember;
                            Method method2 = injectableMethod2.method;
                            if (!Modifier.isFinal(method2.getModifiers())) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(injectableMethod2);
                                this.bySignature.put(new Signature(method2), arrayList);
                            }
                        }
                    }
                }
                this.lastMethod = method;
                Signature signature = new Signature(method);
                this.lastSignature = signature;
                List list = (List) this.bySignature.get(signature);
                if (list != null) {
                    Iterator it = list.iterator();
                    boolean z3 = false;
                    while (it.hasNext()) {
                        InjectableMethod injectableMethod3 = (InjectableMethod) it.next();
                        if (InjectionPoint.overrides(method, injectableMethod3.method)) {
                            boolean z4 = !injectableMethod3.jsr330 || injectableMethod3.overrodeGuiceInject;
                            if (injectableMethod != null) {
                                injectableMethod.overrodeGuiceInject = z4;
                            }
                            if (z2 || !z4) {
                                it.remove();
                                injectableMembers.getClass();
                                InjectableMember injectableMember2 = injectableMethod3.previous;
                                if (injectableMember2 != null) {
                                    injectableMember2.next = injectableMethod3.next;
                                }
                                InjectableMember injectableMember3 = injectableMethod3.next;
                                if (injectableMember3 != null) {
                                    injectableMember3.previous = injectableMember2;
                                }
                                if (injectableMembers.head == injectableMethod3) {
                                    injectableMembers.head = injectableMember3;
                                }
                                if (injectableMembers.tail == injectableMethod3) {
                                    injectableMembers.tail = injectableMethod3.previous;
                                }
                                z3 = true;
                            }
                        }
                    }
                    return z3;
                }
            }
            return false;
        }
    }

    public enum Position {
        TOP,
        MIDDLE,
        BOTTOM
    }

    public static class Signature {
        public final int hash;
        public final String name;
        public final Class<?>[] parameterTypes;

        public Signature(Method method) {
            String name = method.getName();
            this.name = name;
            Class<?>[] parameterTypes = method.getParameterTypes();
            this.parameterTypes = parameterTypes;
            int iHashCode = (name.hashCode() * 31) + parameterTypes.length;
            for (Class<?> cls : parameterTypes) {
                iHashCode = (iHashCode * 31) + cls.hashCode();
            }
            this.hash = iHashCode;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Signature)) {
                return false;
            }
            Signature signature = (Signature) obj;
            Class<?>[] clsArr = signature.parameterTypes;
            if (!this.name.equals(signature.name)) {
                return false;
            }
            Class<?>[] clsArr2 = this.parameterTypes;
            if (clsArr2.length != clsArr.length) {
                return false;
            }
            for (int i2 = 0; i2 < clsArr2.length; i2++) {
                if (clsArr2[i2] != clsArr[i2]) {
                    return false;
                }
            }
            return true;
        }

        public final int hashCode() {
            return this.hash;
        }
    }

    public InjectionPoint(TypeLiteral typeLiteral, Field field) {
        ArrayList arrayList;
        Key<?> key;
        this.member = field;
        this.declaringType = typeLiteral;
        Annotation[] annotations = getAnnotations(field);
        Annotation[] annotations2 = field.getAnnotatedType().getAnnotations();
        Errors errors = new Errors(field);
        try {
            key = Annotations.getKey(typeLiteral.getFieldType(field), field, annotations, errors);
        } catch (ConfigurationException e2) {
            errors.merge(e2.messages);
            key = null;
        } catch (ErrorsException e3) {
            Errors errors2 = e3.errors.root;
            if (errors2 != errors.root && (arrayList = errors2.errors) != null) {
                errors.merge(arrayList);
            }
            key = null;
        }
        errors.throwConfigurationExceptionIfErrorsExist();
        if (!Nullability.hasNullableAnnotation(annotations) && !Nullability.hasNullableAnnotation(annotations2)) {
            KotlinSupport.getInstance().getClass();
        }
        this.dependencies = ImmutableList.of(new Dependency(this, key, -1));
    }

    public InjectionPoint(Constructor constructor, TypeLiteral typeLiteral) {
        this.member = constructor;
        this.declaringType = typeLiteral;
        Errors errors = new Errors(constructor);
        KotlinSupport.getInstance().getClass();
        this.dependencies = forMember(errors, constructor, typeLiteral, constructor.getAnnotatedParameterTypes(), constructor.getParameterAnnotations(), KotlinSupport.getInstance().getIsParameterKotlinNullablePredicate());
    }

    public InjectionPoint(Method method, TypeLiteral typeLiteral) {
        this.member = method;
        this.declaringType = typeLiteral;
        this.dependencies = forMember(new Errors(method), method, typeLiteral, method.getAnnotatedParameterTypes(), method.getParameterAnnotations(), KotlinSupport.getInstance().getIsParameterKotlinNullablePredicate$1());
    }

    private static boolean checkForMisplacedBindingAnnotations(Member member, Errors errors) {
        Annotation annotationFindBindingAnnotation = Annotations.findBindingAnnotation(errors, member, ((AnnotatedElement) member).getAnnotations());
        if (annotationFindBindingAnnotation == null) {
            return false;
        }
        if (member instanceof Method) {
            try {
                Method method = (Method) member;
                if (method.getDeclaringClass().getDeclaredField(method.getName()) != null) {
                    return false;
                }
            } catch (NoSuchFieldException unused) {
            }
        }
        errors.getClass();
        errors.addMessage(ErrorId.MISPLACED_BINDING_ANNOTATION, "%s is annotated with %s, but binding annotations should be applied to its parameters instead.", member, annotationFindBindingAnnotation);
        return true;
    }

    public static <T> InjectionPoint forConstructor(Constructor<T> constructor) {
        return new InjectionPoint(constructor, TypeLiteral.get((Class) constructor.getDeclaringClass()));
    }

    public static <T> InjectionPoint forConstructor(Constructor<T> constructor, TypeLiteral<? extends T> typeLiteral) {
        if (typeLiteral.rawType != constructor.getDeclaringClass()) {
            Errors errors = new Errors(typeLiteral);
            errors.addMessage(ErrorId.CONSTRUCTOR_NOT_DEFINED_BY_TYPE, "%s does not define %s", typeLiteral, constructor);
            errors.throwConfigurationExceptionIfErrorsExist();
        }
        return new InjectionPoint(constructor, typeLiteral);
    }

    public static InjectionPoint forConstructorOf(TypeLiteral<?> typeLiteral) {
        return forConstructorOf(typeLiteral, false);
    }

    public static InjectionPoint forConstructorOf(TypeLiteral<?> typeLiteral, boolean z2) {
        Constructor constructor;
        Class<?> rawType = MoreTypes.getRawType(typeLiteral.type);
        final Errors errors = new Errors(rawType);
        List list = (List) Arrays.stream(rawType.getDeclaredConstructors()).filter(new InjectionPoint$$ExternalSyntheticLambda0()).collect(Collectors.toList());
        list.stream().filter(new InjectionPoint$$ExternalSyntheticLambda1()).filter(new InjectionPoint$$ExternalSyntheticLambda2()).forEach(new Consumer() { // from class: com.google.inject.spi.InjectionPoint$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                errors.addMessage(ErrorId.OPTIONAL_CONSTRUCTOR, "%s is annotated @Inject(optional=true), but constructors cannot be optional.", (Constructor) obj);
            }
        });
        if (list.size() > 1) {
            errors.addMessage(ErrorId.TOO_MANY_CONSTRUCTORS, "%s has more than one constructor annotated with @Inject. %s", rawType, "Injectable classes must have either one (and only one) constructor annotated with @Inject or a zero-argument constructor that is not private.");
            constructor = null;
        } else {
            constructor = (Constructor) Iterables.getOnlyElement(list, null);
            if (constructor != null) {
                checkForMisplacedBindingAnnotations(constructor, errors);
            }
        }
        if (z2 && constructor == null) {
            errors.atInjectRequired(typeLiteral);
        }
        errors.throwConfigurationExceptionIfErrorsExist();
        if (constructor != null) {
            return new InjectionPoint(constructor, typeLiteral);
        }
        try {
            Constructor<?> declaredConstructor = rawType.getDeclaredConstructor(null);
            if (Modifier.isPrivate(declaredConstructor.getModifiers()) && !Modifier.isPrivate(rawType.getModifiers())) {
                errors.missingConstructor(typeLiteral);
                throw new ConfigurationException(errors.getMessages());
            }
            checkForMisplacedBindingAnnotations(declaredConstructor, errors);
            return new InjectionPoint(declaredConstructor, typeLiteral);
        } catch (NoSuchMethodException unused) {
            errors.missingConstructor(typeLiteral);
            throw new ConfigurationException(errors.getMessages());
        }
    }

    public static InjectionPoint forConstructorOf(Class<?> cls) {
        return forConstructorOf((TypeLiteral<?>) TypeLiteral.get((Class) cls));
    }

    public static Set<InjectionPoint> forInstanceMethodsAndFields(TypeLiteral<?> typeLiteral) {
        Errors errors = new Errors();
        Set<InjectionPoint> injectionPoints = getInjectionPoints(typeLiteral, false, errors);
        if (errors.root.errors == null) {
            return injectionPoints;
        }
        ConfigurationException configurationException = new ConfigurationException(errors.getMessages());
        Set<InjectionPoint> set = injectionPoints;
        Object obj = configurationException.partialValue;
        Preconditions.checkState(obj == null, "Can't clobber existing partial value %s with %s", obj, set);
        ConfigurationException configurationException2 = new ConfigurationException(configurationException.messages);
        configurationException2.partialValue = set;
        throw configurationException2;
    }

    public static Set<InjectionPoint> forInstanceMethodsAndFields(Class<?> cls) {
        return forInstanceMethodsAndFields((TypeLiteral<?>) TypeLiteral.get((Class) cls));
    }

    public static <T> InjectionPoint forMethod(Method method, TypeLiteral<T> typeLiteral) {
        return new InjectionPoint(method, typeLiteral);
    }

    public static Set<InjectionPoint> forStaticMethodsAndFields(TypeLiteral<?> typeLiteral) {
        Set<InjectionPoint> injectionPoints;
        Errors errors = new Errors();
        if (typeLiteral.rawType.isInterface()) {
            errors.addMessage(ErrorId.STATIC_INJECTION_ON_INTERFACE, "%s is an interface, but interfaces have no static injection points.", typeLiteral.rawType);
            injectionPoints = null;
        } else {
            injectionPoints = getInjectionPoints(typeLiteral, true, errors);
        }
        if (errors.root.errors == null) {
            return injectionPoints;
        }
        ConfigurationException configurationException = new ConfigurationException(errors.getMessages());
        Set<InjectionPoint> set = injectionPoints;
        Object obj = configurationException.partialValue;
        Preconditions.checkState(obj == null, "Can't clobber existing partial value %s with %s", obj, set);
        ConfigurationException configurationException2 = new ConfigurationException(configurationException.messages);
        configurationException2.partialValue = set;
        throw configurationException2;
    }

    public static Set<InjectionPoint> forStaticMethodsAndFields(Class<?> cls) {
        return forStaticMethodsAndFields((TypeLiteral<?>) TypeLiteral.get((Class) cls));
    }

    public static Annotation[] getAnnotations(Field field) {
        Annotation[] annotations = field.getAnnotations();
        Annotation[] annotations2 = KotlinSupport.getInstance().getAnnotations();
        return annotations2.length == 0 ? annotations : (Annotation[]) ObjectArrays.concat(annotations, annotations2, Annotation.class);
    }

    public static Annotation getAtInject(AnnotatedElement annotatedElement) {
        Annotation annotation = annotatedElement.getAnnotation(Inject.class);
        return annotation == null ? annotatedElement.getAnnotation(com.google.inject.Inject.class) : annotation;
    }

    private static Field[] getDeclaredFields(TypeLiteral<?> typeLiteral) {
        return DeclaredMembers.getDeclaredFields(typeLiteral.rawType);
    }

    private static Method[] getDeclaredMethods(TypeLiteral<?> typeLiteral) {
        return DeclaredMembers.getDeclaredMethods(typeLiteral.rawType);
    }

    private static Set<InjectionPoint> getInjectionPoints(TypeLiteral<?> typeLiteral, boolean z2, Errors errors) {
        Annotation atInject;
        InjectableMembers injectableMembers = new InjectableMembers();
        List<TypeLiteral<?>> listHierarchyFor = hierarchyFor(typeLiteral);
        boolean z3 = true;
        int size = listHierarchyFor.size() - 1;
        int i2 = size;
        OverrideIndex overrideIndex = null;
        while (i2 >= 0) {
            if (overrideIndex != null && i2 < size) {
                if (i2 == 0) {
                    overrideIndex.position = Position.BOTTOM;
                } else {
                    overrideIndex.position = Position.MIDDLE;
                }
            }
            TypeLiteral<?> typeLiteral2 = listHierarchyFor.get(i2);
            for (Field field : getDeclaredFields(typeLiteral2)) {
                if (Modifier.isStatic(field.getModifiers()) == z2 && (atInject = getAtInject(field)) != null) {
                    InjectableField injectableField = new InjectableField(typeLiteral2, field, atInject);
                    if (injectableField.jsr330 && Modifier.isFinal(field.getModifiers())) {
                        errors.getClass();
                        errors.addMessage(ErrorId.INJECT_FINAL_FIELD, "Injected field %s cannot be final.", field);
                    }
                    injectableMembers.add(injectableField);
                }
            }
            Method[] declaredMethods = getDeclaredMethods(typeLiteral2);
            int length = declaredMethods.length;
            int i3 = 0;
            while (i3 < length) {
                Method method = declaredMethods[i3];
                if (isEligibleForInjection(method, z2)) {
                    Annotation atInject2 = getAtInject(method);
                    if (atInject2 != null) {
                        InjectableMethod injectableMethod = new InjectableMethod(typeLiteral2, method, atInject2);
                        if (checkForMisplacedBindingAnnotations(method, errors) || !isValidMethod(injectableMethod, errors)) {
                            if (overrideIndex != null) {
                                if (overrideIndex.removeIfOverriddenBy(method, false, injectableMethod)) {
                                    logger.log(Level.WARNING, "Method: {0} is not a valid injectable method (because it either has misplaced binding annotations or specifies type parameters) but is overriding a method that is valid. Because it is not valid, the method will not be injected. To fix this, make the method a valid injectable method.", method);
                                }
                            }
                        } else if (z2) {
                            injectableMembers.add(injectableMethod);
                        } else {
                            if (overrideIndex == null) {
                                overrideIndex = new OverrideIndex(injectableMembers);
                            } else {
                                overrideIndex.removeIfOverriddenBy(method, z3, injectableMethod);
                            }
                            overrideIndex.injectableMembers.add(injectableMethod);
                            if (overrideIndex.position != Position.BOTTOM) {
                                Method method2 = injectableMethod.method;
                                if (!Modifier.isFinal(method2.getModifiers()) && overrideIndex.bySignature != null) {
                                    ((List) overrideIndex.bySignature.computeIfAbsent(method2 == overrideIndex.lastMethod ? overrideIndex.lastSignature : new Signature(method2), new InjectionPoint$OverrideIndex$$ExternalSyntheticLambda0())).add(injectableMethod);
                                }
                            }
                        }
                    } else if (overrideIndex != null && overrideIndex.removeIfOverriddenBy(method, false, null)) {
                        logger.log(Level.WARNING, "Method: {0} is not annotated with @Inject but is overriding a method that is annotated with @javax.inject.Inject.Because it is not annotated with @Inject, the method will not be injected. To fix this, annotate the method with @Inject.", method);
                    }
                }
                i3++;
                z3 = true;
            }
            i2--;
            z3 = true;
        }
        if (injectableMembers.head == null) {
            return Collections.EMPTY_SET;
        }
        ImmutableSet.Builder builder = ImmutableSet.builder();
        for (InjectableMember injectableMember = injectableMembers.head; injectableMember != null; injectableMember = injectableMember.next) {
            try {
                builder.add(injectableMember.toInjectionPoint());
            } catch (ConfigurationException e2) {
                if (!injectableMember.optional) {
                    errors.merge(e2.messages);
                }
            }
        }
        return builder.build();
    }

    private static List<TypeLiteral<?>> hierarchyFor(TypeLiteral<?> typeLiteral) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            Class<?> cls = typeLiteral.rawType;
            if (cls == Object.class) {
                return arrayList;
            }
            arrayList.add(typeLiteral);
            Class<? super Object> superclass = cls.getSuperclass();
            boolean zIsAssignableFrom = superclass.isAssignableFrom(cls);
            Type type = typeLiteral.type;
            Preconditions.checkArgument(zIsAssignableFrom, "%s is not a supertype of %s", superclass, type);
            typeLiteral = TypeLiteral.get(typeLiteral.resolveType(MoreTypes.getGenericSupertype(type, cls, superclass)));
        }
    }

    private static boolean isEligibleForInjection(Method method, boolean z2) {
        return (Modifier.isStatic(method.getModifiers()) != z2 || method.isBridge() || method.isSynthetic()) ? false : true;
    }

    private static boolean isValidMethod(InjectableMethod injectableMethod, Errors errors) {
        boolean z2 = true;
        if (injectableMethod.jsr330) {
            Method method = injectableMethod.method;
            if (Modifier.isAbstract(method.getModifiers())) {
                errors.getClass();
                errors.addMessage(ErrorId.INJECT_ABSTRACT_METHOD, "Injected method %s cannot be abstract.", method);
                z2 = false;
            }
            if (method.getTypeParameters().length > 0) {
                errors.getClass();
                errors.addMessage(ErrorId.INJECT_METHOD_WITH_TYPE_PARAMETER, "Injected method %s cannot declare type parameters of its own.", method);
                return false;
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$forConstructorOf$0(Constructor constructor) {
        return constructor.isAnnotationPresent(com.google.inject.Inject.class) || constructor.isAnnotationPresent(Inject.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$forConstructorOf$1(Constructor constructor) {
        return constructor.isAnnotationPresent(com.google.inject.Inject.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$forConstructorOf$2(Constructor constructor) {
        return ((com.google.inject.Inject) constructor.getAnnotation(com.google.inject.Inject.class)).optional();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean overrides(Method method, Method method2) {
        int modifiers = method2.getModifiers();
        if (Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers)) {
            return true;
        }
        if (Modifier.isPrivate(modifiers)) {
            return false;
        }
        return method.getDeclaringClass().getPackage().equals(method2.getDeclaringClass().getPackage());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InjectionPoint)) {
            return false;
        }
        InjectionPoint injectionPoint = (InjectionPoint) obj;
        return this.member.equals(injectionPoint.member) && this.declaringType.equals(injectionPoint.declaringType);
    }

    public final ImmutableList forMember(Errors errors, Executable executable, TypeLiteral typeLiteral, AnnotatedType[] annotatedTypeArr, Annotation[][] annotationArr, Predicate predicate) {
        Type[] genericParameterTypes;
        ArrayList arrayList;
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        Type type = typeLiteral.type;
        Class<?> cls = typeLiteral.rawType;
        if (executable instanceof Method) {
            Method method = (Method) executable;
            Preconditions.checkArgument(method.getDeclaringClass().isAssignableFrom(cls), "%s is not defined by a supertype of %s", method, type);
            genericParameterTypes = method.getGenericParameterTypes();
        } else {
            if (!(executable instanceof Constructor)) {
                throw new IllegalArgumentException("Not a method or a constructor: " + executable);
            }
            Constructor constructor = (Constructor) executable;
            Preconditions.checkArgument(constructor.getDeclaringClass().isAssignableFrom(cls), "%s does not construct a supertype of %s", constructor, type);
            genericParameterTypes = constructor.getGenericParameterTypes();
        }
        TypeLiteral[] typeLiteralArr = new TypeLiteral[genericParameterTypes.length];
        int i2 = 0;
        for (int i3 = 0; i3 < genericParameterTypes.length; i3++) {
            typeLiteralArr[i3] = TypeLiteral.get(typeLiteral.resolveType(genericParameterTypes[i3]));
        }
        for (TypeLiteral typeLiteral2 : ImmutableList.copyOf(typeLiteralArr)) {
            try {
                Annotation[] annotations = annotatedTypeArr[i2].getAnnotations();
                Annotation[] annotationArr2 = annotationArr[i2];
                Key<?> key = Annotations.getKey(typeLiteral2, executable, annotationArr2, errors);
                if (!Nullability.hasNullableAnnotation(annotationArr2) && !Nullability.hasNullableAnnotation(annotations)) {
                    predicate.test(Integer.valueOf(i2));
                }
                arrayListNewArrayList.add(new Dependency(this, key, i2));
                i2++;
            } catch (ConfigurationException e2) {
                errors.merge(e2.messages);
            } catch (ErrorsException e3) {
                Errors errors2 = e3.errors.root;
                if (errors2 != errors.root && (arrayList = errors2.errors) != null) {
                    errors.merge(arrayList);
                }
            }
        }
        errors.throwConfigurationExceptionIfErrorsExist();
        return ImmutableList.copyOf((Collection) arrayListNewArrayList);
    }

    public final int hashCode() {
        return this.declaringType.hashCode ^ this.member.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Member] */
    public final String toString() {
        return Classes.toString(this.member);
    }
}
