package com.scandit.datacapture.tools.internal.module.mapmaker;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3172f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f7608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f7609b;

    public final String toString() {
        O o2;
        O o3 = new O();
        t tVar = this.f7608a;
        if (tVar != null) {
            String strA = AbstractC3168b.a(tVar.toString());
            o2 = new O();
            o3.f7604c = o2;
            o2.f7603b = strA;
            o2.f7602a = "keyStrength";
        } else {
            o2 = o3;
        }
        t tVar2 = this.f7609b;
        if (tVar2 != null) {
            String strA2 = AbstractC3168b.a(tVar2.toString());
            O o4 = new O();
            o2.f7604c = o4;
            o4.f7603b = strA2;
            o4.f7602a = "valueStrength";
        }
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(32, "f{");
        O o5 = o3.f7604c;
        String str = "";
        while (o5 != null) {
            String str2 = o5.f7603b;
            sbM.append(str);
            String str3 = o5.f7602a;
            if (str3 != null) {
                sbM.append(str3);
                sbM.append('=');
            }
            if (str2 == null || !str2.getClass().isArray()) {
                sbM.append((Object) str2);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{str2});
                sbM.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            o5 = o5.f7604c;
            str = ", ";
        }
        sbM.append(AbstractJsonLexerKt.END_OBJ);
        return sbM.toString();
    }
}
