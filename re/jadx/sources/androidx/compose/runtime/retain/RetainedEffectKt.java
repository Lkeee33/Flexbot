package androidx.compose.runtime.retain;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.amazon.rds.toolbar.RDSToolbar$$ExternalSyntheticLambda2;
import com.amplifyframework.ui.liveness.ml.FaceDetector;
import g.b0$$ExternalSyntheticLambda8;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import o.o$$ExternalSyntheticLambda0;
import o.o$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: RetainedEffect.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\t\u001a7\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u000b\u001aA\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\r\u001a;\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u000f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u000e\"\u0004\u0018\u00010\u00072\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/runtime/retain/RetainedEffectScope;", "Landroidx/compose/runtime/retain/RetainedEffectResult;", "effect", "", "RetainedEffect", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "key1", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "key2", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "key3", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "keys", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "InternalRetainedEffectScope", "Landroidx/compose/runtime/retain/RetainedEffectScope;", "", "RetainedEffectNoParamError", "Ljava/lang/String;", "runtime-retain"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RetainedEffectKt {
    private static final RetainedEffectScope InternalRetainedEffectScope = new RetainedEffectScope();
    private static final String RetainedEffectNoParamError = "RetainedEffect must provide one or more 'key' parameters that define the identity of the RetainedEffect and determine when its previous effect should be disposed and a new effect started for the new key.";

    @FunctionKeyMeta(endOffset = 12047, key = 130977115, startOffset = 11854)
    @Composable
    public static final void RetainedEffect(Object obj, Object obj2, Object obj3, Function1<? super RetainedEffectScope, ? extends RetainedEffectResult> function1, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(130977115, i2, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:243)");
        }
        Object[] objArr = {obj, obj2, obj3};
        boolean z2 = (((i2 & 7168) ^ 3072) > 2048 && composer.changed(function1)) || (i2 & 3072) == 2048;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new o$$ExternalSyntheticLambda0(function1, 2);
            composer.updateRememberedValue(objRememberedValue);
        }
        RetainKt.retain(1776543431, Arrays.copyOf(objArr, 3), (Function0) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    @FunctionKeyMeta(endOffset = 9070, key = -593547589, startOffset = 8899)
    @Composable
    public static final void RetainedEffect(Object obj, Object obj2, Function1<? super RetainedEffectScope, ? extends RetainedEffectResult> function1, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-593547589, i2, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:190)");
        }
        Object[] objArr = {obj, obj2};
        boolean z2 = (((i2 & FaceDetector.NUM_BOXES) ^ 384) > 256 && composer.changed(function1)) || (i2 & 384) == 256;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new b0$$ExternalSyntheticLambda8(function1, 3);
            composer.updateRememberedValue(objRememberedValue);
        }
        RetainKt.retain(1776543431, Arrays.copyOf(objArr, 2), (Function0) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    @FunctionKeyMeta(endOffset = 6133, key = 45580315, startOffset = 5995)
    @Composable
    public static final void RetainedEffect(Object obj, Function1<? super RetainedEffectScope, ? extends RetainedEffectResult> function1, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(45580315, i2, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:138)");
        }
        Object[] objArr = {obj};
        boolean z2 = (((i2 & 112) ^ 48) > 32 && composer.changed(function1)) || (i2 & 48) == 32;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new RDSToolbar$$ExternalSyntheticLambda2(function1, 1);
            composer.updateRememberedValue(objRememberedValue);
        }
        RetainKt.retain(1776543431, Arrays.copyOf(objArr, 1), (Function0) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    @FunctionKeyMeta(endOffset = 2965, key = 829391227, startOffset = 2845)
    @Deprecated
    @Composable
    public static final void RetainedEffect(Function1<? super RetainedEffectScope, ? extends RetainedEffectResult> function1, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(829391227, i2, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:87)");
        }
        throw new IllegalStateException(RetainedEffectNoParamError);
    }

    @FunctionKeyMeta(endOffset = 14920, key = 712993160, startOffset = 14763)
    @Composable
    public static final void RetainedEffect(Object[] objArr, Function1<? super RetainedEffectScope, ? extends RetainedEffectResult> function1, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(712993160, i2, -1, "androidx.compose.runtime.retain.RetainedEffect (RetainedEffect.kt:293)");
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean z2 = (((i2 & 112) ^ 48) > 32 && composer.changed(function1)) || (i2 & 48) == 32;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new o$$ExternalSyntheticLambda1(function1, 1);
            composer.updateRememberedValue(objRememberedValue);
        }
        RetainKt.retain(1776543431, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), (Function0) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RetainedEffectImpl RetainedEffect$lambda$0$0(Function1 function1) {
        return new RetainedEffectImpl(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RetainedEffectImpl RetainedEffect$lambda$1$0(Function1 function1) {
        return new RetainedEffectImpl(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RetainedEffectImpl RetainedEffect$lambda$2$0(Function1 function1) {
        return new RetainedEffectImpl(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RetainedEffectImpl RetainedEffect$lambda$3$0(Function1 function1) {
        return new RetainedEffectImpl(function1);
    }
}
