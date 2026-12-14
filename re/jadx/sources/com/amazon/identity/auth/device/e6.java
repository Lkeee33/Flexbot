package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import java.util.List;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f1530a = new a();

    /* JADX INFO: compiled from: DCP */
    public class a {
        public final boolean a(Context context, Intent intent) {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            return listQueryIntentActivities != null && listQueryIntentActivities.size() > 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public static Intent a(Context context, String str) {
        Intent intent;
        a aVar = f1530a;
        z2.a aVarB = z2.b(context);
        if (aVarB == null) {
            intent = null;
        } else {
            String str2 = aVarB.f3044a;
            intent = new Intent();
            intent.setClassName(str2, str);
            if (!aVar.a(context, intent)) {
                intent = null;
            }
        }
        if (intent != null) {
            return intent;
        }
        String packageName = context.getPackageName();
        Intent intent2 = new Intent();
        intent2.setClassName(packageName, str);
        if (aVar.a(context, intent2)) {
            return intent2;
        }
        return null;
    }
}
