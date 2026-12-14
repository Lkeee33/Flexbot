package a;

import androidx.compose.ui.graphics.drawscope.DrawContext;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B$$ExternalSyntheticOutline0 implements ObjectConstructor {
    public static int m(int i2, int i3, List list) {
        return (list.hashCode() + i2) * i3;
    }

    public static void m(DrawContext drawContext, long j2) {
        drawContext.getCanvas().restore();
        drawContext.mo7107setSizeuvyYCjk(j2);
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newMapConstructor$14();
    }
}
