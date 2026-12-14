package androidx.room;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.text.TextInclusionStrategy;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class RoomMasterTable$$ExternalSyntheticOutline0 implements TextInclusionStrategy {
    public static String m(int i2, String str) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(str);
        return sb.toString();
    }

    public static String m(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullExpressionValue(str, str2);
        return str3 + str4;
    }

    public static String m(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, str2);
        return str3 + str4 + str5;
    }

    public static List m(PathBuilder pathBuilder, float f2, float f3, float f4, float f5) {
        pathBuilder.reflectiveCurveToRelative(f2, f3, f4, f5);
        pathBuilder.close();
        return pathBuilder.getNodes();
    }

    public static void m(String str, String str2, Logger logger, Level level, RuntimeException runtimeException) {
        logger.log(level, str + str2, (Throwable) runtimeException);
    }

    @Override // androidx.compose.ui.text.TextInclusionStrategy
    public boolean isIncluded(Rect rect, Rect rect2) {
        return TextInclusionStrategy.Companion.ContainsAll$lambda$0(rect, rect2);
    }
}
