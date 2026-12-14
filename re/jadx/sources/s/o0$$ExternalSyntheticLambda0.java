package s;

import androidx.compose.material3.DrawerState;
import androidx.compose.runtime.saveable.SaverScope;
import io.ktor.http.URLBuilder;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class o0$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ o0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return o0.a("/locks/mobile-sdk/v1/locks", (URLBuilder) obj, (URLBuilder) obj2);
            default:
                return DrawerState.Companion.Saver$lambda$0((SaverScope) obj, (DrawerState) obj2);
        }
    }
}
