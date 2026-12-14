package androidx.compose.ui.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.vector.PathBuilder;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class TextInclusionStrategy$Companion$$ExternalSyntheticLambda2 implements TextInclusionStrategy {
    public static PathBuilder m(float f2, float f3) {
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(f2, f3);
        return pathBuilder;
    }

    public static ArrayList m(LinkedHashMap linkedHashMap, Object obj) {
        ArrayList arrayList = new ArrayList();
        linkedHashMap.put(obj, arrayList);
        return arrayList;
    }

    @Override // androidx.compose.ui.text.TextInclusionStrategy
    public boolean isIncluded(Rect rect, Rect rect2) {
        return TextInclusionStrategy.Companion.ContainsCenter$lambda$0(rect, rect2);
    }
}
