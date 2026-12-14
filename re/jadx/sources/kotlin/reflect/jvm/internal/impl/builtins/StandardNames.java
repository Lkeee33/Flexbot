package kotlin.reflect.jvm.internal.impl.builtins;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: compiled from: StandardNames.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class StandardNames {
    public static final FqName ANNOTATION_PACKAGE_FQ_NAME;
    public static final Name BACKING_FIELD;
    public static final FqName BUILT_INS_PACKAGE_FQ_NAME;
    public static final Set<FqName> BUILT_INS_PACKAGE_FQ_NAMES;
    public static final Name BUILT_INS_PACKAGE_NAME;
    public static final Name CHAR_CODE;
    public static final FqName COLLECTIONS_PACKAGE_FQ_NAME;
    public static final FqName CONCURRENT_ATOMICS_PACKAGE_FQ_NAME;
    public static final FqName CONCURRENT_PACKAGE_FQ_NAME;
    public static final Name CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME;
    public static final FqName CONTINUATION_INTERFACE_FQ_NAME;
    public static final FqName COROUTINES_INTRINSICS_PACKAGE_FQ_NAME;
    public static final FqName COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME;
    public static final FqName COROUTINES_PACKAGE_FQ_NAME;
    public static final Name COROUTINE_SUSPENDED_NAME;
    public static final String DATA_CLASS_COMPONENT_PREFIX;
    public static final Name DATA_CLASS_COPY;
    public static final Name DEFAULT_IMPLS_CLASS_NAME;
    public static final Name DEFAULT_VALUE_PARAMETER;
    public static final FqName DYNAMIC_FQ_NAME;
    public static final Name ENUM_ENTRIES;
    public static final Name ENUM_VALUES;
    public static final Name ENUM_VALUE_OF;
    public static final Name EQUALS_NAME;
    public static final Name HASHCODE_NAME;
    public static final Name IMPLICIT_LAMBDA_PARAMETER_NAME;
    public static final StandardNames INSTANCE = new StandardNames();
    public static final FqName KOTLIN_INTERNAL_FQ_NAME;
    public static final FqName KOTLIN_REFLECT_FQ_NAME;
    public static final Name MAIN;
    public static final Name MAP_ENTRY_KEY;
    public static final Name MAP_ENTRY_VALUE;
    public static final Name NAME;
    public static final Name NEXT_CHAR;
    private static final FqName NON_EXISTENT_CLASS;
    public static final List<String> PREFIXES;
    public static final FqName RANGES_PACKAGE_FQ_NAME;
    public static final FqName RESULT_FQ_NAME;
    public static final FqName SEQUENCES_PACKAGE_FQ_NAME;
    public static final FqName TEXT_PACKAGE_FQ_NAME;
    public static final Name TO_STRING_NAME;

    /* JADX INFO: compiled from: StandardNames.kt */
    public static final class FqNames {
        public static final FqName accessibleLateinitPropertyLiteral;
        public static final FqName annotation;
        public static final FqName annotationRetention;
        public static final FqName annotationTarget;
        public static final Map<FqNameUnsafe, PrimitiveType> arrayClassFqNameToPrimitiveType;
        public static final FqName atomicArray;
        public static final FqName atomicBoolean;
        public static final FqName atomicInt;
        public static final FqName atomicIntArray;
        public static final FqName atomicLong;
        public static final FqName atomicLongArray;
        public static final FqName atomicReference;
        public static final FqName collection;
        public static final FqName contextFunctionTypeParams;
        public static final FqName deprecated;
        public static final FqName deprecatedSinceKotlin;
        public static final FqName deprecationLevel;
        public static final FqName extensionFunctionType;
        public static final FqNameUnsafe findAssociatedObject;
        public static final Map<FqNameUnsafe, PrimitiveType> fqNameToPrimitiveType;
        public static final FqNameUnsafe intRange;
        public static final FqName introducedAt;
        public static final FqName iterable;
        public static final FqName iterator;
        public static final FqNameUnsafe kCallable;
        public static final FqNameUnsafe kClass;
        public static final FqNameUnsafe kDeclarationContainer;
        public static final FqNameUnsafe kMutableProperty0;
        public static final FqNameUnsafe kMutableProperty1;
        public static final FqNameUnsafe kMutableProperty2;
        public static final FqNameUnsafe kMutablePropertyFqName;
        public static final ClassId kProperty;
        public static final FqNameUnsafe kProperty0;
        public static final FqNameUnsafe kProperty1;
        public static final FqNameUnsafe kProperty2;
        public static final FqNameUnsafe kPropertyFqName;
        public static final FqNameUnsafe kType;
        public static final FqName list;
        public static final FqName listIterator;
        public static final FqNameUnsafe longRange;
        public static final FqName map;
        public static final FqName mapEntry;
        public static final FqName mustBeDocumented;
        public static final FqName mutableCollection;
        public static final FqName mutableIterable;
        public static final FqName mutableIterator;
        public static final FqName mutableList;
        public static final FqName mutableListIterator;
        public static final FqName mutableMap;
        public static final FqName mutableMapEntry;
        public static final FqName mutableSet;
        public static final FqName parameterName;
        public static final ClassId parameterNameClassId;
        public static final FqName platformDependent;
        public static final ClassId platformDependentClassId;
        public static final Set<Name> primitiveArrayTypeShortNames;
        public static final Set<Name> primitiveTypeShortNames;
        public static final FqName publishedApi;
        public static final FqName repeatable;
        public static final ClassId repeatableClassId;
        public static final FqName replaceWith;
        public static final FqName retention;
        public static final ClassId retentionClassId;
        public static final FqName set;
        public static final FqName target;
        public static final ClassId targetClassId;
        public static final ClassId uByte;
        public static final FqName uByteArrayFqName;
        public static final FqName uByteFqName;
        public static final ClassId uInt;
        public static final FqName uIntArrayFqName;
        public static final FqName uIntFqName;
        public static final ClassId uLong;
        public static final FqName uLongArrayFqName;
        public static final FqName uLongFqName;
        public static final ClassId uShort;
        public static final FqName uShortArrayFqName;
        public static final FqName uShortFqName;
        public static final FqName unsafeVariance;
        public static final FqNames INSTANCE = new FqNames();
        public static final FqNameUnsafe any = fqNameUnsafe("Any");
        public static final FqNameUnsafe nothing = fqNameUnsafe("Nothing");
        public static final FqNameUnsafe cloneable = fqNameUnsafe("Cloneable");
        public static final FqName suppress = fqName("Suppress");
        public static final FqNameUnsafe unit = fqNameUnsafe("Unit");
        public static final FqNameUnsafe charSequence = fqNameUnsafe("CharSequence");
        public static final FqNameUnsafe string = fqNameUnsafe("String");
        public static final FqNameUnsafe array = fqNameUnsafe("Array");
        public static final FqNameUnsafe _boolean = fqNameUnsafe("Boolean");
        public static final FqNameUnsafe _char = fqNameUnsafe("Char");
        public static final FqNameUnsafe _byte = fqNameUnsafe("Byte");
        public static final FqNameUnsafe _short = fqNameUnsafe("Short");
        public static final FqNameUnsafe _int = fqNameUnsafe("Int");
        public static final FqNameUnsafe _long = fqNameUnsafe("Long");
        public static final FqNameUnsafe _float = fqNameUnsafe("Float");
        public static final FqNameUnsafe _double = fqNameUnsafe("Double");
        public static final FqNameUnsafe number = fqNameUnsafe("Number");
        public static final FqNameUnsafe _enum = fqNameUnsafe("Enum");
        public static final FqNameUnsafe functionSupertype = fqNameUnsafe("Function");
        public static final FqName throwable = fqName("Throwable");
        public static final FqName comparable = fqName("Comparable");

        static {
            FqName fqName = StandardNames.RANGES_PACKAGE_FQ_NAME;
            Name nameIdentifier = Name.identifier("IntRange");
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            intRange = fqName.child(nameIdentifier).toUnsafe();
            Name nameIdentifier2 = Name.identifier("LongRange");
            Intrinsics.checkNotNullExpressionValue(nameIdentifier2, "identifier(...)");
            longRange = fqName.child(nameIdentifier2).toUnsafe();
            deprecated = fqName("Deprecated");
            deprecatedSinceKotlin = fqName("DeprecatedSinceKotlin");
            deprecationLevel = fqName("DeprecationLevel");
            replaceWith = fqName("ReplaceWith");
            extensionFunctionType = fqName("ExtensionFunctionType");
            contextFunctionTypeParams = fqName("ContextFunctionTypeParams");
            FqName fqName2 = fqName("ParameterName");
            parameterName = fqName2;
            ClassId.Companion companion = ClassId.Companion;
            parameterNameClassId = companion.topLevel(fqName2);
            annotation = fqName("Annotation");
            FqName fqNameAnnotationName = annotationName("Target");
            target = fqNameAnnotationName;
            targetClassId = companion.topLevel(fqNameAnnotationName);
            annotationTarget = annotationName("AnnotationTarget");
            annotationRetention = annotationName("AnnotationRetention");
            FqName fqNameAnnotationName2 = annotationName("Retention");
            retention = fqNameAnnotationName2;
            retentionClassId = companion.topLevel(fqNameAnnotationName2);
            FqName fqNameAnnotationName3 = annotationName("Repeatable");
            repeatable = fqNameAnnotationName3;
            repeatableClassId = companion.topLevel(fqNameAnnotationName3);
            mustBeDocumented = annotationName("MustBeDocumented");
            unsafeVariance = fqName("UnsafeVariance");
            publishedApi = fqName("PublishedApi");
            accessibleLateinitPropertyLiteral = StandardNames$FqNames$$ExternalSyntheticOutline0.m("AccessibleLateinitPropertyLiteral", "identifier(...)", StandardNames.KOTLIN_INTERNAL_FQ_NAME);
            FqName fqName3 = new FqName("kotlin.internal.PlatformDependent");
            platformDependent = fqName3;
            platformDependentClassId = companion.topLevel(fqName3);
            introducedAt = fqName("IntroducedAt");
            iterator = collectionsFqName("Iterator");
            iterable = collectionsFqName("Iterable");
            collection = collectionsFqName("Collection");
            list = collectionsFqName("List");
            listIterator = collectionsFqName("ListIterator");
            set = collectionsFqName("Set");
            FqName fqNameCollectionsFqName = collectionsFqName("Map");
            map = fqNameCollectionsFqName;
            mapEntry = StandardNames$FqNames$$ExternalSyntheticOutline0.m("Entry", "identifier(...)", fqNameCollectionsFqName);
            mutableIterator = collectionsFqName("MutableIterator");
            mutableIterable = collectionsFqName("MutableIterable");
            mutableCollection = collectionsFqName("MutableCollection");
            mutableList = collectionsFqName("MutableList");
            mutableListIterator = collectionsFqName("MutableListIterator");
            mutableSet = collectionsFqName("MutableSet");
            FqName fqNameCollectionsFqName2 = collectionsFqName("MutableMap");
            mutableMap = fqNameCollectionsFqName2;
            mutableMapEntry = StandardNames$FqNames$$ExternalSyntheticOutline0.m("MutableEntry", "identifier(...)", fqNameCollectionsFqName2);
            kClass = reflect("KClass");
            kType = reflect("KType");
            kCallable = reflect("KCallable");
            kProperty0 = reflect("KProperty0");
            kProperty1 = reflect("KProperty1");
            kProperty2 = reflect("KProperty2");
            kMutableProperty0 = reflect("KMutableProperty0");
            kMutableProperty1 = reflect("KMutableProperty1");
            kMutableProperty2 = reflect("KMutableProperty2");
            FqNameUnsafe fqNameUnsafeReflect = reflect("KProperty");
            kPropertyFqName = fqNameUnsafeReflect;
            kMutablePropertyFqName = reflect("KMutableProperty");
            kProperty = companion.topLevel(fqNameUnsafeReflect.toSafe());
            kDeclarationContainer = reflect("KDeclarationContainer");
            findAssociatedObject = reflect("findAssociatedObject");
            FqName fqName4 = fqName("UByte");
            uByteFqName = fqName4;
            FqName fqName5 = fqName("UShort");
            uShortFqName = fqName5;
            FqName fqName6 = fqName("UInt");
            uIntFqName = fqName6;
            FqName fqName7 = fqName("ULong");
            uLongFqName = fqName7;
            uByte = companion.topLevel(fqName4);
            uShort = companion.topLevel(fqName5);
            uInt = companion.topLevel(fqName6);
            uLong = companion.topLevel(fqName7);
            uByteArrayFqName = fqName("UByteArray");
            uShortArrayFqName = fqName("UShortArray");
            uIntArrayFqName = fqName("UIntArray");
            uLongArrayFqName = fqName("ULongArray");
            atomicInt = concurrentAtomics("AtomicInt");
            atomicLong = concurrentAtomics("AtomicLong");
            atomicBoolean = concurrentAtomics("AtomicBoolean");
            atomicReference = concurrentAtomics("AtomicReference");
            atomicIntArray = concurrentAtomics("AtomicIntArray");
            atomicLongArray = concurrentAtomics("AtomicLongArray");
            atomicArray = concurrentAtomics("AtomicArray");
            HashSet hashSetNewHashSetWithExpectedSize = CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                hashSetNewHashSetWithExpectedSize.add(primitiveType.getTypeName());
            }
            primitiveTypeShortNames = hashSetNewHashSetWithExpectedSize;
            HashSet hashSetNewHashSetWithExpectedSize2 = CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType2 : PrimitiveType.values()) {
                hashSetNewHashSetWithExpectedSize2.add(primitiveType2.getArrayTypeName());
            }
            primitiveArrayTypeShortNames = hashSetNewHashSetWithExpectedSize2;
            HashMap mapNewHashMapWithExpectedSize = CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType3 : PrimitiveType.values()) {
                FqNames fqNames = INSTANCE;
                String strAsString = primitiveType3.getTypeName().asString();
                Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
                fqNames.getClass();
                mapNewHashMapWithExpectedSize.put(fqNameUnsafe(strAsString), primitiveType3);
            }
            fqNameToPrimitiveType = mapNewHashMapWithExpectedSize;
            HashMap mapNewHashMapWithExpectedSize2 = CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType4 : PrimitiveType.values()) {
                FqNames fqNames2 = INSTANCE;
                String strAsString2 = primitiveType4.getArrayTypeName().asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "asString(...)");
                fqNames2.getClass();
                mapNewHashMapWithExpectedSize2.put(fqNameUnsafe(strAsString2), primitiveType4);
            }
            arrayClassFqNameToPrimitiveType = mapNewHashMapWithExpectedSize2;
        }

        private FqNames() {
        }

        public static FqName annotationName(String str) {
            return StandardNames$FqNames$$ExternalSyntheticOutline0.m(str, "identifier(...)", StandardNames.ANNOTATION_PACKAGE_FQ_NAME);
        }

        public static FqName collectionsFqName(String str) {
            return StandardNames$FqNames$$ExternalSyntheticOutline0.m(str, "identifier(...)", StandardNames.COLLECTIONS_PACKAGE_FQ_NAME);
        }

        public static FqName concurrentAtomics(String str) {
            return StandardNames$FqNames$$ExternalSyntheticOutline0.m(str, "identifier(...)", StandardNames.CONCURRENT_ATOMICS_PACKAGE_FQ_NAME);
        }

        public static FqName fqName(String str) {
            return StandardNames$FqNames$$ExternalSyntheticOutline0.m(str, "identifier(...)", StandardNames.BUILT_INS_PACKAGE_FQ_NAME);
        }

        public static FqNameUnsafe fqNameUnsafe(String str) {
            return fqName(str).toUnsafe();
        }

        @JvmStatic
        public static final FqNameUnsafe reflect(String simpleName) {
            Intrinsics.checkNotNullParameter(simpleName, "simpleName");
            FqName fqName = StandardNames.KOTLIN_REFLECT_FQ_NAME;
            Name nameIdentifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
            return fqName.child(nameIdentifier).toUnsafe();
        }
    }

    static {
        Name nameIdentifier = Name.identifier("field");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
        BACKING_FIELD = nameIdentifier;
        Name nameIdentifier2 = Name.identifier("value");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier2, "identifier(...)");
        DEFAULT_VALUE_PARAMETER = nameIdentifier2;
        Name nameIdentifier3 = Name.identifier("values");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier3, "identifier(...)");
        ENUM_VALUES = nameIdentifier3;
        Name nameIdentifier4 = Name.identifier("entries");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier4, "identifier(...)");
        ENUM_ENTRIES = nameIdentifier4;
        Name nameIdentifier5 = Name.identifier("valueOf");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier5, "identifier(...)");
        ENUM_VALUE_OF = nameIdentifier5;
        Name nameIdentifier6 = Name.identifier("copy");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier6, "identifier(...)");
        DATA_CLASS_COPY = nameIdentifier6;
        DATA_CLASS_COMPONENT_PREFIX = "component";
        Name nameIdentifier7 = Name.identifier("hashCode");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier7, "identifier(...)");
        HASHCODE_NAME = nameIdentifier7;
        Name nameIdentifier8 = Name.identifier("toString");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier8, "identifier(...)");
        TO_STRING_NAME = nameIdentifier8;
        Name nameIdentifier9 = Name.identifier("equals");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier9, "identifier(...)");
        EQUALS_NAME = nameIdentifier9;
        Name nameIdentifier10 = Name.identifier(EzetapConstants.CODE);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier10, "identifier(...)");
        CHAR_CODE = nameIdentifier10;
        Name nameIdentifier11 = Name.identifier("name");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier11, "identifier(...)");
        NAME = nameIdentifier11;
        Name nameIdentifier12 = Name.identifier("main");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier12, "identifier(...)");
        MAIN = nameIdentifier12;
        Name nameIdentifier13 = Name.identifier("nextChar");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier13, "identifier(...)");
        NEXT_CHAR = nameIdentifier13;
        Name nameIdentifier14 = Name.identifier("it");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier14, "identifier(...)");
        IMPLICIT_LAMBDA_PARAMETER_NAME = nameIdentifier14;
        Name nameIdentifier15 = Name.identifier("count");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier15, "identifier(...)");
        CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME = nameIdentifier15;
        Name nameIdentifier16 = Name.identifier("DefaultImpls");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier16, "identifier(...)");
        DEFAULT_IMPLS_CLASS_NAME = nameIdentifier16;
        DYNAMIC_FQ_NAME = new FqName("<dynamic>");
        FqName fqName = new FqName("kotlin.coroutines");
        COROUTINES_PACKAGE_FQ_NAME = fqName;
        COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines.jvm.internal");
        COROUTINES_INTRINSICS_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines.intrinsics");
        Name nameIdentifier17 = Name.identifier("COROUTINE_SUSPENDED");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier17, "identifier(...)");
        COROUTINE_SUSPENDED_NAME = nameIdentifier17;
        CONTINUATION_INTERFACE_FQ_NAME = StandardNames$FqNames$$ExternalSyntheticOutline0.m("Continuation", "identifier(...)", fqName);
        RESULT_FQ_NAME = new FqName("kotlin.Result");
        FqName fqName2 = new FqName("kotlin.reflect");
        KOTLIN_REFLECT_FQ_NAME = fqName2;
        PREFIXES = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"KProperty", "KMutableProperty", "KFunction", "KSuspendFunction"});
        Name nameIdentifier18 = Name.identifier("kotlin");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier18, "identifier(...)");
        BUILT_INS_PACKAGE_NAME = nameIdentifier18;
        Name nameIdentifier19 = Name.identifier("key");
        Intrinsics.checkNotNullExpressionValue(nameIdentifier19, "identifier(...)");
        MAP_ENTRY_KEY = nameIdentifier19;
        MAP_ENTRY_VALUE = nameIdentifier2;
        FqName fqName3 = FqName.Companion.topLevel(nameIdentifier18);
        BUILT_INS_PACKAGE_FQ_NAME = fqName3;
        FqName fqNameM = StandardNames$FqNames$$ExternalSyntheticOutline0.m("annotation", "identifier(...)", fqName3);
        ANNOTATION_PACKAGE_FQ_NAME = fqNameM;
        FqName fqNameM2 = StandardNames$FqNames$$ExternalSyntheticOutline0.m("collections", "identifier(...)", fqName3);
        COLLECTIONS_PACKAGE_FQ_NAME = fqNameM2;
        SEQUENCES_PACKAGE_FQ_NAME = StandardNames$FqNames$$ExternalSyntheticOutline0.m("sequences", "identifier(...)", fqName3);
        FqName fqNameM3 = StandardNames$FqNames$$ExternalSyntheticOutline0.m("ranges", "identifier(...)", fqName3);
        RANGES_PACKAGE_FQ_NAME = fqNameM3;
        TEXT_PACKAGE_FQ_NAME = StandardNames$FqNames$$ExternalSyntheticOutline0.m("text", "identifier(...)", fqName3);
        FqName fqNameM4 = StandardNames$FqNames$$ExternalSyntheticOutline0.m("internal", "identifier(...)", fqName3);
        KOTLIN_INTERNAL_FQ_NAME = fqNameM4;
        FqName fqNameM5 = StandardNames$FqNames$$ExternalSyntheticOutline0.m("concurrent", "identifier(...)", fqName3);
        CONCURRENT_PACKAGE_FQ_NAME = fqNameM5;
        FqName fqNameM6 = StandardNames$FqNames$$ExternalSyntheticOutline0.m("atomics", "identifier(...)", fqNameM5);
        CONCURRENT_ATOMICS_PACKAGE_FQ_NAME = fqNameM6;
        NON_EXISTENT_CLASS = new FqName("error.NonExistentClass");
        BUILT_INS_PACKAGE_FQ_NAMES = SetsKt__SetsKt.setOf((Object[]) new FqName[]{fqName3, fqNameM2, fqNameM3, fqNameM, fqName2, fqNameM4, fqName, fqNameM6});
    }

    private StandardNames() {
    }

    @JvmStatic
    public static final ClassId getFunctionClassId(int i2) {
        FqName fqName = BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier = Name.identifier(getFunctionName(i2));
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
        return new ClassId(fqName, nameIdentifier);
    }

    @JvmStatic
    public static final String getFunctionName(int i2) {
        return j$a$$ExternalSyntheticOutline1.m(i2, "Function");
    }

    @JvmStatic
    public static final FqName getPrimitiveFqName(PrimitiveType primitiveType) {
        Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
        return BUILT_INS_PACKAGE_FQ_NAME.child(primitiveType.getTypeName());
    }

    @JvmStatic
    public static final String getSuspendFunctionName(int i2) {
        return FunctionTypeKind.SuspendFunction.INSTANCE.getClassNamePrefix() + i2;
    }

    @JvmStatic
    public static final boolean isPrimitiveArray(FqNameUnsafe arrayFqName) {
        Intrinsics.checkNotNullParameter(arrayFqName, "arrayFqName");
        return FqNames.arrayClassFqNameToPrimitiveType.get(arrayFqName) != null;
    }
}
