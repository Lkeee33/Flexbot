package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.ezetap.sdk.AppConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: compiled from: TypeMappingMode.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class TypeMappingMode {
    public static final TypeMappingMode CLASS_DECLARATION;
    public static final Companion Companion = new Companion(null);
    public static final TypeMappingMode DEFAULT;
    public static final TypeMappingMode DEFAULT_UAST;
    public static final TypeMappingMode GENERIC_ARGUMENT;
    public static final TypeMappingMode GENERIC_ARGUMENT_FOR_SUPER_TYPES_AS_IS;
    public static final TypeMappingMode GENERIC_ARGUMENT_UAST;
    public static final TypeMappingMode INVOKE_DYNAMIC_BOOTSTRAP_ARGUMENT;
    public static final TypeMappingMode RETURN_TYPE_BOXED;
    public static final TypeMappingMode SUPER_TYPE;
    public static final TypeMappingMode SUPER_TYPE_AS_IS;
    public static final TypeMappingMode SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;
    public static final TypeMappingMode VALUE_FOR_ANNOTATION;
    public final TypeMappingMode genericArgumentMode;
    public final TypeMappingMode genericContravariantArgumentMode;
    public final TypeMappingMode genericInvariantArgumentMode;
    public final boolean ignoreTypeArgumentsBounds;
    public final boolean isForAnnotationParameter;
    public final boolean kotlinCollectionsToJavaCollections;
    public final boolean mapTypeAliases;
    public final boolean needInlineClassWrapping;
    public final boolean needPrimitiveBoxing;
    public final boolean skipDeclarationSiteWildcards;
    public final boolean skipDeclarationSiteWildcardsIfPossible;

    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        TypeMappingMode typeMappingMode = new TypeMappingMode(z2, z3, z4, z5, z6, null, false, null, null, z7, z8, 2047, null);
        GENERIC_ARGUMENT = typeMappingMode;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        TypeMappingMode typeMappingMode2 = null;
        TypeMappingMode typeMappingMode3 = null;
        TypeMappingMode typeMappingMode4 = new TypeMappingMode(z9, z10, z7, z8, z11, null, z12, typeMappingMode2, typeMappingMode3, false, true, 1023, defaultConstructorMarker);
        GENERIC_ARGUMENT_FOR_SUPER_TYPES_AS_IS = typeMappingMode4;
        boolean z13 = false;
        TypeMappingMode typeMappingMode5 = new TypeMappingMode(z9, z10, z7, z8, z11, 0 == true ? 1 : 0, z12, typeMappingMode2, typeMappingMode3, true, z13, 1535, defaultConstructorMarker);
        GENERIC_ARGUMENT_UAST = typeMappingMode5;
        RETURN_TYPE_BOXED = new TypeMappingMode(z9, true, z7, z8, z11, 0 == true ? 1 : 0, z12, typeMappingMode2, typeMappingMode3, false, z13, 2045, defaultConstructorMarker);
        DEFAULT = new TypeMappingMode(z2, z3, z4, z5, z6, typeMappingMode, false, null, null, z7, z8, AppConstants.REQ_CODE_PAY_CHEQUE, 0 == true ? 1 : 0);
        DEFAULT_UAST = new TypeMappingMode(false, false, z7, z8, false, typeMappingMode5, z12, typeMappingMode2, typeMappingMode3, true, z13, 1500, defaultConstructorMarker);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z14 = false;
        TypeMappingMode typeMappingMode6 = null;
        TypeMappingMode typeMappingMode7 = null;
        CLASS_DECLARATION = new TypeMappingMode(z2, true, z4, z5, z6, typeMappingMode, z14, typeMappingMode6, typeMappingMode7, z7, z8, AppConstants.REQ_CODE_PAY_CHEQUE, defaultConstructorMarker2);
        boolean z15 = false;
        SUPER_TYPE = new TypeMappingMode(z2, z15, z4, true, z6, typeMappingMode, z14, typeMappingMode6, typeMappingMode7, z7, z8, 2007, defaultConstructorMarker2);
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = true;
        boolean z19 = false;
        boolean z20 = false;
        boolean z21 = true;
        SUPER_TYPE_AS_IS = new TypeMappingMode(z16, z17, z7, z18, z19, typeMappingMode4, z12, typeMappingMode2, typeMappingMode3, z20, z21, 983, defaultConstructorMarker);
        SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new TypeMappingMode(z16, z17, z7, z18, z19, typeMappingMode4, z12, typeMappingMode2, typeMappingMode3, z20, z21, 919, defaultConstructorMarker);
        boolean z22 = true;
        boolean z23 = false;
        TypeMappingMode typeMappingMode8 = null;
        boolean z24 = false;
        VALUE_FOR_ANNOTATION = new TypeMappingMode(z2, z15, z22, z23, z6, typeMappingMode, false, null, typeMappingMode8, z7, z24, 2008, null);
        INVOKE_DYNAMIC_BOOTSTRAP_ARGUMENT = new TypeMappingMode(true, z22, z23, z6, false, null, true, typeMappingMode8, null, z24, false, 1980, null);
    }

    public TypeMappingMode() {
        this(false, false, false, false, false, null, false, null, null, false, false, 2047, null);
    }

    public TypeMappingMode(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, TypeMappingMode typeMappingMode, boolean z7, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z8, boolean z9) {
        this.needPrimitiveBoxing = z2;
        this.needInlineClassWrapping = z3;
        this.isForAnnotationParameter = z4;
        this.skipDeclarationSiteWildcards = z5;
        this.skipDeclarationSiteWildcardsIfPossible = z6;
        this.genericArgumentMode = typeMappingMode;
        this.kotlinCollectionsToJavaCollections = z7;
        this.genericContravariantArgumentMode = typeMappingMode2;
        this.genericInvariantArgumentMode = typeMappingMode3;
        this.mapTypeAliases = z8;
        this.ignoreTypeArgumentsBounds = z9;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TypeMappingMode(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, TypeMappingMode typeMappingMode, boolean z7, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z8, boolean z9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        z2 = (i2 & 1) != 0 ? true : z2;
        z3 = (i2 & 2) != 0 ? true : z3;
        z4 = (i2 & 4) != 0 ? false : z4;
        z5 = (i2 & 8) != 0 ? false : z5;
        z6 = (i2 & 16) != 0 ? false : z6;
        typeMappingMode = (i2 & 32) != 0 ? null : typeMappingMode;
        this(z2, z3, z4, z5, z6, typeMappingMode, (i2 & 64) != 0 ? true : z7, (i2 & 128) != 0 ? typeMappingMode : typeMappingMode2, (i2 & 256) != 0 ? typeMappingMode : typeMappingMode3, (i2 & 512) != 0 ? false : z8, (i2 & 1024) != 0 ? false : z9);
    }

    public final boolean getKotlinCollectionsToJavaCollections() {
        return this.kotlinCollectionsToJavaCollections;
    }

    public final boolean getMapTypeAliases() {
        return this.mapTypeAliases;
    }

    public final boolean getNeedInlineClassWrapping() {
        return this.needInlineClassWrapping;
    }

    public final boolean getNeedPrimitiveBoxing() {
        return this.needPrimitiveBoxing;
    }

    public final boolean isForAnnotationParameter() {
        return this.isForAnnotationParameter;
    }

    public final TypeMappingMode toGenericArgumentMode(Variance effectiveVariance, boolean z2) {
        Intrinsics.checkNotNullParameter(effectiveVariance, "effectiveVariance");
        if (!z2 || !this.isForAnnotationParameter) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[effectiveVariance.ordinal()];
            if (i2 == 1) {
                TypeMappingMode typeMappingMode = this.genericContravariantArgumentMode;
                if (typeMappingMode != null) {
                    return typeMappingMode;
                }
            } else if (i2 != 2) {
                TypeMappingMode typeMappingMode2 = this.genericArgumentMode;
                if (typeMappingMode2 != null) {
                    return typeMappingMode2;
                }
            } else {
                TypeMappingMode typeMappingMode3 = this.genericInvariantArgumentMode;
                if (typeMappingMode3 != null) {
                    return typeMappingMode3;
                }
            }
        }
        return this;
    }

    public final TypeMappingMode wrapInlineClassesMode() {
        return new TypeMappingMode(this.needPrimitiveBoxing, true, this.isForAnnotationParameter, this.skipDeclarationSiteWildcards, this.skipDeclarationSiteWildcardsIfPossible, this.genericArgumentMode, this.kotlinCollectionsToJavaCollections, this.genericContravariantArgumentMode, this.genericInvariantArgumentMode, this.mapTypeAliases, this.ignoreTypeArgumentsBounds);
    }
}
