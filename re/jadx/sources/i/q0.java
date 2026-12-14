package i;

import android.content.Context;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import app.cash.sqldelight.db.AfterVersion;
import app.cash.sqldelight.driver.android.AndroidSqliteDriver;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;

/* JADX INFO: loaded from: classes19.dex */
public abstract class q0 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(n0 n0Var, ContinuationImpl continuationImpl) {
        o0 o0Var;
        if (continuationImpl instanceof o0) {
            o0Var = (o0) continuationImpl;
            int i2 = o0Var.f8829c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o0Var.f8829c = i2 - Integer.MIN_VALUE;
            } else {
                o0Var = new o0(continuationImpl);
            }
        } else {
            o0Var = new o0(continuationImpl);
        }
        Object objA = o0Var.f8828b;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = o0Var.f8829c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            System.loadLibrary("sqlcipher");
            C c2 = n0Var.f8826b;
            o0Var.f8827a = n0Var;
            o0Var.f8829c = 1;
            objA = ((J) c2).a(o0Var);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n0Var = o0Var.f8827a;
            ResultKt.throwOnFailure(objA);
        }
        byte[] bytes = ((String) objA).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SupportOpenHelperFactory factory = new SupportOpenHelperFactory(bytes);
        Intrinsics.checkNotNullParameter(Reflection.getOrCreateKotlinClass(W.class), "<this>");
        j.b schema = j.b.f8903a;
        Context context = n0Var.f8825a;
        Intrinsics.checkNotNullParameter(Reflection.getOrCreateKotlinClass(W.class), "<this>");
        p0 callback = new p0(schema, new AfterVersion[0]);
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new AndroidSqliteDriver(factory.create(SupportSQLiteOpenHelper.Configuration.INSTANCE.builder(context).callback(callback).name("ResidentialDb").noBackupDirectory(false).build()), null, 20);
    }
}
