package com.google.android.gms.internal.time;

import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzdb extends zzdq {
    @Override // com.google.android.gms.internal.time.zzdq
    public final void zza(Iterator it, zzem zzemVar) {
        if (it.hasNext()) {
            Object next = it.next();
            boolean zHasNext = it.hasNext();
            String str = this.zza;
            if (!zHasNext) {
                zzemVar.zza(next, str);
                return;
            }
            StringBuilder sb = new StringBuilder("[");
            sb.append(next);
            do {
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append(it.next());
            } while (it.hasNext());
            sb.append(AbstractJsonLexerKt.END_LIST);
            zzemVar.zza(sb.toString(), str);
        }
    }
}
