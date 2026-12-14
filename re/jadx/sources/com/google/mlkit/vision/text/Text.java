package com.google.mlkit.vision.text;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzuz;
import com.google.android.gms.internal.mlkit_vision_text_common.zzvb;
import com.google.android.gms.internal.mlkit_vision_text_common.zzvd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzvf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzvj;
import com.google.mlkit.vision.common.internal.CommonConvertUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes15.dex */
public final class Text {
    public final ArrayList zza;
    public final String zzb;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
    public static class Element extends TextBase {

        @GuardedBy("this")
        public final List zza;

        public Element(@NonNull zzvb zzvbVar, @Nullable final Matrix matrix) {
            super(zzvbVar.zza, zzvbVar.zzb, zzvbVar.zzc, zzvbVar.zzd, matrix);
            List list = zzvbVar.zzg;
            this.zza = zzbu.zza(list == null ? new ArrayList() : list, new zzu() { // from class: com.google.mlkit.vision.text.zzb
                @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzu
                public final Object zza(Object obj) {
                    zzvj zzvjVar = (zzvj) obj;
                    return new Text.Symbol(zzvjVar.zza, zzvjVar.zzb, zzvjVar.zzc, "", matrix);
                }
            });
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
    public static class Line extends TextBase {

        @GuardedBy("this")
        public final List zza;

        public Line(@NonNull zzvd zzvdVar, @Nullable Matrix matrix) {
            super(zzvdVar.zza, zzvdVar.zzb, zzvdVar.zzc, zzvdVar.zzd, matrix);
            this.zza = zzbu.zza(zzvdVar.zze, new com.google.android.gms.tasks.zza(matrix));
        }

        public Line(@NonNull String str, @NonNull Rect rect, @NonNull List list, @NonNull String str2, @Nullable Matrix matrix, @NonNull List list2) {
            super(str, rect, list, str2, matrix);
            this.zza = list2;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
    public static class Symbol extends TextBase {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
    public static class TextBase {
        public final String zza;
        public final String zzd;

        public TextBase(String str, Rect rect, List list, String str2, @Nullable Matrix matrix) {
            this.zza = str;
            Rect rect2 = new Rect(rect);
            if (matrix != null) {
                CommonConvertUtils.transformRect(rect2, matrix);
            }
            Point[] pointArr = new Point[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                pointArr[i2] = new Point((Point) list.get(i2));
            }
            if (matrix != null) {
                CommonConvertUtils.transformPointArray(pointArr, matrix);
            }
            this.zzd = str2;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
    public static class TextBlock extends TextBase {

        @GuardedBy("this")
        public final List zza;

        public TextBlock(@NonNull zzuz zzuzVar, @Nullable final Matrix matrix) {
            super(zzuzVar.zza, zzuzVar.zzb, zzuzVar.zzc, zzuzVar.zzd, matrix);
            this.zza = zzbu.zza(zzuzVar.zze, new zzu() { // from class: com.google.mlkit.vision.text.zzd
                @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzu
                public final Object zza(Object obj) {
                    zzvd zzvdVar = (zzvd) obj;
                    float f2 = zzvdVar.zzf;
                    return new Text.Line(zzvdVar, matrix);
                }
            });
        }

        public TextBlock(@NonNull String str, @NonNull Rect rect, @NonNull List list, @NonNull String str2, @Nullable Matrix matrix, @NonNull List list2) {
            super(str, rect, list, str2, matrix);
            this.zza = list2;
        }
    }

    public Text(@NonNull zzvf zzvfVar, @Nullable Matrix matrix) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        this.zzb = zzvfVar.zza;
        arrayList.addAll(zzbu.zza(zzvfVar.zzb, new zza(matrix)));
    }

    public Text(@NonNull String str, @NonNull zzbk zzbkVar) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        arrayList.addAll(zzbkVar);
        this.zzb = str;
    }
}
