package androidx.compose.ui.node;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.facebook.common.callercontext.ContextChain;
import kotlin.Metadata;

/* JADX INFO: compiled from: MyersDiff.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0012\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0002\u001a \u0010\u000b\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0000\u001aO\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aW\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001aW\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001b\u001a\r\u0010\u001d\u001a\u00020\u0003*\u00020\rH\u0082\b\u001a8\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0016H\u0000\u001a\u001c\u0010%\u001a\u00020\b*\u00020\u00162\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0002¨\u0006("}, d2 = {"calculateDiff", "Landroidx/compose/ui/node/IntStack;", "oldSize", "", "newSize", "cb", "Landroidx/compose/ui/node/DiffCallback;", "applyDiff", "", "diagonals", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "executeDiff", "midPoint", "", "oldStart", "oldEnd", "newStart", "newEnd", "forward", "Landroidx/compose/ui/node/CenteredArray;", "backward", "snake", "", "midPoint-q5eDKzI", "(IIIILandroidx/compose/ui/node/DiffCallback;[I[I[I)Z", "d", "forward-4l5_RBY", "(IIIILandroidx/compose/ui/node/DiffCallback;[I[II[I)Z", "backward-4l5_RBY", "toInt", "fillSnake", "startX", "startY", "endX", "endY", "reverse", "data", "swap", ContextChain.TAG_INFRA, "j", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MyersDiffKt {
    private static final void applyDiff(IntStack intStack, DiffCallback diffCallback) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < intStack.getLastIndex()) {
            int i5 = i2 + 2;
            int i6 = intStack.get(i2) - intStack.get(i5);
            int i7 = intStack.get(i2 + 1) - intStack.get(i5);
            int i8 = intStack.get(i5);
            i2 += 3;
            while (i3 < i6) {
                diffCallback.remove(i4, i3);
                i3++;
            }
            while (i4 < i7) {
                diffCallback.insert(i4);
                i4++;
            }
            while (true) {
                int i9 = i8 - 1;
                if (i8 > 0) {
                    diffCallback.same(i3, i4);
                    i3++;
                    i4++;
                    i8 = i9;
                }
            }
        }
    }

    /* JADX INFO: renamed from: backward-4l5_RBY, reason: not valid java name */
    private static final boolean m8355backward4l5_RBY(int i2, int i3, int i4, int i5, DiffCallback diffCallback, int[] iArr, int[] iArr2, int i6, int[] iArr3) {
        int iM8240getimpl;
        int i7;
        int i8;
        int i9 = (i3 - i2) - (i5 - i4);
        boolean z2 = (i9 & 1) == 0;
        int i10 = -i6;
        for (int i11 = i10; i11 <= i6; i11 += 2) {
            if (i11 == i10 || (i11 != i6 && CenteredArray.m8240getimpl(iArr2, i11 + 1) < CenteredArray.m8240getimpl(iArr2, i11 - 1))) {
                iM8240getimpl = CenteredArray.m8240getimpl(iArr2, i11 + 1);
                i7 = iM8240getimpl;
            } else {
                iM8240getimpl = CenteredArray.m8240getimpl(iArr2, i11 - 1);
                i7 = iM8240getimpl - 1;
            }
            int i12 = i5 - ((i3 - i7) - i11);
            int i13 = ((i6 != 0 ? 1 : 0) & (i7 == iM8240getimpl ? 1 : 0)) + i12;
            while (true) {
                if (i7 <= i2 || i12 <= i4) {
                    break;
                }
                if (!diffCallback.areItemsTheSame(i7 - 1, i12 - 1)) {
                    break;
                }
                i7--;
                i12--;
            }
            CenteredArray.m8243setimpl(iArr2, i11, i7);
            if (z2 && (i8 = i9 - i11) >= i10 && i8 <= i6) {
                if (CenteredArray.m8240getimpl(iArr, i8) >= i7) {
                    fillSnake(i7, i12, iM8240getimpl, i13, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    private static final IntStack calculateDiff(int i2, int i3, DiffCallback diffCallback) {
        char c2 = 1;
        int i4 = ((i2 + i3) + 1) / 2;
        IntStack intStack = new IntStack(i4 * 3);
        IntStack intStack2 = new IntStack(i4 * 4);
        intStack2.pushRange(0, i2, 0, i3);
        int i5 = (i4 * 2) + 1;
        int[] iArrM8237constructorimpl = CenteredArray.m8237constructorimpl(new int[i5]);
        int[] iArrM8237constructorimpl2 = CenteredArray.m8237constructorimpl(new int[i5]);
        int[] iArrM8470constructorimpl = Snake.m8470constructorimpl(new int[5]);
        while (intStack2.isNotEmpty()) {
            int iPop = intStack2.pop();
            int iPop2 = intStack2.pop();
            int iPop3 = intStack2.pop();
            int iPop4 = intStack2.pop();
            iArrM8470constructorimpl = iArrM8470constructorimpl;
            if (m8357midPointq5eDKzI(iPop4, iPop3, iPop2, iPop, diffCallback, iArrM8237constructorimpl, iArrM8237constructorimpl2, iArrM8470constructorimpl)) {
                char c3 = c2;
                if (Math.min(iArrM8470constructorimpl[2] - iArrM8470constructorimpl[0], iArrM8470constructorimpl[3] - iArrM8470constructorimpl[c2]) > 0) {
                    Snake.m8468addDiagonalToStackimpl(iArrM8470constructorimpl, intStack);
                }
                intStack2.pushRange(iPop4, iArrM8470constructorimpl[0], iPop2, iArrM8470constructorimpl[c3]);
                intStack2.pushRange(iArrM8470constructorimpl[2], iPop3, iArrM8470constructorimpl[3], iPop);
                c2 = c3;
            }
        }
        intStack.sortDiagonals();
        intStack.pushDiagonal(i2, i3, 0);
        return intStack;
    }

    public static final void executeDiff(int i2, int i3, DiffCallback diffCallback) {
        applyDiff(calculateDiff(i2, i3, diffCallback), diffCallback);
    }

    public static final void fillSnake(int i2, int i3, int i4, int i5, boolean z2, int[] iArr) {
        if (iArr.length < 5) {
            return;
        }
        iArr[0] = i2;
        iArr[1] = i3;
        iArr[2] = i4;
        iArr[3] = i5;
        iArr[4] = z2 ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: forward-4l5_RBY, reason: not valid java name */
    private static final boolean m8356forward4l5_RBY(int i2, int i3, int i4, int i5, DiffCallback diffCallback, int[] iArr, int[] iArr2, int i6, int[] iArr3) {
        int iM8240getimpl;
        int i7;
        boolean z2;
        int i8 = (i3 - i2) - (i5 - i4);
        boolean z3 = true;
        boolean z4 = (Math.abs(i8) & 1) == 1;
        int i9 = -i6;
        int i10 = i9;
        while (i10 <= i6) {
            if (i10 == i9 || (i10 != i6 && CenteredArray.m8240getimpl(iArr, i10 + 1) > CenteredArray.m8240getimpl(iArr, i10 - 1))) {
                iM8240getimpl = CenteredArray.m8240getimpl(iArr, i10 + 1);
                i7 = iM8240getimpl;
            } else {
                iM8240getimpl = CenteredArray.m8240getimpl(iArr, i10 - 1);
                i7 = iM8240getimpl + 1;
            }
            int i11 = ((i7 - i2) + i4) - i10;
            int i12 = i11 - ((i6 != 0 ? z3 : 0) & (i7 == iM8240getimpl ? z3 : 0));
            while (true) {
                if (i7 < i3 && i11 < i5) {
                    if (!diffCallback.areItemsTheSame(i7, i11)) {
                        break;
                    }
                    i7++;
                    i11++;
                } else {
                    break;
                }
            }
            CenteredArray.m8243setimpl(iArr, i10, i7);
            if (z4) {
                int i13 = i8 - i10;
                z2 = z3;
                if (i13 >= i9 + 1 && i13 <= i6 - 1) {
                    if (CenteredArray.m8240getimpl(iArr2, i13) <= i7) {
                        fillSnake(iM8240getimpl, i12, i7, i11, false, iArr3);
                        return z2;
                    }
                }
                i10 += 2;
                z3 = z2;
            } else {
                z2 = z3;
            }
            i10 += 2;
            z3 = z2;
        }
        return false;
    }

    /* JADX INFO: renamed from: midPoint-q5eDKzI, reason: not valid java name */
    private static final boolean m8357midPointq5eDKzI(int i2, int i3, int i4, int i5, DiffCallback diffCallback, int[] iArr, int[] iArr2, int[] iArr3) {
        int i6 = i3 - i2;
        int i7 = i5 - i4;
        if (i6 >= 1 && i7 >= 1) {
            int i8 = ((i6 + i7) + 1) / 2;
            int[] iArr4 = iArr;
            CenteredArray.m8243setimpl(iArr4, 1, i2);
            int[] iArr5 = iArr2;
            CenteredArray.m8243setimpl(iArr5, 1, i3);
            int i9 = 0;
            while (i9 < i8) {
                if (m8356forward4l5_RBY(i2, i3, i4, i5, diffCallback, iArr4, iArr5, i9, iArr3) || m8355backward4l5_RBY(i2, i3, i4, i5, diffCallback, iArr, iArr2, i9, iArr3)) {
                    return true;
                }
                i9++;
                iArr4 = iArr;
                iArr5 = iArr2;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void swap(int[] iArr, int i2, int i3) {
        int i4 = iArr[i2];
        iArr[i2] = iArr[i3];
        iArr[i3] = i4;
    }

    private static final int toInt(boolean z2) {
        return z2 ? 1 : 0;
    }
}
