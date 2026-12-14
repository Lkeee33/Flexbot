package androidx.compose.foundation.style;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.geo.mapsv2.metrics.MapsClientInterceptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: Style.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\u0004\u001a\u0018\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007\u001a \u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0007\u001a!\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\b\"\u00020\u0001H\u0007¢\u0006\u0002\u0010\t\u001a2\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082\b¢\u0006\u0002\u0010\u000f\u001a2\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082\b¢\u0006\u0002\u0010\u0012\u001a2\u0010\u0013\u001a\u0002H\f\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082\b¢\u0006\u0002\u0010\u0014\u001a2\u0010\u0015\u001a\u00020\u0016\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u00160\u000eH\u0082\b¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"then", "Landroidx/compose/foundation/style/Style;", "other", MapsClientInterceptor.RESOURCE_STYLE, "style1", "style2", "style3", "styles", "", "([Landroidx/compose/foundation/style/Style;)Landroidx/compose/foundation/style/Style;", "fastAny", "", ExifInterface.GPS_DIRECTION_TRUE, "predicate", "Lkotlin/Function1;", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "fastCount", "", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "fastFirst", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "fastForEach", "", "block", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StyleKt {
    @ExperimentalFoundationStyleApi
    public static final Style Style(Style style, Style style2) {
        Style.Companion companion = Style.INSTANCE;
        if (style == companion) {
            return style2;
        }
        if (style2 == companion) {
            return style;
        }
        boolean z2 = style instanceof CombinedStyle;
        if (z2 && (style2 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder.addSpread(((CombinedStyle) style2).getStyles());
            ArrayList<Object> arrayList = spreadBuilder.list;
            return Style((Style[]) arrayList.toArray(new Style[arrayList.size()]));
        }
        if (z2) {
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
            spreadBuilder2.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder2.add(style2);
            ArrayList<Object> arrayList2 = spreadBuilder2.list;
            return Style((Style[]) arrayList2.toArray(new Style[arrayList2.size()]));
        }
        if (!(style2 instanceof CombinedStyle)) {
            return new CombinedStyle(style, style2);
        }
        SpreadBuilder spreadBuilder3 = new SpreadBuilder(2);
        spreadBuilder3.add(style);
        spreadBuilder3.addSpread(((CombinedStyle) style2).getStyles());
        ArrayList<Object> arrayList3 = spreadBuilder3.list;
        return Style((Style[]) arrayList3.toArray(new Style[arrayList3.size()]));
    }

    @ExperimentalFoundationStyleApi
    public static final Style Style(Style style, Style style2, Style style3) {
        Style.Companion companion = Style.INSTANCE;
        if (style == companion) {
            return Style(style2, style3);
        }
        if (style2 == companion) {
            return Style(style, style3);
        }
        if (style3 == companion) {
            return Style(style, style2);
        }
        boolean z2 = style instanceof CombinedStyle;
        if (z2 && (style2 instanceof CombinedStyle) && (style3 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder.addSpread(((CombinedStyle) style2).getStyles());
            spreadBuilder.addSpread(((CombinedStyle) style3).getStyles());
            ArrayList<Object> arrayList = spreadBuilder.list;
            return Style((Style[]) arrayList.toArray(new Style[arrayList.size()]));
        }
        if (z2 && (style2 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(3);
            spreadBuilder2.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder2.addSpread(((CombinedStyle) style2).getStyles());
            spreadBuilder2.add(style3);
            ArrayList<Object> arrayList2 = spreadBuilder2.list;
            return Style((Style[]) arrayList2.toArray(new Style[arrayList2.size()]));
        }
        if (z2 && (style3 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder3 = new SpreadBuilder(3);
            spreadBuilder3.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder3.add(style2);
            spreadBuilder3.addSpread(((CombinedStyle) style3).getStyles());
            ArrayList<Object> arrayList3 = spreadBuilder3.list;
            return Style((Style[]) arrayList3.toArray(new Style[arrayList3.size()]));
        }
        boolean z3 = style2 instanceof CombinedStyle;
        if (z3 && (style3 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder4 = new SpreadBuilder(3);
            spreadBuilder4.add(style);
            spreadBuilder4.addSpread(((CombinedStyle) style2).getStyles());
            spreadBuilder4.addSpread(((CombinedStyle) style3).getStyles());
            ArrayList<Object> arrayList4 = spreadBuilder4.list;
            return Style((Style[]) arrayList4.toArray(new Style[arrayList4.size()]));
        }
        if (z2) {
            SpreadBuilder spreadBuilder5 = new SpreadBuilder(3);
            spreadBuilder5.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder5.add(style2);
            spreadBuilder5.add(style3);
            ArrayList<Object> arrayList5 = spreadBuilder5.list;
            return Style((Style[]) arrayList5.toArray(new Style[arrayList5.size()]));
        }
        if (z3) {
            SpreadBuilder spreadBuilder6 = new SpreadBuilder(3);
            spreadBuilder6.add(style);
            spreadBuilder6.addSpread(((CombinedStyle) style2).getStyles());
            spreadBuilder6.add(style3);
            ArrayList<Object> arrayList6 = spreadBuilder6.list;
            return Style((Style[]) arrayList6.toArray(new Style[arrayList6.size()]));
        }
        if (!(style3 instanceof CombinedStyle)) {
            return Style(style, style2, style3);
        }
        SpreadBuilder spreadBuilder7 = new SpreadBuilder(3);
        spreadBuilder7.add(style);
        spreadBuilder7.add(style2);
        spreadBuilder7.addSpread(((CombinedStyle) style3).getStyles());
        ArrayList<Object> arrayList7 = spreadBuilder7.list;
        return Style((Style[]) arrayList7.toArray(new Style[arrayList7.size()]));
    }

    @ExperimentalFoundationStyleApi
    public static final Style Style(Style... styleArr) {
        int i2 = 0;
        for (Style style : styleArr) {
            if (style == Style.INSTANCE) {
                int i3 = 0;
                for (Style style2 : styleArr) {
                    if (style2 != Style.INSTANCE) {
                        i3++;
                    }
                }
                if (i3 == 0) {
                    return Style.INSTANCE;
                }
                if (i3 == 1) {
                    int length = styleArr.length;
                    while (i2 < length) {
                        Style style3 = styleArr[i2];
                        if (style3 != Style.INSTANCE) {
                            return style3;
                        }
                        i2++;
                    }
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
                Style[] styleArr2 = new Style[i3];
                int length2 = styleArr.length;
                int i4 = 0;
                while (i2 < length2) {
                    Style style4 = styleArr[i2];
                    if (style4 != Style.INSTANCE) {
                        styleArr2[i4] = style4;
                        i4++;
                    }
                    i2++;
                }
                return new CombinedStyle((Style[]) Arrays.copyOf(styleArr2, i3));
            }
        }
        return new CombinedStyle((Style[]) Arrays.copyOf(styleArr, styleArr.length));
    }

    private static final <T> boolean fastAny(T[] tArr, Function1<? super T, Boolean> function1) {
        for (T t2 : tArr) {
            if (function1.invoke(t2).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private static final <T> int fastCount(T[] tArr, Function1<? super T, Boolean> function1) {
        int i2 = 0;
        for (T t2 : tArr) {
            if (function1.invoke(t2).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    private static final <T> T fastFirst(T[] tArr, Function1<? super T, Boolean> function1) {
        for (T t2 : tArr) {
            if (function1.invoke(t2).booleanValue()) {
                return t2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final <T> void fastForEach(T[] tArr, Function1<? super T, Unit> function1) {
        for (T t2 : tArr) {
            function1.invoke(t2);
        }
    }

    @ExperimentalFoundationStyleApi
    public static final Style then(Style style, Style style2) {
        return Style(style, style2);
    }
}
