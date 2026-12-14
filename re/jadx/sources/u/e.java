package u;

import a.C0763y;
import androidx.collection.MutableFloatFloatMap$$ExternalSyntheticOutline0;
import com.iloq.sdk.plus.api.data.EnvironmentSetup;
import i.C3408k;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes21.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3408k f10539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnvironmentSetup f10540b;

    public e(C3408k localDataSource) {
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        this.f10539a = localDataSource;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Continuation continuation) {
        c cVar;
        Object obj;
        Object next;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.f10538d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f10538d = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        } else {
            cVar = new c(this, continuation);
        }
        Object objFirst = cVar.f10536b;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.f10538d;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objFirst);
            if (this.f10540b == null) {
                throw new IllegalStateException("EnvironmentSetup has not been initialized. Call setEnv() first.");
            }
            cVar.f10535a = str;
            cVar.f10538d = 1;
            objFirst = FlowKt.first(this.f10539a.a(), cVar);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cVar.f10535a;
            ResultKt.throwOnFailure(objFirst);
        }
        Iterator it = ((Iterable) objFirst).iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((C0763y) next).f307a, str));
        C0763y c0763y = (C0763y) next;
        if (c0763y == null) {
            throw new IllegalStateException(MutableFloatFloatMap$$ExternalSyntheticOutline0.m("EnvironmentSetup cannot find cs ", str, " when resolving Service URL"));
        }
        String str2 = c0763y.f309c;
        EnvironmentSetup environmentSetup = this.f10540b;
        if (environmentSetup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("environmentSetup");
            environmentSetup = null;
        }
        for (Object obj2 : environmentSetup.f3355b) {
            if (StringsKt__StringsKt.contains$default((CharSequence) obj2, (CharSequence) str2, false, 2, (Object) null)) {
                obj = obj2;
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 != null) {
            return str3;
        }
        throw new IllegalStateException(MutableFloatFloatMap$$ExternalSyntheticOutline0.m("Service URL matching \"", str2, "\" cannot be found"));
    }
}
