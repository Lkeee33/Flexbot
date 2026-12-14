package androidx.compose.material;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.Color;
import com.amplifyframework.ui.liveness.ml.FaceDetector;
import com.facebook.react.uimanager.ViewProps;
import com.reactcommunity.rndatetimepicker.Common;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'¢\u0006\u0002\u0010\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'¢\u0006\u0002\u0010\u0007J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH'¢\u0006\u0002\u0010\u000eJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H'¢\u0006\u0002\u0010\u0011J+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0017¢\u0006\u0002\u0010\u000eJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H'¢\u0006\u0002\u0010\u0011J+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0017¢\u0006\u0002\u0010\u000eJ+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH'¢\u0006\u0002\u0010\u000eJ\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u0006H'¢\u0006\u0002\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Landroidx/compose/material/TextFieldColors;", "", Common.TEXT_COLOR, "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", ViewProps.BACKGROUND_COLOR, "placeholderColor", "labelColor", "error", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "leadingIconColor", "isError", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "trailingIconColor", "indicatorColor", "cursorColor", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TextFieldColors {
    @FunctionKeyMeta(endOffset = 2982, key = 159681018, startOffset = 2931)
    @Composable
    State<Color> backgroundColor(boolean z2, Composer composer, int i2);

    @FunctionKeyMeta(endOffset = 7022, key = 1505401298, startOffset = 6975)
    @Composable
    State<Color> cursorColor(boolean z2, Composer composer, int i2);

    @FunctionKeyMeta(endOffset = 6793, key = -1265289230, startOffset = 6656)
    @Composable
    State<Color> indicatorColor(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i2);

    @FunctionKeyMeta(endOffset = 3915, key = 1326777069, startOffset = 3784)
    @Composable
    State<Color> labelColor(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i2);

    @FunctionKeyMeta(endOffset = 5086, key = -1036335134, startOffset = 4856)
    @Composable
    default State<Color> leadingIconColor(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i2) {
        composer.startReplaceGroup(-1036335134);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1036335134, i2, -1, "androidx.compose.material.TextFieldColors.leadingIconColor (TextFieldDefaults.kt:123)");
        }
        State<Color> stateLeadingIconColor = leadingIconColor(z2, z3, composer, (i2 & 126) | ((i2 >> 3) & FaceDetector.NUM_BOXES));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return stateLeadingIconColor;
    }

    @FunctionKeyMeta(endOffset = 4467, key = -981186591, startOffset = 4397)
    @Deprecated
    @Composable
    State<Color> leadingIconColor(boolean z2, boolean z3, Composer composer, int i2);

    @FunctionKeyMeta(endOffset = 3204, key = 1839526705, startOffset = 3152)
    @Composable
    State<Color> placeholderColor(boolean z2, Composer composer, int i2);

    @FunctionKeyMeta(endOffset = 2774, key = 386415451, startOffset = 2729)
    @Composable
    State<Color> textColor(boolean z2, Composer composer, int i2);

    @FunctionKeyMeta(endOffset = 6263, key = 454310320, startOffset = 6031)
    @Composable
    default State<Color> trailingIconColor(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i2) {
        composer.startReplaceGroup(454310320);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(454310320, i2, -1, "androidx.compose.material.TextFieldColors.trailingIconColor (TextFieldDefaults.kt:155)");
        }
        State<Color> stateTrailingIconColor = trailingIconColor(z2, z3, composer, (i2 & 126) | ((i2 >> 3) & FaceDetector.NUM_BOXES));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return stateTrailingIconColor;
    }

    @FunctionKeyMeta(endOffset = 5641, key = 1094463791, startOffset = 5570)
    @Deprecated
    @Composable
    State<Color> trailingIconColor(boolean z2, boolean z3, Composer composer, int i2);
}
