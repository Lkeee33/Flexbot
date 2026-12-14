package com.squareup.workflow1.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.withpersona.sdk2.inquiry.nfc.NfcUtils;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ViewRegistry.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ViewRegistryKt {
    public static final ViewRegistry ViewRegistry() {
        return new TypedViewRegistry(new ViewFactory[0]);
    }

    public static final ViewRegistry ViewRegistry(ViewFactory<?>... bindings) {
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        return new TypedViewRegistry((ViewFactory[]) Arrays.copyOf(bindings, bindings.length));
    }

    public static final <RenderingT> View buildView(ViewRegistry viewRegistry, RenderingT initialRendering, ViewEnvironment initialViewEnvironment, Context contextForNewView, ViewGroup viewGroup, final ViewStarter viewStarter) {
        Intrinsics.checkNotNullParameter(viewRegistry, "<this>");
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
        View viewBuildView = getFactoryForRendering(viewRegistry, initialRendering).buildView(initialRendering, initialViewEnvironment, contextForNewView, viewGroup);
        if (WorkflowViewStateKt.getWorkflowViewStateOrNull(viewBuildView) != null) {
            if (viewStarter == null) {
                return viewBuildView;
            }
            final Function1<View, Unit> starter = ViewShowRenderingKt.getStarter(viewBuildView);
            ViewShowRenderingKt.setStarter(viewBuildView, new Function1<View, Unit>() { // from class: com.squareup.workflow1.ui.ViewRegistryKt$buildView$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v1, types: [com.squareup.workflow1.ui.ViewRegistryKt$buildView$1$2$1$1] */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(View view) {
                    final View newView = view;
                    Intrinsics.checkNotNullParameter(newView, "newView");
                    final Function1<View, Unit> function1 = starter;
                    viewStarter.startView(newView, new Function0<Unit>() { // from class: com.squareup.workflow1.ui.ViewRegistryKt$buildView$1$2$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            function1.invoke(newView);
                            return Unit.INSTANCE;
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
            return viewBuildView;
        }
        throw new IllegalStateException(("View.bindShowRendering should have been called for " + viewBuildView + ", typically by the " + ((Object) ViewFactory.class.getName()) + " that created it.").toString());
    }

    public static /* synthetic */ View buildView$default(ViewRegistry viewRegistry, Object obj, ViewEnvironment viewEnvironment, Context context, ViewGroup viewGroup, ViewStarter viewStarter, int i2, Object obj2) {
        if ((i2 & 8) != 0) {
            viewGroup = null;
        }
        if ((i2 & 16) != 0) {
            viewStarter = null;
        }
        return buildView(viewRegistry, obj, viewEnvironment, context, viewGroup, viewStarter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <RenderingT> ViewFactory<RenderingT> getFactoryForRendering(ViewRegistry viewRegistry, RenderingT rendering) {
        Intrinsics.checkNotNullParameter(viewRegistry, "<this>");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        ViewFactory<RenderingT> factoryFor = viewRegistry.getFactoryFor(Reflection.getOrCreateKotlinClass(rendering.getClass()));
        if (factoryFor == null) {
            AndroidViewRendering androidViewRendering = rendering instanceof AndroidViewRendering ? (AndroidViewRendering) rendering : null;
            factoryFor = androidViewRendering == null ? null : androidViewRendering.getViewFactory();
            if (factoryFor == null) {
                factoryFor = null;
            }
            if (factoryFor == null) {
                NamedViewFactory namedViewFactory = (rendering instanceof Named ? (Named) rendering : null) != null ? NamedViewFactory.INSTANCE : null;
                if (namedViewFactory != null) {
                    return namedViewFactory;
                }
                throw new IllegalArgumentException("A " + ((Object) Reflection.getOrCreateKotlinClass(ViewFactory.class).getQualifiedName()) + " should have been registered to display " + ((Object) Reflection.getOrCreateKotlinClass(rendering.getClass()).getQualifiedName()) + " instances, or that class should implement " + ((Object) Reflection.getOrCreateKotlinClass(AndroidViewRendering.class).getSimpleName()) + NfcUtils.PASSPORT_KEY_FILLER_CHAR + ((Object) Reflection.getOrCreateKotlinClass(rendering.getClass()).getSimpleName()) + ">.");
            }
        }
        return factoryFor;
    }

    public static final ViewRegistry plus(ViewRegistry viewRegistry, ViewFactory<?> binding) {
        Intrinsics.checkNotNullParameter(viewRegistry, "<this>");
        Intrinsics.checkNotNullParameter(binding, "binding");
        return plus(viewRegistry, ViewRegistry(binding));
    }

    public static final ViewRegistry plus(ViewRegistry viewRegistry, ViewRegistry other) {
        Intrinsics.checkNotNullParameter(viewRegistry, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return new CompositeViewRegistry(viewRegistry, other);
    }
}
