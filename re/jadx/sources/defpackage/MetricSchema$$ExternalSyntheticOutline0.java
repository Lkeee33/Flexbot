package defpackage;

import android.database.Cursor;
import androidx.compose.runtime.ComposerKt;
import com.amazon.apollo.flex.scheduling.graphql.models.type.GraphQLString;
import com.apollographql.apollo3.api.CustomScalarType;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MetricSchema$$ExternalSyntheticOutline0 implements SQLiteEventStore.Function {
    public static CustomScalarType m(GraphQLString.Companion companion, String str, String str2, String str3) {
        CustomScalarType type = companion.getType();
        Intrinsics.checkNotNullParameter(str, str2);
        Intrinsics.checkNotNullParameter(type, str3);
        return type;
    }

    public static String m(Class cls) {
        String simpleName = Reflection.getOrCreateKotlinClass(cls).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        return simpleName;
    }

    public static void m(int i2, String str) {
        ComposerKt.composeImmediateRuntimeError(str + i2);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return Boolean.valueOf(((Cursor) obj).moveToNext());
    }
}
