package io.ktor.http;

import android.content.Context;
import android.view.View;
import com.scandit.datacapture.barcode.count.capture.list.BarcodeCountCaptureList;
import com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow.h;
import com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow.j;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.z1;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.F;
import com.scandit.datacapture.core.ui.control.LinearControlGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: Url.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Url$encodedPathAndQuery$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Url$encodedPathAndQuery$2(Object obj, int i2) {
        super(0);
        this.$r8$classId = i2;
        this.this$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Url url = (Url) this.this$0;
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) url.urlString, '/', url.protocol.name.length() + 3, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    return "";
                }
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) url.urlString, '#', iIndexOf$default, false, 4, (Object) null);
                if (iIndexOf$default2 == -1) {
                    String strSubstring = url.urlString.substring(iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                    return strSubstring;
                }
                String strSubstring2 = url.urlString.substring(iIndexOf$default, iIndexOf$default2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring2;
            case 1:
                return (BarcodeCountCaptureList) this.this$0;
            case 2:
                j jVar = (j) this.this$0;
                z1 z1Var = jVar.f4614c;
                h action = new h(jVar);
                z1Var.getClass();
                Intrinsics.checkNotNullParameter(action, "action");
                Context context = z1Var.f4975a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return (View) action.invoke(context);
            case 3:
                ((F) this.this$0).f5364k.f();
                return Unit.INSTANCE;
            default:
                return LinearControlGroup.access$createView((LinearControlGroup) this.this$0);
        }
    }
}
