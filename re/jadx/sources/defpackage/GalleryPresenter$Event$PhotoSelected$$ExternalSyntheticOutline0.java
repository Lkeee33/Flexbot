package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.amazon.apollo.flex.scheduling.graphql.models.type.GraphQLString;
import com.apollographql.apollo3.api.CompiledGraphQL;
import com.apollographql.apollo3.api.CompiledNotNullType;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0 {
    public static CompiledNotNullType m(GraphQLString.Companion companion, String str, String str2, String str3) {
        CompiledNotNullType compiledNotNullTypeM20244notNull = CompiledGraphQL.m20244notNull(companion.getType());
        Intrinsics.checkNotNullParameter(str, str2);
        Intrinsics.checkNotNullParameter(compiledNotNullTypeM20244notNull, str3);
        return compiledNotNullTypeM20244notNull;
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void m(ComposeUiNode.Companion companion, Composer composer, MeasurePolicy measurePolicy, Composer composer2, CompositionLocalMap compositionLocalMap) {
        Updater.m5712setimpl(composer, measurePolicy, companion.getSetMeasurePolicy());
        Updater.m5712setimpl(composer2, compositionLocalMap, companion.getSetResolvedCompositionLocals());
    }

    public static boolean m(String str, Locale locale, String str2, String str3) {
        String upperCase = str.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, str2);
        return Intrinsics.areEqual(str3, upperCase);
    }
}
