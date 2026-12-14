package kotlin.reflect.jvm.internal.impl.builtins;

import android.credentials.CreateCredentialResponse;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class StandardNames$FqNames$$ExternalSyntheticOutline0 {
    public static /* bridge */ /* synthetic */ CreateCredentialResponse m(Object obj) {
        return (CreateCredentialResponse) obj;
    }

    public static FqName m(String str, String str2, FqName fqName) {
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, str2);
        return fqName.child(nameIdentifier);
    }
}
