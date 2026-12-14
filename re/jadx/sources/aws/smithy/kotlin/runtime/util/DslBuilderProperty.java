package aws.smithy.kotlin.runtime.util;

import a.b$$ExternalSyntheticLambda1;
import aws.smithy.kotlin.runtime.ClientException;
import com.amazon.meridian.alert.MeridianAlert$$ExternalSyntheticLambda9;
import com.amazon.rds.drawer.RDSDrawer$$ExternalSyntheticLambda2;
import e.w0$$ExternalSyntheticLambda6;
import k.Y$$ExternalSyntheticLambda16;
import k.Y$$ExternalSyntheticLambda20;
import k.Y$$ExternalSyntheticLambda21;
import k.Y$$ExternalSyntheticLambda22;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DslBuilderProperty.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DslBuilderProperty<SuperBuilder, SuperBuilt> {
    public Function1<? super SuperBuilder, Unit> configApplicator;
    public final DslFactory<SuperBuilder, SuperBuilt> defaultFactory;
    public DslFactory<? extends SuperBuilder, ? extends SuperBuilt> factory;
    public SuperBuilt instance;
    public final Y$$ExternalSyntheticLambda21 managedTransform;
    public SupplierState state;
    public Function0<? extends SuperBuilt> supply;
    public final Function1<SuperBuilt, Function1<SuperBuilder, Unit>> toBuilderApplicator;

    /* JADX INFO: compiled from: DslBuilderProperty.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SupplierState.values().length];
            try {
                iArr[SupplierState.NOT_INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SupplierState.EXPLICIT_INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DslBuilderProperty() {
        throw null;
    }

    public DslBuilderProperty(DslFactory defaultFactory, Function1 toBuilderApplicator) {
        Y$$ExternalSyntheticLambda21 managedTransform = new Y$$ExternalSyntheticLambda21(3);
        Intrinsics.checkNotNullParameter(defaultFactory, "defaultFactory");
        Intrinsics.checkNotNullParameter(toBuilderApplicator, "toBuilderApplicator");
        Intrinsics.checkNotNullParameter(managedTransform, "managedTransform");
        this.defaultFactory = defaultFactory;
        this.toBuilderApplicator = toBuilderApplicator;
        this.managedTransform = managedTransform;
        this.configApplicator = new Y$$ExternalSyntheticLambda22(4);
        this.factory = defaultFactory;
        this.state = SupplierState.NOT_INITIALIZED;
        this.supply = new MeridianAlert$$ExternalSyntheticLambda9(this, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object _init_$lambda$0(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object _set_instance_$lambda$5(DslBuilderProperty dslBuilderProperty) {
        Y$$ExternalSyntheticLambda21 y$$ExternalSyntheticLambda21 = dslBuilderProperty.managedTransform;
        SuperBuilt superbuiltInvoke = dslBuilderProperty.factory.invoke(new Y$$ExternalSyntheticLambda16(2));
        y$$ExternalSyntheticLambda21.getClass();
        return _init_$lambda$0(superbuiltInvoke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _set_instance_$lambda$5$lambda$4(Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object _set_instance_$lambda$6(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _set_instance_$lambda$7(Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configApplicator$lambda$1(Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dsl$lambda$8(Function1 function1, Function1 function2, Object obj) {
        function1.invoke(obj);
        function2.invoke(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object dsl$lambda$9(DslBuilderProperty dslBuilderProperty, DslFactory dslFactory) {
        Y$$ExternalSyntheticLambda21 y$$ExternalSyntheticLambda21 = dslBuilderProperty.managedTransform;
        Object objInvoke = dslFactory.invoke(dslBuilderProperty.configApplicator);
        y$$ExternalSyntheticLambda21.getClass();
        return _init_$lambda$0(objInvoke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object supply$lambda$3(DslBuilderProperty dslBuilderProperty) {
        Y$$ExternalSyntheticLambda21 y$$ExternalSyntheticLambda21 = dslBuilderProperty.managedTransform;
        SuperBuilt superbuiltInvoke = dslBuilderProperty.factory.invoke(new b$$ExternalSyntheticLambda1(3));
        y$$ExternalSyntheticLambda21.getClass();
        return _init_$lambda$0(superbuiltInvoke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit supply$lambda$3$lambda$2(Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <SubBuilder extends SuperBuilder, SubBuilt extends SuperBuilt> void dsl(DslFactory<? extends SubBuilder, ? extends SubBuilt> factory, Function1<? super SubBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(block, "block");
        if (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()] == 2) {
            throw new ClientException("An explicit instance is already configured and its configuration cannot be modified");
        }
        this.state = SupplierState.EXPLICIT_CONFIG;
        this.factory = factory;
        this.configApplicator = new DslBuilderProperty$$ExternalSyntheticLambda2(0, this.configApplicator, block);
        this.supply = new DslBuilderProperty$$ExternalSyntheticLambda3(0, this, factory);
    }

    public final void setInstance(SuperBuilt superbuilt) {
        Function0<? extends SuperBuilt> w0__externalsyntheticlambda6;
        Function1<SuperBuilder, Unit> y$$ExternalSyntheticLambda20;
        this.state = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()] == 1 ? SupplierState.INITIALIZED : SupplierState.EXPLICIT_INSTANCE;
        this.instance = superbuilt;
        if (superbuilt == null) {
            this.factory = this.defaultFactory;
            w0__externalsyntheticlambda6 = new RDSDrawer$$ExternalSyntheticLambda2(this, 2);
        } else {
            w0__externalsyntheticlambda6 = new w0$$ExternalSyntheticLambda6(superbuilt, 2);
        }
        this.supply = w0__externalsyntheticlambda6;
        if (superbuilt == null || (y$$ExternalSyntheticLambda20 = this.toBuilderApplicator.invoke(superbuilt)) == null) {
            y$$ExternalSyntheticLambda20 = new Y$$ExternalSyntheticLambda20(4);
        }
        this.configApplicator = y$$ExternalSyntheticLambda20;
    }
}
