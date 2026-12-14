package com.google.android.flexbox;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import androidx.core.view.MarginLayoutParamsCompat;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes5.dex */
public final class FlexboxHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int INITIAL_CAPACITY = 10;
    private static final long MEASURE_SPEC_WIDTH_MASK = 4294967295L;
    public boolean[] mChildrenFrozen;
    public final FlexContainer mFlexContainer;

    @Nullable
    public int[] mIndexToFlexLine;

    @Nullable
    public long[] mMeasureSpecCache;

    @Nullable
    public long[] mMeasuredSizeCache;

    public static class FlexLinesResult {
        public int mChildState;
        public List<FlexLine> mFlexLines;
    }

    public static class Order implements Comparable<Order> {
        public int index;
        public int order;

        private Order() {
        }

        public /* synthetic */ Order(int i2) {
            this();
        }

        @Override // java.lang.Comparable
        public final int compareTo(@NonNull Order order) {
            Order order2 = order;
            int i2 = this.order;
            int i3 = order2.order;
            return i2 != i3 ? i2 - i3 : this.index - order2.index;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Order{order=");
            sb.append(this.order);
            sb.append(", index=");
            return SieveCache$$ExternalSyntheticOutline0.m(sb, this.index, AbstractJsonLexerKt.END_OBJ);
        }
    }

    public FlexboxHelper(FlexContainer flexContainer) {
        this.mFlexContainer = flexContainer;
    }

    public static ArrayList constructFlexLinesForAlignContentCenter(int i2, int i3, List list) {
        int i4 = (i2 - i3) / 2;
        ArrayList arrayList = new ArrayList();
        FlexLine flexLine = new FlexLine();
        flexLine.mCrossSize = i4;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 == 0) {
                arrayList.add(flexLine);
            }
            arrayList.add((FlexLine) list.get(i5));
            if (i5 == list.size() - 1) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    public static int[] sortOrdersIntoReorderedIndices(int i2, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i2];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Order order = (Order) it.next();
            int i4 = order.index;
            iArr[i3] = i4;
            sparseIntArray.append(i4, order.order);
            i3++;
        }
        return iArr;
    }

    public final void addFlexLine(List<FlexLine> list, FlexLine flexLine, int i2, int i3) {
        flexLine.mSumCrossSizeBefore = i3;
        this.mFlexContainer.onNewFlexLineAdded(flexLine);
        flexLine.mLastIndex = i2;
        list.add(flexLine);
    }

    public final void calculateFlexLines(FlexLinesResult flexLinesResult, int i2, int i3, int i4, int i5, int i6, @Nullable List<FlexLine> list) {
        int childHeightMeasureSpec;
        int i7;
        int maxLine;
        int i8;
        boolean z2;
        int i9 = i2;
        FlexContainer flexContainer = this.mFlexContainer;
        boolean zIsMainAxisDirectionHorizontal = flexContainer.isMainAxisDirectionHorizontal();
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        List<FlexLine> arrayList = list == null ? new ArrayList<>() : list;
        flexLinesResult.mFlexLines = arrayList;
        boolean z3 = i6 == -1;
        int paddingStart = zIsMainAxisDirectionHorizontal ? flexContainer.getPaddingStart() : flexContainer.getPaddingTop();
        int paddingEnd = zIsMainAxisDirectionHorizontal ? flexContainer.getPaddingEnd() : flexContainer.getPaddingBottom();
        int paddingTop = zIsMainAxisDirectionHorizontal ? flexContainer.getPaddingTop() : flexContainer.getPaddingStart();
        int paddingBottom = zIsMainAxisDirectionHorizontal ? flexContainer.getPaddingBottom() : flexContainer.getPaddingEnd();
        FlexLine flexLine = new FlexLine();
        int i10 = i5;
        int i11 = 1;
        flexLine.mFirstIndex = i10;
        int i12 = paddingStart + paddingEnd;
        flexLine.mMainSize = i12;
        int flexItemCount = flexContainer.getFlexItemCount();
        boolean z4 = z3;
        int i13 = Integer.MIN_VALUE;
        int iCombineMeasuredStates = 0;
        int i14 = 0;
        int i15 = 0;
        while (i10 < flexItemCount) {
            int i16 = flexItemCount;
            View reorderedFlexItemAt = flexContainer.getReorderedFlexItemAt(i10);
            if (reorderedFlexItemAt != null) {
                if (reorderedFlexItemAt.getVisibility() == 8) {
                    flexLine.mGoneItemCount++;
                    flexLine.mItemCount++;
                    if (i10 == i16 - 1 && flexLine.getItemCountNotGone() != 0) {
                        addFlexLine(arrayList, flexLine, i10, i14);
                    }
                } else {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    if (flexItem.getAlignSelf() == 4) {
                        flexLine.mIndicesAlignSelfStretch.add(Integer.valueOf(i10));
                    }
                    int width = zIsMainAxisDirectionHorizontal ? flexItem.getWidth() : flexItem.getHeight();
                    if (flexItem.getFlexBasisPercent() != -1.0f && mode == 1073741824) {
                        width = Math.round(size * flexItem.getFlexBasisPercent());
                    }
                    if (zIsMainAxisDirectionHorizontal) {
                        childHeightMeasureSpec = flexContainer.getChildWidthMeasureSpec(i9, flexItem.getMarginLeft() + i12 + flexItem.getMarginRight(), width);
                        int childHeightMeasureSpec2 = flexContainer.getChildHeightMeasureSpec(i3, paddingTop + paddingBottom + flexItem.getMarginTop() + flexItem.getMarginBottom() + i14, flexItem.getHeight());
                        reorderedFlexItemAt.measure(childHeightMeasureSpec, childHeightMeasureSpec2);
                        updateMeasureCache(reorderedFlexItemAt, i10, childHeightMeasureSpec, childHeightMeasureSpec2);
                    } else {
                        int childWidthMeasureSpec = flexContainer.getChildWidthMeasureSpec(i3, paddingTop + paddingBottom + flexItem.getMarginLeft() + flexItem.getMarginRight() + i14, flexItem.getWidth());
                        childHeightMeasureSpec = flexContainer.getChildHeightMeasureSpec(i9, flexItem.getMarginTop() + i12 + flexItem.getMarginBottom(), width);
                        reorderedFlexItemAt.measure(childWidthMeasureSpec, childHeightMeasureSpec);
                        updateMeasureCache(reorderedFlexItemAt, i10, childWidthMeasureSpec, childHeightMeasureSpec);
                    }
                    flexContainer.updateViewCache(i10, reorderedFlexItemAt);
                    checkSizeConstraints(i10, reorderedFlexItemAt);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, reorderedFlexItemAt.getMeasuredState());
                    int i17 = flexLine.mMainSize;
                    int measuredWidth = (zIsMainAxisDirectionHorizontal ? reorderedFlexItemAt.getMeasuredWidth() : reorderedFlexItemAt.getMeasuredHeight()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginLeft() : flexItem.getMarginTop()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginRight() : flexItem.getMarginBottom());
                    int size2 = arrayList.size();
                    if (flexContainer.getFlexWrap() != 0) {
                        if (!flexItem.isWrapBefore()) {
                            if (mode != 0 && ((maxLine = flexContainer.getMaxLine()) == -1 || maxLine > size2 + 1)) {
                                int decorationLengthMainAxis = flexContainer.getDecorationLengthMainAxis(reorderedFlexItemAt, i10, i15);
                                if (decorationLengthMainAxis > 0) {
                                    measuredWidth += decorationLengthMainAxis;
                                }
                                if (size < i17 + measuredWidth) {
                                }
                            }
                            flexLine.mItemCount += i11;
                            i15++;
                            i7 = i13;
                        }
                        if (flexLine.getItemCountNotGone() > 0) {
                            addFlexLine(arrayList, flexLine, i10 > 0 ? i10 - 1 : 0, i14);
                            i14 += flexLine.mCrossSize;
                        }
                        if (zIsMainAxisDirectionHorizontal) {
                            if (flexItem.getHeight() == -1) {
                                reorderedFlexItemAt.measure(childHeightMeasureSpec, flexContainer.getChildHeightMeasureSpec(i3, flexContainer.getPaddingBottom() + flexContainer.getPaddingTop() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i14, flexItem.getHeight()));
                                checkSizeConstraints(i10, reorderedFlexItemAt);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            reorderedFlexItemAt.measure(flexContainer.getChildWidthMeasureSpec(i3, flexContainer.getPaddingRight() + flexContainer.getPaddingLeft() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i14, flexItem.getWidth()), childHeightMeasureSpec);
                            checkSizeConstraints(i10, reorderedFlexItemAt);
                        }
                        flexLine = new FlexLine();
                        flexLine.mItemCount = i11;
                        flexLine.mMainSize = i12;
                        flexLine.mFirstIndex = i10;
                        i7 = Integer.MIN_VALUE;
                        i15 = 0;
                    } else {
                        flexLine.mItemCount += i11;
                        i15++;
                        i7 = i13;
                    }
                    int[] iArr = this.mIndexToFlexLine;
                    if (iArr != null) {
                        iArr[i10] = arrayList.size();
                    }
                    flexLine.mMainSize = (zIsMainAxisDirectionHorizontal ? reorderedFlexItemAt.getMeasuredWidth() : reorderedFlexItemAt.getMeasuredHeight()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginLeft() : flexItem.getMarginTop()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginRight() : flexItem.getMarginBottom()) + flexLine.mMainSize;
                    flexLine.mTotalFlexGrow += flexItem.getFlexGrow();
                    flexLine.mTotalFlexShrink += flexItem.getFlexShrink();
                    flexContainer.onNewFlexItemAdded(reorderedFlexItemAt, i10, i15, flexLine);
                    int iMax = Math.max(i7, flexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt) + (zIsMainAxisDirectionHorizontal ? reorderedFlexItemAt.getMeasuredHeight() : reorderedFlexItemAt.getMeasuredWidth()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginTop() : flexItem.getMarginLeft()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginBottom() : flexItem.getMarginRight()));
                    flexLine.mCrossSize = Math.max(flexLine.mCrossSize, iMax);
                    if (zIsMainAxisDirectionHorizontal) {
                        if (flexContainer.getFlexWrap() != 2) {
                            flexLine.mMaxBaseline = Math.max(flexLine.mMaxBaseline, reorderedFlexItemAt.getBaseline() + flexItem.getMarginTop());
                        } else {
                            flexLine.mMaxBaseline = Math.max(flexLine.mMaxBaseline, (reorderedFlexItemAt.getMeasuredHeight() - reorderedFlexItemAt.getBaseline()) + flexItem.getMarginBottom());
                        }
                    }
                    if (i10 == i16 - 1 && flexLine.getItemCountNotGone() != 0) {
                        addFlexLine(arrayList, flexLine, i10, i14);
                        i14 += flexLine.mCrossSize;
                    }
                    if (i6 != -1 && arrayList.size() > 0) {
                        i8 = 1;
                        if (((FlexLine) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, arrayList)).mLastIndex >= i6 && i10 >= i6 && !z4) {
                            i14 = -flexLine.mCrossSize;
                            z2 = true;
                        }
                        if (i14 <= i4 && z2) {
                            break;
                        } else {
                            i13 = iMax;
                        }
                    } else {
                        i8 = 1;
                    }
                    z2 = z4;
                    if (i14 <= i4) {
                    }
                    i13 = iMax;
                }
                i10++;
                i9 = i2;
                i11 = i8;
                z4 = z2;
                flexItemCount = i16;
                mode = mode;
            } else if (i10 == i16 - 1 && flexLine.getItemCountNotGone() != 0) {
                addFlexLine(arrayList, flexLine, i10, i14);
            }
            z2 = z4;
            mode = mode;
            i8 = i11;
            i10++;
            i9 = i2;
            i11 = i8;
            z4 = z2;
            flexItemCount = i16;
            mode = mode;
        }
        flexLinesResult.mChildState = iCombineMeasuredStates;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public final void checkSizeConstraints(int i2, View view) {
        boolean z2;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z3 = true;
        if (measuredWidth >= flexItem.getMinWidth()) {
            if (measuredWidth > flexItem.getMaxWidth()) {
                measuredWidth = flexItem.getMaxWidth();
            } else {
                z2 = false;
            }
            if (measuredHeight < flexItem.getMinHeight()) {
                measuredHeight = flexItem.getMinHeight();
            } else if (measuredHeight > flexItem.getMaxHeight()) {
                measuredHeight = flexItem.getMaxHeight();
            } else {
                z3 = z2;
            }
            if (z3) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                updateMeasureCache(view, i2, iMakeMeasureSpec, iMakeMeasureSpec2);
                this.mFlexContainer.updateViewCache(i2, view);
            }
        }
        measuredWidth = flexItem.getMinWidth();
        z2 = true;
        if (measuredHeight < flexItem.getMinHeight()) {
            measuredHeight = flexItem.getMinHeight();
        } else if (measuredHeight > flexItem.getMaxHeight()) {
            measuredHeight = flexItem.getMaxHeight();
        } else {
            z3 = z2;
        }
        if (z3) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            updateMeasureCache(view, i2, iMakeMeasureSpec3, iMakeMeasureSpec4);
            this.mFlexContainer.updateViewCache(i2, view);
        }
    }

    public final void clearFlexLines(int i2, List list) {
        int i3 = this.mIndexToFlexLine[i2];
        if (i3 == -1) {
            i3 = 0;
        }
        for (int size = list.size() - 1; size >= i3; size--) {
            list.remove(size);
        }
        int[] iArr = this.mIndexToFlexLine;
        int length = iArr.length - 1;
        if (i2 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i2, length, -1);
        }
        long[] jArr = this.mMeasureSpecCache;
        int length2 = jArr.length - 1;
        if (i2 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i2, length2, 0L);
        }
    }

    @NonNull
    public final ArrayList createOrders(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            FlexItem flexItem = (FlexItem) this.mFlexContainer.getFlexItemAt(i4).getLayoutParams();
            Order order = new Order(i3);
            order.order = flexItem.getOrder();
            order.index = i4;
            arrayList.add(order);
        }
        return arrayList;
    }

    public final void determineCrossSize(int i2, int i3, int i4) {
        int mode;
        int size;
        FlexContainer flexContainer = this.mFlexContainer;
        int flexDirection = flexContainer.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i3);
            int size2 = View.MeasureSpec.getSize(i3);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(flexDirection, "Invalid flex direction: "));
            }
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
        }
        List<FlexLine> flexLinesInternal = flexContainer.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = flexContainer.getSumOfCrossSize() + i4;
            int i5 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).mCrossSize = size - i4;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = flexContainer.getAlignContent();
                if (alignContent == 1) {
                    FlexLine flexLine = new FlexLine();
                    flexLine.mCrossSize = size - sumOfCrossSize;
                    flexLinesInternal.add(0, flexLine);
                    return;
                }
                if (alignContent == 2) {
                    flexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(size, sumOfCrossSize, flexLinesInternal));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i5 < size4) {
                        arrayList.add(flexLinesInternal.get(i5));
                        if (i5 != flexLinesInternal.size() - 1) {
                            FlexLine flexLine2 = new FlexLine();
                            if (i5 == flexLinesInternal.size() - 2) {
                                flexLine2.mCrossSize = Math.round(f2 + size3);
                                f2 = 0.0f;
                            } else {
                                flexLine2.mCrossSize = Math.round(size3);
                            }
                            int i6 = flexLine2.mCrossSize;
                            float f3 = (size3 - i6) + f2;
                            if (f3 > 1.0f) {
                                flexLine2.mCrossSize = i6 + 1;
                                f3 -= 1.0f;
                            } else if (f3 < -1.0f) {
                                flexLine2.mCrossSize = i6 - 1;
                                f3 += 1.0f;
                            }
                            f2 = f3;
                            arrayList.add(flexLine2);
                        }
                        i5++;
                    }
                    flexContainer.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        flexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(size, sumOfCrossSize, flexLinesInternal));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    FlexLine flexLine3 = new FlexLine();
                    flexLine3.mCrossSize = size5;
                    for (FlexLine flexLine4 : flexLinesInternal) {
                        arrayList2.add(flexLine3);
                        arrayList2.add(flexLine4);
                        arrayList2.add(flexLine3);
                    }
                    flexContainer.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f4 = 0.0f;
                    while (i5 < size7) {
                        FlexLine flexLine5 = flexLinesInternal.get(i5);
                        float f5 = flexLine5.mCrossSize + size6;
                        if (i5 == flexLinesInternal.size() - 1) {
                            f5 += f4;
                            f4 = 0.0f;
                        }
                        int iRound = Math.round(f5);
                        float f6 = (f5 - iRound) + f4;
                        if (f6 > 1.0f) {
                            iRound++;
                            f6 -= 1.0f;
                        } else if (f6 < -1.0f) {
                            iRound--;
                            f6 += 1.0f;
                        }
                        f4 = f6;
                        flexLine5.mCrossSize = iRound;
                        i5++;
                    }
                }
            }
        }
    }

    public final void determineMainSize(int i2, int i3, int i4) {
        int size;
        int paddingLeft;
        int paddingRight;
        FlexboxHelper flexboxHelper;
        int i5;
        int i6;
        FlexContainer flexContainer = this.mFlexContainer;
        int flexItemCount = flexContainer.getFlexItemCount();
        boolean[] zArr = this.mChildrenFrozen;
        if (zArr == null) {
            if (flexItemCount < 10) {
                flexItemCount = 10;
            }
            this.mChildrenFrozen = new boolean[flexItemCount];
        } else if (zArr.length < flexItemCount) {
            int length = zArr.length * 2;
            if (length >= flexItemCount) {
                flexItemCount = length;
            }
            this.mChildrenFrozen = new boolean[flexItemCount];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i4 >= flexContainer.getFlexItemCount()) {
            return;
        }
        int flexDirection = flexContainer.getFlexDirection();
        int flexDirection2 = flexContainer.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = flexContainer.getLargestMainSize();
            }
            paddingLeft = flexContainer.getPaddingLeft();
            paddingRight = flexContainer.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(flexDirection, "Invalid flex direction: "));
            }
            int mode2 = View.MeasureSpec.getMode(i3);
            size = View.MeasureSpec.getSize(i3);
            if (mode2 != 1073741824) {
                size = flexContainer.getLargestMainSize();
            }
            paddingLeft = flexContainer.getPaddingTop();
            paddingRight = flexContainer.getPaddingBottom();
        }
        int i7 = paddingRight + paddingLeft;
        int i8 = size;
        int[] iArr = this.mIndexToFlexLine;
        int i9 = iArr != null ? iArr[i4] : 0;
        List<FlexLine> flexLinesInternal = flexContainer.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i9 < size2) {
            FlexLine flexLine = flexLinesInternal.get(i9);
            if (flexLine.mMainSize < i8) {
                flexboxHelper = this;
                i5 = i2;
                i6 = i3;
                flexboxHelper.expandFlexItems(i5, i6, flexLine, i8, i7, false);
            } else {
                flexboxHelper = this;
                i5 = i2;
                i6 = i3;
                flexboxHelper.shrinkFlexItems(i5, i6, flexLine, i8, i7, false);
            }
            i9++;
            this = flexboxHelper;
            i2 = i5;
            i3 = i6;
        }
    }

    public final void ensureIndexToFlexLine(int i2) {
        int[] iArr = this.mIndexToFlexLine;
        if (iArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.mIndexToFlexLine = new int[i2];
        } else if (iArr.length < i2) {
            int length = iArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.mIndexToFlexLine = Arrays.copyOf(iArr, i2);
        }
    }

    public final void ensureMeasureSpecCache(int i2) {
        long[] jArr = this.mMeasureSpecCache;
        if (jArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.mMeasureSpecCache = new long[i2];
        } else if (jArr.length < i2) {
            int length = jArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.mMeasureSpecCache = Arrays.copyOf(jArr, i2);
        }
    }

    public final void ensureMeasuredSizeCache(int i2) {
        long[] jArr = this.mMeasuredSizeCache;
        if (jArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.mMeasuredSizeCache = new long[i2];
        } else if (jArr.length < i2) {
            int length = jArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.mMeasuredSizeCache = Arrays.copyOf(jArr, i2);
        }
    }

    public final void expandFlexItems(int i2, int i3, FlexLine flexLine, int i4, int i5, boolean z2) {
        int i6;
        float f2;
        float f3;
        boolean z3;
        int i7;
        int iMax;
        double d2;
        boolean z4;
        double d3;
        float f4 = flexLine.mTotalFlexGrow;
        float f5 = 0.0f;
        if (f4 <= 0.0f || i4 < (i6 = flexLine.mMainSize)) {
            return;
        }
        float f6 = (i4 - i6) / f4;
        flexLine.mMainSize = i5 + flexLine.mDividerLengthInMainSize;
        if (!z2) {
            flexLine.mCrossSize = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z5 = false;
        int i9 = 0;
        float f7 = 0.0f;
        while (i8 < flexLine.mItemCount) {
            int i10 = flexLine.mFirstIndex + i8;
            FlexContainer flexContainer = this.mFlexContainer;
            View reorderedFlexItemAt = flexContainer.getReorderedFlexItemAt(i10);
            if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                f2 = f5;
                i6 = i6;
                f3 = f6;
                z3 = z5;
                i7 = i8;
            } else {
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int flexDirection = flexContainer.getFlexDirection();
                f2 = f5;
                if (flexDirection == 0 || flexDirection == 1) {
                    i6 = i6;
                    float f8 = f6;
                    z3 = z5;
                    int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr = this.mMeasuredSizeCache;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i10];
                    }
                    int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr2 = this.mMeasuredSizeCache;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i10] >> 32);
                    }
                    if (this.mChildrenFrozen[i10] || flexItem.getFlexGrow() <= f2) {
                        i7 = i8;
                        f3 = f8;
                    } else {
                        float flexGrow = (flexItem.getFlexGrow() * f8) + measuredWidth;
                        if (i8 == flexLine.mItemCount - 1) {
                            flexGrow += f7;
                            f7 = f2;
                        }
                        int iRound = Math.round(flexGrow);
                        if (iRound > flexItem.getMaxWidth()) {
                            iRound = flexItem.getMaxWidth();
                            this.mChildrenFrozen[i10] = true;
                            flexLine.mTotalFlexGrow -= flexItem.getFlexGrow();
                            z3 = true;
                            i7 = i8;
                            f3 = f8;
                        } else {
                            float f9 = (flexGrow - iRound) + f7;
                            i7 = i8;
                            f3 = f8;
                            double d4 = f9;
                            if (d4 > 1.0d) {
                                iRound++;
                                d2 = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound--;
                                d2 = d4 + 1.0d;
                            } else {
                                f7 = f9;
                            }
                            f7 = (float) d2;
                        }
                        int childHeightMeasureSpecInternal = getChildHeightMeasureSpecInternal(i3, flexItem, flexLine.mSumCrossSizeBefore);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        reorderedFlexItemAt.measure(iMakeMeasureSpec, childHeightMeasureSpecInternal);
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        updateMeasureCache(reorderedFlexItemAt, i10, iMakeMeasureSpec, childHeightMeasureSpecInternal);
                        flexContainer.updateViewCache(i10, reorderedFlexItemAt);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i9, flexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt) + measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom());
                    flexLine.mMainSize = measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + flexLine.mMainSize;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr3 = this.mMeasuredSizeCache;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i10] >> 32);
                    }
                    int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr4 = this.mMeasuredSizeCache;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i10];
                    }
                    if (this.mChildrenFrozen[i10] || flexItem.getFlexGrow() <= f2) {
                        i6 = i6;
                        z4 = z5;
                    } else {
                        float flexGrow2 = (flexItem.getFlexGrow() * f6) + measuredHeight3;
                        if (i8 == flexLine.mItemCount - 1) {
                            flexGrow2 += f7;
                            f7 = f2;
                        }
                        int iRound2 = Math.round(flexGrow2);
                        if (iRound2 > flexItem.getMaxHeight()) {
                            iRound2 = flexItem.getMaxHeight();
                            this.mChildrenFrozen[i10] = true;
                            flexLine.mTotalFlexGrow -= flexItem.getFlexGrow();
                            z4 = true;
                        } else {
                            float f10 = (flexGrow2 - iRound2) + f7;
                            double d5 = f10;
                            if (d5 > 1.0d) {
                                iRound2++;
                                d3 = d5 - 1.0d;
                            } else {
                                if (d5 < -1.0d) {
                                    iRound2--;
                                    d3 = d5 + 1.0d;
                                } else {
                                    f7 = f10;
                                }
                                z4 = z5;
                            }
                            f7 = (float) d3;
                            z4 = z5;
                        }
                        int childWidthMeasureSpecInternal = getChildWidthMeasureSpecInternal(i2, flexItem, flexLine.mSumCrossSizeBefore);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        reorderedFlexItemAt.measure(childWidthMeasureSpecInternal, iMakeMeasureSpec2);
                        int measuredWidth4 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                        updateMeasureCache(reorderedFlexItemAt, i10, childWidthMeasureSpecInternal, iMakeMeasureSpec2);
                        flexContainer.updateViewCache(i10, reorderedFlexItemAt);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i9, flexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt) + measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight());
                    flexLine.mMainSize = measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom() + flexLine.mMainSize;
                    f3 = f6;
                    z3 = z4;
                    i7 = i8;
                }
                flexLine.mCrossSize = Math.max(flexLine.mCrossSize, iMax);
                i9 = iMax;
            }
            i8 = i7 + 1;
            f6 = f3;
            f5 = f2;
            i6 = i6;
            z5 = z3;
        }
        int i11 = i6;
        if (!z5 || i11 == flexLine.mMainSize) {
            return;
        }
        expandFlexItems(i2, i3, flexLine, i4, i5, true);
    }

    public final int getChildHeightMeasureSpecInternal(int i2, FlexItem flexItem, int i3) {
        FlexContainer flexContainer = this.mFlexContainer;
        int childHeightMeasureSpec = flexContainer.getChildHeightMeasureSpec(i2, flexContainer.getPaddingBottom() + flexContainer.getPaddingTop() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i3, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (size > flexItem.getMaxHeight()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        return size < flexItem.getMinHeight() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec)) : childHeightMeasureSpec;
    }

    public final int getChildWidthMeasureSpecInternal(int i2, FlexItem flexItem, int i3) {
        FlexContainer flexContainer = this.mFlexContainer;
        int childWidthMeasureSpec = flexContainer.getChildWidthMeasureSpec(i2, flexContainer.getPaddingRight() + flexContainer.getPaddingLeft() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i3, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (size > flexItem.getMaxWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        return size < flexItem.getMinWidth() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec)) : childWidthMeasureSpec;
    }

    public final void layoutSingleChildHorizontal(View view, FlexLine flexLine, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        FlexContainer flexContainer = this.mFlexContainer;
        int alignItems = flexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i6 = flexLine.mCrossSize;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (flexContainer.getFlexWrap() != 2) {
                    int i7 = i3 + i6;
                    view.layout(i2, (i7 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i4, i7 - flexItem.getMarginBottom());
                    return;
                } else {
                    view.layout(i2, view.getMeasuredHeight() + (i3 - i6) + flexItem.getMarginTop(), i4, view.getMeasuredHeight() + (i5 - i6) + flexItem.getMarginTop());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i6 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                if (flexContainer.getFlexWrap() != 2) {
                    int i8 = i3 + measuredHeight;
                    view.layout(i2, i8, i4, view.getMeasuredHeight() + i8);
                    return;
                } else {
                    int i9 = i3 - measuredHeight;
                    view.layout(i2, i9, i4, view.getMeasuredHeight() + i9);
                    return;
                }
            }
            if (alignItems == 3) {
                if (flexContainer.getFlexWrap() != 2) {
                    int iMax = Math.max(flexLine.mMaxBaseline - view.getBaseline(), flexItem.getMarginTop());
                    view.layout(i2, i3 + iMax, i4, i5 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (flexLine.mMaxBaseline - view.getMeasuredHeight()), flexItem.getMarginBottom());
                    view.layout(i2, i3 - iMax2, i4, i5 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (flexContainer.getFlexWrap() != 2) {
            view.layout(i2, i3 + flexItem.getMarginTop(), i4, i5 + flexItem.getMarginTop());
        } else {
            view.layout(i2, i3 - flexItem.getMarginBottom(), i4, i5 - flexItem.getMarginBottom());
        }
    }

    public final void layoutSingleChildVertical(View view, FlexLine flexLine, boolean z2, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i6 = flexLine.mCrossSize;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z2) {
                    view.layout(((i2 + i6) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i3, ((i4 + i6) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i5);
                    return;
                }
                view.layout(view.getMeasuredWidth() + (i2 - i6) + flexItem.getMarginLeft(), i3, view.getMeasuredWidth() + (i4 - i6) + flexItem.getMarginLeft(), i5);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((MarginLayoutParamsCompat.getMarginStart(marginLayoutParams) + (i6 - view.getMeasuredWidth())) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                if (z2) {
                    view.layout(i2 - marginStart, i3, i4 - marginStart, i5);
                    return;
                } else {
                    view.layout(i2 + marginStart, i3, i4 + marginStart, i5);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z2) {
            view.layout(i2 - flexItem.getMarginRight(), i3, i4 - flexItem.getMarginRight(), i5);
        } else {
            view.layout(i2 + flexItem.getMarginLeft(), i3, i4 + flexItem.getMarginLeft(), i5);
        }
    }

    public final void shrinkFlexItems(int i2, int i3, FlexLine flexLine, int i4, int i5, boolean z2) {
        float f2;
        int iMax;
        int minWidth;
        int minHeight;
        int i6 = flexLine.mMainSize;
        float f3 = flexLine.mTotalFlexShrink;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i4 > i6) {
            return;
        }
        float f5 = (i6 - i4) / f3;
        flexLine.mMainSize = i5 + flexLine.mDividerLengthInMainSize;
        if (!z2) {
            flexLine.mCrossSize = Integer.MIN_VALUE;
        }
        int i7 = 0;
        boolean z3 = false;
        int i8 = 0;
        float f6 = 0.0f;
        while (i7 < flexLine.mItemCount) {
            int i9 = flexLine.mFirstIndex + i7;
            FlexContainer flexContainer = this.mFlexContainer;
            View reorderedFlexItemAt = flexContainer.getReorderedFlexItemAt(i9);
            if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                f2 = f4;
                f5 = f5;
            } else {
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int flexDirection = flexContainer.getFlexDirection();
                f2 = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    f5 = f5;
                    int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr = this.mMeasuredSizeCache;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i9];
                    }
                    int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr2 = this.mMeasuredSizeCache;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i9] >> 32);
                    }
                    if (!this.mChildrenFrozen[i9] && flexItem.getFlexShrink() > f2) {
                        float flexShrink = measuredWidth - (f5 * flexItem.getFlexShrink());
                        if (i7 == flexLine.mItemCount - 1) {
                            flexShrink += f6;
                            f6 = f2;
                        }
                        int iRound = Math.round(flexShrink);
                        if (iRound < flexItem.getMinWidth()) {
                            minWidth = flexItem.getMinWidth();
                            this.mChildrenFrozen[i9] = true;
                            flexLine.mTotalFlexShrink -= flexItem.getFlexShrink();
                            z3 = true;
                        } else {
                            float f7 = (flexShrink - iRound) + f6;
                            double d2 = f7;
                            if (d2 > 1.0d) {
                                minWidth = iRound + 1;
                                f7 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                minWidth = iRound - 1;
                                f7 += 1.0f;
                            } else {
                                minWidth = iRound;
                            }
                            f6 = f7;
                        }
                        int childHeightMeasureSpecInternal = getChildHeightMeasureSpecInternal(i3, flexItem, flexLine.mSumCrossSizeBefore);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(minWidth, 1073741824);
                        reorderedFlexItemAt.measure(iMakeMeasureSpec, childHeightMeasureSpecInternal);
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        updateMeasureCache(reorderedFlexItemAt, i9, iMakeMeasureSpec, childHeightMeasureSpecInternal);
                        flexContainer.updateViewCache(i9, reorderedFlexItemAt);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i8, flexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt) + measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom());
                    flexLine.mMainSize = measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + flexLine.mMainSize;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr3 = this.mMeasuredSizeCache;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i9] >> 32);
                    }
                    int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr4 = this.mMeasuredSizeCache;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i9];
                    }
                    if (this.mChildrenFrozen[i9] || flexItem.getFlexShrink() <= f2) {
                        f5 = f5;
                    } else {
                        float flexShrink2 = measuredHeight3 - (flexItem.getFlexShrink() * f5);
                        if (i7 == flexLine.mItemCount - 1) {
                            flexShrink2 += f6;
                            f6 = f2;
                        }
                        int iRound2 = Math.round(flexShrink2);
                        if (iRound2 < flexItem.getMinHeight()) {
                            minHeight = flexItem.getMinHeight();
                            this.mChildrenFrozen[i9] = true;
                            flexLine.mTotalFlexShrink -= flexItem.getFlexShrink();
                            z3 = true;
                        } else {
                            float f8 = (flexShrink2 - iRound2) + f6;
                            double d3 = f8;
                            if (d3 > 1.0d) {
                                minHeight = iRound2 + 1;
                                f8 -= 1.0f;
                            } else if (d3 < -1.0d) {
                                minHeight = iRound2 - 1;
                                f8 += 1.0f;
                            } else {
                                minHeight = iRound2;
                            }
                            f6 = f8;
                        }
                        int childWidthMeasureSpecInternal = getChildWidthMeasureSpecInternal(i2, flexItem, flexLine.mSumCrossSizeBefore);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(minHeight, 1073741824);
                        reorderedFlexItemAt.measure(childWidthMeasureSpecInternal, iMakeMeasureSpec2);
                        int measuredWidth4 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                        updateMeasureCache(reorderedFlexItemAt, i9, childWidthMeasureSpecInternal, iMakeMeasureSpec2);
                        flexContainer.updateViewCache(i9, reorderedFlexItemAt);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i8, flexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt) + measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight());
                    flexLine.mMainSize = measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom() + flexLine.mMainSize;
                }
                flexLine.mCrossSize = Math.max(flexLine.mCrossSize, iMax);
                i8 = iMax;
            }
            i7++;
            f4 = f2;
            f5 = f5;
        }
        if (!z3 || i6 == flexLine.mMainSize) {
            return;
        }
        shrinkFlexItems(i2, i3, flexLine, i4, i5, true);
    }

    public final void stretchViewHorizontally(View view, int i2, int i3) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int marginLeft = (i2 - flexItem.getMarginLeft()) - flexItem.getMarginRight();
        FlexContainer flexContainer = this.mFlexContainer;
        int iMin = Math.min(Math.max(marginLeft - flexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.mMeasuredSizeCache;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i3] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        updateMeasureCache(view, i3, iMakeMeasureSpec2, iMakeMeasureSpec);
        flexContainer.updateViewCache(i3, view);
    }

    public final void stretchViewVertically(View view, int i2, int i3) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int marginTop = (i2 - flexItem.getMarginTop()) - flexItem.getMarginBottom();
        FlexContainer flexContainer = this.mFlexContainer;
        int iMin = Math.min(Math.max(marginTop - flexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        long[] jArr = this.mMeasuredSizeCache;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i3] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        updateMeasureCache(view, i3, iMakeMeasureSpec, iMakeMeasureSpec2);
        flexContainer.updateViewCache(i3, view);
    }

    public final void stretchViews(int i2) {
        View reorderedFlexItemAt;
        FlexContainer flexContainer = this.mFlexContainer;
        if (i2 >= flexContainer.getFlexItemCount()) {
            return;
        }
        int flexDirection = flexContainer.getFlexDirection();
        if (flexContainer.getAlignItems() != 4) {
            for (FlexLine flexLine : flexContainer.getFlexLinesInternal()) {
                for (Integer num : flexLine.mIndicesAlignSelfStretch) {
                    View reorderedFlexItemAt2 = flexContainer.getReorderedFlexItemAt(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        stretchViewVertically(reorderedFlexItemAt2, flexLine.mCrossSize, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(flexDirection, "Invalid flex direction: "));
                        }
                        stretchViewHorizontally(reorderedFlexItemAt2, flexLine.mCrossSize, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.mIndexToFlexLine;
        List<FlexLine> flexLinesInternal = flexContainer.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i3 = iArr != null ? iArr[i2] : 0; i3 < size; i3++) {
            FlexLine flexLine2 = flexLinesInternal.get(i3);
            int i4 = flexLine2.mItemCount;
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = flexLine2.mFirstIndex + i5;
                if (i5 < flexContainer.getFlexItemCount() && (reorderedFlexItemAt = flexContainer.getReorderedFlexItemAt(i6)) != null && reorderedFlexItemAt.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    if (flexItem.getAlignSelf() == -1 || flexItem.getAlignSelf() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            stretchViewVertically(reorderedFlexItemAt, flexLine2.mCrossSize, i6);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(flexDirection, "Invalid flex direction: "));
                            }
                            stretchViewHorizontally(reorderedFlexItemAt, flexLine2.mCrossSize, i6);
                        }
                    }
                }
            }
        }
    }

    public final void updateMeasureCache(View view, int i2, int i3, int i4) {
        long[] jArr = this.mMeasureSpecCache;
        if (jArr != null) {
            jArr[i2] = (((long) i3) & 4294967295L) | (((long) i4) << 32);
        }
        long[] jArr2 = this.mMeasuredSizeCache;
        if (jArr2 != null) {
            jArr2[i2] = (((long) view.getMeasuredWidth()) & 4294967295L) | (((long) view.getMeasuredHeight()) << 32);
        }
    }
}
