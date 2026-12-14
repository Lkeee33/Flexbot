package kotlin.text;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: CharJVM.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u000e\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\b\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\t\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\n\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u000b\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\f\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\r\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u000e\u001a\u00020\u0006*\u00020\u0002H\u0086\u0080\u0004\u001a\u000e\u0010\u000f\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u0010\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u0011\u001a\u00020\u0002*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u0012\u001a\u00020\u0002*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u0013\u001a\u00020\u0014*\u00020\u0002H\u0087\u0088\u0004\u001a\u0016\u0010\u0013\u001a\u00020\u0014*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0087\u0080\u0004\u001a\u000e\u0010\u0017\u001a\u00020\u0002*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u0018\u001a\u00020\u0002*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u0019\u001a\u00020\u0014*\u00020\u0002H\u0087\u0088\u0004\u001a\u0016\u0010\u0019\u001a\u00020\u0014*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0087\u0080\u0004\u001a\u000e\u0010\u001a\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u001b\u001a\u00020\u0002*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010\u001c\u001a\u00020\u0002*\u00020\u0002H\u0087\u0088\u0004\u001a\u0016\u0010\u001d\u001a\u00020\u0014*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0087\u0080\u0004\u001a\u000e\u0010\"\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u000e\u0010#\u001a\u00020\u0006*\u00020\u0002H\u0087\u0088\u0004\u001a\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00022\u0006\u0010'\u001a\u00020%H\u0080\u0080\u0004\u001a\u0012\u0010(\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0081\u0080\b\"\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0086\u0084\b¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0019\u0010\u001e\u001a\u00020\u001f*\u00020\u00028FX\u0086\u0084\b¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006)"}, d2 = {"category", "Lkotlin/text/CharCategory;", "", "getCategory", "(C)Lkotlin/text/CharCategory;", "isDefined", "", "isLetter", "isLetterOrDigit", "isDigit", "isIdentifierIgnorable", "isISOControl", "isJavaIdentifierPart", "isJavaIdentifierStart", "isWhitespace", "isUpperCase", "isLowerCase", "toUpperCase", "uppercaseChar", "uppercase", "", "locale", "Ljava/util/Locale;", "toLowerCase", "lowercaseChar", "lowercase", "isTitleCase", "toTitleCase", "titlecaseChar", "titlecase", "directionality", "Lkotlin/text/CharDirectionality;", "getDirectionality", "(C)Lkotlin/text/CharDirectionality;", "isHighSurrogate", "isLowSurrogate", "digitOf", "", "char", "radix", "checkRadix", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/text/CharsKt")
public class CharsKt__CharJVMKt {
    public static int checkRadix(int i2) {
        if (2 <= i2 && i2 < 37) {
            return i2;
        }
        StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "radix ", " was not in valid range ");
        sbM.append(new IntRange(2, 36, 1));
        throw new IllegalArgumentException(sbM.toString());
    }

    public static final int digitOf(char c2, int i2) {
        return Character.digit((int) c2, i2);
    }

    public static final CharCategory getCategory(char c2) {
        CharCategory.Companion companion = CharCategory.INSTANCE;
        int type = Character.getType(c2);
        companion.getClass();
        if (type >= 0 && type < 17) {
            return CharCategory.getEntries().get(type);
        }
        if (18 > type || type >= 31) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(type, "Category #", " is not defined."));
        }
        return CharCategory.getEntries().get(type - 1);
    }

    public static final CharDirectionality getDirectionality(char c2) {
        CharDirectionality.Companion companion = CharDirectionality.INSTANCE;
        byte directionality = Character.getDirectionality(c2);
        companion.getClass();
        CharDirectionality charDirectionality = (CharDirectionality) ((Map) CharDirectionality.directionalityMap$delegate.getValue()).get(Integer.valueOf(directionality));
        if (charDirectionality != null) {
            return charDirectionality;
        }
        throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(directionality, "Directionality #", " is not defined."));
    }

    private static final boolean isDefined(char c2) {
        return Character.isDefined(c2);
    }

    private static final boolean isDigit(char c2) {
        return Character.isDigit(c2);
    }

    private static final boolean isHighSurrogate(char c2) {
        return Character.isHighSurrogate(c2);
    }

    private static final boolean isISOControl(char c2) {
        return Character.isISOControl(c2);
    }

    private static final boolean isIdentifierIgnorable(char c2) {
        return Character.isIdentifierIgnorable(c2);
    }

    private static final boolean isJavaIdentifierPart(char c2) {
        return Character.isJavaIdentifierPart(c2);
    }

    private static final boolean isJavaIdentifierStart(char c2) {
        return Character.isJavaIdentifierStart(c2);
    }

    private static final boolean isLetter(char c2) {
        return Character.isLetter(c2);
    }

    private static final boolean isLetterOrDigit(char c2) {
        return Character.isLetterOrDigit(c2);
    }

    private static final boolean isLowSurrogate(char c2) {
        return Character.isLowSurrogate(c2);
    }

    private static final boolean isLowerCase(char c2) {
        return Character.isLowerCase(c2);
    }

    private static final boolean isTitleCase(char c2) {
        return Character.isTitleCase(c2);
    }

    private static final boolean isUpperCase(char c2) {
        return Character.isUpperCase(c2);
    }

    public static boolean isWhitespace(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    private static final String lowercase(char c2) {
        String strValueOf = String.valueOf(c2);
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static String lowercase(char c2, Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String strValueOf = String.valueOf(c2);
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private static final char lowercaseChar(char c2) {
        return Character.toLowerCase(c2);
    }

    public static String titlecase(char c2, Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String strUppercase = uppercase(c2, locale);
        if (strUppercase.length() <= 1) {
            String strValueOf = String.valueOf(c2);
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            if (GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(strValueOf, Locale.ROOT, "toUpperCase(...)", strUppercase)) {
                return String.valueOf(Character.toTitleCase(c2));
            }
        } else if (c2 != 329) {
            char cCharAt = strUppercase.charAt(0);
            Intrinsics.checkNotNull(strUppercase, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strUppercase.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Intrinsics.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return cCharAt + lowerCase;
        }
        return strUppercase;
    }

    private static final char titlecaseChar(char c2) {
        return Character.toTitleCase(c2);
    }

    @Deprecated
    private static final char toLowerCase(char c2) {
        return Character.toLowerCase(c2);
    }

    @Deprecated
    private static final char toTitleCase(char c2) {
        return Character.toTitleCase(c2);
    }

    @Deprecated
    private static final char toUpperCase(char c2) {
        return Character.toUpperCase(c2);
    }

    private static final String uppercase(char c2) {
        String strValueOf = String.valueOf(c2);
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static final String uppercase(char c2, Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String strValueOf = String.valueOf(c2);
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    private static final char uppercaseChar(char c2) {
        return Character.toUpperCase(c2);
    }
}
