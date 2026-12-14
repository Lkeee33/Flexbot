package androidx.constraintlayout.solver.widgets;

import a.G$$ExternalSyntheticOutline0;
import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.ChainRun;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
public class ConstraintWidget {
    public static final int ANCHOR_BASELINE = 4;
    public static final int ANCHOR_BOTTOM = 3;
    public static final int ANCHOR_LEFT = 0;
    public static final int ANCHOR_RIGHT = 1;
    public static final int ANCHOR_TOP = 2;
    private static final boolean AUTOTAG_CENTER = false;
    public static final int BOTH = 2;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static float DEFAULT_BIAS = 0.5f;
    static final int DIMENSION_HORIZONTAL = 0;
    static final int DIMENSION_VERTICAL = 1;
    protected static final int DIRECT = 2;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int INVISIBLE = 4;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_RATIO = 3;
    public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    protected static final int SOLVER = 1;
    public static final int UNKNOWN = -1;
    private static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    private static final int WRAP = -2;
    private boolean OPTIMIZE_WRAP;
    private boolean OPTIMIZE_WRAP_ON_RESOLVED;
    private boolean hasBaseline;
    public ChainRun horizontalChainRun;
    public int horizontalGroup;
    public HorizontalWidgetRun horizontalRun;
    private boolean inPlaceholder;
    public boolean[] isTerminalWidget;
    protected ArrayList<ConstraintAnchor> mAnchors;
    public ConstraintAnchor mBaseline;
    int mBaselineDistance;
    public ConstraintAnchor mBottom;
    boolean mBottomHasCentered;
    public ConstraintAnchor mCenter;
    ConstraintAnchor mCenterX;
    ConstraintAnchor mCenterY;
    private float mCircleConstraintAngle;
    private Object mCompanionWidget;
    private int mContainerItemSkip;
    private String mDebugName;
    public float mDimensionRatio;
    protected int mDimensionRatioSide;
    int mDistToBottom;
    int mDistToLeft;
    int mDistToRight;
    int mDistToTop;
    boolean mGroupsToSolver;
    int mHeight;
    float mHorizontalBiasPercent;
    boolean mHorizontalChainFixedPosition;
    int mHorizontalChainStyle;
    ConstraintWidget mHorizontalNextWidget;
    public int mHorizontalResolution;
    boolean mHorizontalWrapVisited;
    private boolean mInVirtuaLayout;
    public boolean mIsHeightWrapContent;
    private boolean[] mIsInBarrier;
    public boolean mIsWidthWrapContent;
    private int mLastHorizontalMeasureSpec;
    private int mLastVerticalMeasureSpec;
    public ConstraintAnchor mLeft;
    boolean mLeftHasCentered;
    public ConstraintAnchor[] mListAnchors;
    public DimensionBehaviour[] mListDimensionBehaviors;
    protected ConstraintWidget[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    private int[] mMaxDimension;
    private boolean mMeasureRequested;
    protected int mMinHeight;
    protected int mMinWidth;
    protected ConstraintWidget[] mNextChainWidget;
    protected int mOffsetX;
    protected int mOffsetY;
    public ConstraintWidget mParent;
    int mRelX;
    int mRelY;
    float mResolvedDimensionRatio;
    int mResolvedDimensionRatioSide;
    boolean mResolvedHasRatio;
    public int[] mResolvedMatchConstraintDefault;
    public ConstraintAnchor mRight;
    boolean mRightHasCentered;
    public ConstraintAnchor mTop;
    boolean mTopHasCentered;
    private String mType;
    float mVerticalBiasPercent;
    boolean mVerticalChainFixedPosition;
    int mVerticalChainStyle;
    ConstraintWidget mVerticalNextWidget;
    public int mVerticalResolution;
    boolean mVerticalWrapVisited;
    private int mVisibility;
    public float[] mWeight;
    int mWidth;
    protected int mX;
    protected int mY;
    public boolean measured;
    private boolean resolvedHorizontal;
    private boolean resolvedVertical;
    public WidgetRun[] run;
    public ChainRun verticalChainRun;
    public int verticalGroup;
    public VerticalWidgetRun verticalRun;

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.ConstraintWidget$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public ConstraintWidget() {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtuaLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f2 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f2;
        this.mVerticalBiasPercent = f2;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
    }

    public ConstraintWidget(int i2, int i3) {
        this(0, 0, i2, i3);
    }

    public ConstraintWidget(int i2, int i3, int i4, int i5) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtuaLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f2 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f2;
        this.mVerticalBiasPercent = f2;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.mX = i2;
        this.mY = i3;
        this.mWidth = i4;
        this.mHeight = i5;
        addAnchors();
    }

    public ConstraintWidget(String str) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtuaLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f2 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f2;
        this.mVerticalBiasPercent = f2;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
        setDebugName(str);
    }

    public ConstraintWidget(String str, int i2, int i3) {
        this(i2, i3);
        setDebugName(str);
    }

    public ConstraintWidget(String str, int i2, int i3, int i4, int i5) {
        this(i2, i3, i4, i5);
        setDebugName(str);
    }

    private void addAnchors() {
        this.mAnchors.add(this.mLeft);
        this.mAnchors.add(this.mTop);
        this.mAnchors.add(this.mRight);
        this.mAnchors.add(this.mBottom);
        this.mAnchors.add(this.mCenterX);
        this.mAnchors.add(this.mCenterY);
        this.mAnchors.add(this.mCenter);
        this.mAnchors.add(this.mBaseline);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0178  */
    /* JADX WARN: Code duplicated, block: B:103:0x01af  */
    /* JADX WARN: Code duplicated, block: B:105:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x01db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x020b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0210 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:278:0x0487 A[PHI: r4
      0x0487: PHI (r4v26 int) = (r4v25 int), (r4v30 int), (r4v30 int), (r4v30 int) binds: [B:271:0x0477, B:273:0x047d, B:274:0x047f, B:276:0x0483] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:298:0x04c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:319:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:321:0x04ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:340:0x0532  */
    /* JADX WARN: Code duplicated, block: B:348:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x009c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:68:0x0101  */
    /* JADX WARN: Code duplicated, block: B:69:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0118  */
    /* JADX WARN: Code duplicated, block: B:82:0x011d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0128  */
    /* JADX WARN: Code duplicated, block: B:87:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0136  */
    /* JADX WARN: Code duplicated, block: B:91:0x014a  */
    /* JADX WARN: Code duplicated, block: B:93:0x014d  */
    private void applyConstraints(LinearSystem linearSystem, boolean z2, boolean z3, boolean z4, boolean z5, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z6, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i2, int i3, int i4, int i5, float f2, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i6, int i7, int i8, int i9, float f3, boolean z12) {
        int i10;
        boolean z13;
        int iMin;
        int i11;
        int i12;
        int i13;
        boolean z14;
        ConstraintAnchor.Type type;
        ConstraintAnchor.Type type2;
        SolverVariable solverVariableCreateObjectVariable;
        SolverVariable solverVariableCreateObjectVariable2;
        int i14;
        int i15;
        char c2;
        int i16;
        ConstraintAnchor constraintAnchor3;
        int i17;
        int i18;
        char c3;
        int i19;
        boolean z15;
        boolean z16;
        boolean z17;
        int i20;
        boolean z18;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        ConstraintWidget constraintWidget;
        boolean z19;
        int iMin2;
        int i21;
        boolean z20;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z21;
        int i26;
        int i27;
        boolean z22;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        linearSystem = linearSystem;
        int i28 = i9;
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(constraintAnchor);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(constraintAnchor2);
        SolverVariable solverVariableCreateObjectVariable5 = linearSystem.createObjectVariable(constraintAnchor.getTarget());
        SolverVariable solverVariableCreateObjectVariable6 = linearSystem.createObjectVariable(constraintAnchor2.getTarget());
        if (LinearSystem.getMetrics() != null) {
            LinearSystem.getMetrics().nonresolvedWidgets++;
        }
        boolean zIsConnected = constraintAnchor.isConnected();
        boolean zIsConnected2 = constraintAnchor2.isConnected();
        boolean zIsConnected3 = this.mCenter.isConnected();
        int i29 = zIsConnected2 ? (zIsConnected ? 1 : 0) + 1 : zIsConnected ? 1 : 0;
        if (zIsConnected3) {
            i29++;
        }
        int i30 = z7 ? 3 : i6;
        int i31 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[dimensionBehaviour.ordinal()];
        if (i31 != 1 && i31 != 2 && i31 != 3 && i31 == 4) {
            i10 = i30;
            z13 = i10 != 4;
            if (this.mVisibility == 8) {
                iMin = 0;
                z13 = false;
            } else {
                iMin = i3;
            }
            if (!z12) {
                if (zIsConnected && !zIsConnected2 && !zIsConnected3) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable3, i2);
                } else if (zIsConnected && !zIsConnected2) {
                    i11 = 8;
                    linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                }
                i11 = 8;
            } else {
                i11 = 8;
            }
            if (!z13) {
                if (i29 == 2 && !z7 && (i10 == 1 || i10 == 0)) {
                    int iMax = Math.max(i8, iMin);
                    if (i28 > 0) {
                        iMax = Math.min(i28, iMax);
                    }
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMax, 8);
                    z14 = false;
                } else {
                    if (i8 == -2) {
                        i12 = iMin;
                    } else {
                        i12 = i8;
                    }
                    if (i28 == -2) {
                        i13 = iMin;
                    } else {
                        i13 = i28;
                    }
                    if (iMin > 0 && i10 != 1) {
                        iMin = 0;
                    }
                    if (i12 > 0) {
                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i12, 8);
                        iMin = Math.max(iMin, i12);
                    }
                    if (i13 > 0) {
                        if (z3 || i10 != 1) {
                            linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i13, 8);
                        }
                        iMin = Math.min(iMin, i13);
                    }
                    if (i10 == 1) {
                        if (z3) {
                            linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                        } else if (z9) {
                            linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                            linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                        } else {
                            linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                            linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                        }
                        solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                        z14 = z13;
                        solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                        z5 = z5;
                        i12 = i12;
                        i28 = i13;
                        i29 = i29 == true ? 1 : 0;
                    } else {
                        if (i10 == 2) {
                            type = constraintAnchor.getType();
                            type2 = ConstraintAnchor.Type.TOP;
                            if (type != type2 || constraintAnchor.getType() == ConstraintAnchor.Type.BOTTOM) {
                                solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                                solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                            } else {
                                solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
                                solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
                            }
                            SolverVariable solverVariable5 = solverVariableCreateObjectVariable2;
                            solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                            linearSystem.addConstraint(linearSystem.createRow().createRowDimensionRatio(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, solverVariable5, solverVariableCreateObjectVariable, f3));
                            z5 = z5;
                            z14 = false;
                        } else {
                            solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                            z14 = z13;
                            z5 = true;
                        }
                        i28 = i13;
                    }
                }
                if (z12) {
                    i14 = 0;
                    i15 = 8;
                    c2 = 2;
                } else {
                    if (z9) {
                        if ((!zIsConnected || zIsConnected2 || zIsConnected3) && (!zIsConnected || zIsConnected2)) {
                            if (zIsConnected && zIsConnected2) {
                                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), 8);
                                if (z3) {
                                    if (this.OPTIMIZE_WRAP && solverVariableCreateObjectVariable3.isFinalValue && (constraintWidget2 = this.mParent) != null) {
                                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                                        if (z2) {
                                            constraintWidgetContainer.addHorizontalWrapMinVariable(constraintAnchor);
                                        } else {
                                            constraintWidgetContainer.addVerticalWrapMinVariable(constraintAnchor);
                                        }
                                    } else {
                                        i17 = 0;
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, 0, 5);
                                    }
                                }
                                i17 = 0;
                                z19 = z3;
                            } else {
                                i17 = 0;
                                if (!zIsConnected && zIsConnected2) {
                                    ConstraintWidget constraintWidget4 = constraintAnchor.mTarget.mOwner;
                                    ConstraintWidget constraintWidget5 = constraintAnchor2.mTarget.mOwner;
                                    ConstraintWidget parent = getParent();
                                    int i32 = 6;
                                    if (z14) {
                                        if (i10 == 0) {
                                            if (i28 != 0 || i12 != 0) {
                                                z21 = false;
                                                i26 = 5;
                                                i27 = 5;
                                                z22 = true;
                                                z16 = true;
                                            } else if (solverVariableCreateObjectVariable5.isFinalValue && solverVariableCreateObjectVariable6.isFinalValue) {
                                                linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                                                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), 8);
                                                return;
                                            } else {
                                                i26 = 8;
                                                i27 = 8;
                                                z22 = false;
                                                z16 = false;
                                                z21 = true;
                                            }
                                            if ((constraintWidget4 instanceof Barrier) || (constraintWidget5 instanceof Barrier)) {
                                                i19 = i26;
                                                z15 = z22;
                                                z17 = z21;
                                                c3 = 5;
                                                i18 = 8;
                                            } else {
                                                solverVariableCreateObjectVariable3 = solverVariableCreateObjectVariable3;
                                                solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                                                i19 = i26;
                                                i20 = i27;
                                                z15 = z22;
                                                z17 = z21;
                                                c3 = 5;
                                                i18 = 8;
                                                i32 = 6;
                                            }
                                        } else {
                                            i18 = 8;
                                            if (i10 == 1) {
                                                i19 = 8;
                                                c3 = 5;
                                                z15 = true;
                                                z16 = true;
                                                z17 = false;
                                            } else {
                                                if (i10 != 3) {
                                                    c3 = 5;
                                                    z15 = false;
                                                    z16 = false;
                                                    z17 = false;
                                                } else if (this.mResolvedDimensionRatioSide == -1) {
                                                    if (z10) {
                                                        linearSystem = linearSystem;
                                                        solverVariableCreateObjectVariable3 = solverVariableCreateObjectVariable3;
                                                        solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                                                        i19 = 8;
                                                        c3 = 5;
                                                        z15 = true;
                                                        i32 = z3 ? 5 : 4;
                                                    } else {
                                                        linearSystem = linearSystem;
                                                        solverVariableCreateObjectVariable3 = solverVariableCreateObjectVariable3;
                                                        solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                                                        i32 = 8;
                                                        i19 = 8;
                                                        c3 = 5;
                                                        z15 = true;
                                                    }
                                                    z16 = true;
                                                    z17 = true;
                                                    i20 = 5;
                                                } else if (z7) {
                                                    if (i7 == 2 || i7 == 1) {
                                                        i24 = 4;
                                                        i25 = 5;
                                                    } else {
                                                        i25 = 8;
                                                        i24 = 5;
                                                    }
                                                    i20 = i24;
                                                    solverVariableCreateObjectVariable3 = solverVariableCreateObjectVariable3;
                                                    i19 = i25;
                                                    solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                                                    i32 = 6;
                                                    c3 = 5;
                                                    z15 = true;
                                                    z16 = true;
                                                    z17 = true;
                                                    linearSystem = linearSystem;
                                                } else {
                                                    if (i28 > 0) {
                                                        linearSystem = linearSystem;
                                                        solverVariableCreateObjectVariable3 = solverVariableCreateObjectVariable3;
                                                        solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                                                        i32 = 6;
                                                        c3 = 5;
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                        i20 = 5;
                                                    } else if (i28 != 0 || i12 != 0) {
                                                        c3 = 5;
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                    } else if (z10) {
                                                        linearSystem = linearSystem;
                                                        i19 = (constraintWidget4 == parent || constraintWidget5 == parent) ? 5 : 4;
                                                        c3 = 5;
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                    } else {
                                                        linearSystem = linearSystem;
                                                        solverVariableCreateObjectVariable3 = solverVariableCreateObjectVariable3;
                                                        solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                                                        i32 = 6;
                                                        i20 = 8;
                                                        c3 = 5;
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                    }
                                                    i19 = 5;
                                                }
                                                i20 = 4;
                                                i19 = 5;
                                            }
                                        }
                                        i20 = 4;
                                    } else {
                                        i18 = 8;
                                        if (solverVariableCreateObjectVariable5.isFinalValue && solverVariableCreateObjectVariable6.isFinalValue) {
                                            SolverVariable solverVariable6 = solverVariableCreateObjectVariable6;
                                            linearSystem.addCentering(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), f2, solverVariable6, solverVariableCreateObjectVariable4, constraintAnchor2.getMargin(), 8);
                                            if (z3 && z5) {
                                                int margin = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : 0;
                                                if (solverVariable6 != solverVariable2) {
                                                    linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, margin, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        linearSystem = linearSystem;
                                        solverVariableCreateObjectVariable3 = solverVariableCreateObjectVariable3;
                                        solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                                        c3 = 5;
                                        i19 = 5;
                                        i32 = 6;
                                        z15 = true;
                                        z16 = true;
                                        z17 = false;
                                        i20 = 4;
                                    }
                                    if (z16 && solverVariableCreateObjectVariable5 == solverVariableCreateObjectVariable6 && constraintWidget4 != parent) {
                                        z16 = false;
                                        z18 = false;
                                    } else {
                                        z18 = true;
                                    }
                                    if (z15) {
                                        if (z14 || z8 || z10 || solverVariableCreateObjectVariable5 != solverVariable || solverVariableCreateObjectVariable6 != solverVariable2) {
                                            i23 = i32;
                                            z19 = z3;
                                        } else {
                                            i23 = i18;
                                            i19 = i23;
                                            z19 = false;
                                            z18 = false;
                                        }
                                        SolverVariable solverVariable7 = solverVariableCreateObjectVariable3;
                                        solverVariable4 = solverVariableCreateObjectVariable5;
                                        constraintWidget = constraintWidget4;
                                        SolverVariable solverVariable8 = solverVariableCreateObjectVariable4;
                                        linearSystem.addCentering(solverVariable7, solverVariable4, constraintAnchor.getMargin(), f2, solverVariableCreateObjectVariable6, solverVariable8, constraintAnchor2.getMargin(), i23);
                                        SolverVariable solverVariable9 = solverVariableCreateObjectVariable6;
                                        solverVariable3 = solverVariable7;
                                        solverVariableCreateObjectVariable6 = solverVariable9;
                                        solverVariableCreateObjectVariable4 = solverVariable8;
                                    } else {
                                        solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                                        solverVariable3 = solverVariableCreateObjectVariable3;
                                        solverVariable4 = solverVariableCreateObjectVariable5;
                                        constraintWidget = constraintWidget4;
                                        z19 = z3;
                                    }
                                    if (this.mVisibility == i18 && !constraintAnchor2.hasDependents()) {
                                        return;
                                    }
                                    if (z16) {
                                        int i33 = (!z19 || solverVariable4 == solverVariableCreateObjectVariable6 || z14 || !((constraintWidget instanceof Barrier) || (constraintWidget5 instanceof Barrier))) ? i19 : 6;
                                        linearSystem.addGreaterThan(solverVariable3, solverVariable4, constraintAnchor.getMargin(), i33);
                                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), i33);
                                        i19 = i33;
                                    }
                                    if (!z19 || !z11 || (constraintWidget instanceof Barrier) || (constraintWidget5 instanceof Barrier)) {
                                        iMin2 = i20;
                                        i21 = i19;
                                        z20 = z18;
                                    } else {
                                        iMin2 = 6;
                                        i21 = 6;
                                        z20 = true;
                                    }
                                    if (z20) {
                                        if (z17 && (!z10 || z4)) {
                                            if (constraintWidget != parent && constraintWidget5 != parent) {
                                                i32 = iMin2;
                                            }
                                            if ((constraintWidget instanceof Guideline) || (constraintWidget5 instanceof Guideline)) {
                                                i32 = 5;
                                            }
                                            if ((constraintWidget instanceof Barrier) || (constraintWidget5 instanceof Barrier)) {
                                                i32 = 5;
                                            }
                                            iMin2 = Math.max(z10 ? 5 : i32, iMin2);
                                        }
                                        if (z19) {
                                            iMin2 = Math.min(i21, iMin2);
                                            if (z7 && !z10 && (constraintWidget == parent || constraintWidget5 == parent)) {
                                                i22 = 4;
                                            } else {
                                                i22 = iMin2;
                                            }
                                        } else {
                                            i22 = iMin2;
                                        }
                                        linearSystem.addEquality(solverVariable3, solverVariable4, constraintAnchor.getMargin(), i22);
                                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), i22);
                                    }
                                    if (z19) {
                                        int margin2 = r2 == solverVariable4 ? constraintAnchor.getMargin() : 0;
                                        if (solverVariable4 != r2) {
                                            linearSystem.addGreaterThan(solverVariable3, solverVariable, margin2, 5);
                                        }
                                    }
                                    if (!z19 || !z14 || i4 != 0 || i12 != 0) {
                                        i17 = 0;
                                    } else if (z14 && i10 == 3) {
                                        i17 = 0;
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariable3, 0, i18);
                                    } else {
                                        i17 = 0;
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariable3, 0, 5);
                                    }
                                }
                            }
                            z19 = z3;
                        } else {
                            i17 = 0;
                            z19 = z3;
                        }
                        if (z19 || !z5) {
                            return;
                        }
                        int margin3 = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : i17;
                        if (solverVariableCreateObjectVariable6 != solverVariable2) {
                            if (!this.OPTIMIZE_WRAP || !solverVariableCreateObjectVariable4.isFinalValue || (constraintWidget3 = this.mParent) == null) {
                                linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, margin3, 5);
                                return;
                            }
                            ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget3;
                            if (z2) {
                                constraintWidgetContainer2.addHorizontalWrapMaxVariable(constraintAnchor2);
                                return;
                            } else {
                                constraintWidgetContainer2.addVerticalWrapMaxVariable(constraintAnchor2);
                                return;
                            }
                        }
                        return;
                    }
                    c2 = 2;
                    i14 = 0;
                    i15 = 8;
                }
                if (i29 >= c2 && z3 && z5) {
                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, i14, i15);
                    int i34 = (z2 || this.mBaseline.mTarget == null) ? 1 : i14;
                    if (z2 || (constraintAnchor3 = this.mBaseline.mTarget) == null) {
                        i16 = i34;
                    } else {
                        ConstraintWidget constraintWidget6 = constraintAnchor3.mOwner;
                        if (constraintWidget6.mDimensionRatio != 0.0f) {
                            DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.mListDimensionBehaviors;
                            DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[i14];
                            DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                            if (dimensionBehaviour2 == dimensionBehaviour3) {
                                i16 = 1;
                                if (dimensionBehaviourArr[1] != dimensionBehaviour3) {
                                    i16 = i14;
                                }
                            } else {
                                i16 = i14;
                            }
                        } else {
                            i16 = i14;
                        }
                    }
                    if (i16 != 0) {
                        linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, i14, i15);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z6) {
                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 3);
                if (i4 > 0) {
                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i4, 8);
                }
                if (i5 < Integer.MAX_VALUE) {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i5, 8);
                }
            } else {
                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, i11);
            }
            z14 = z13;
            i12 = i8;
            if (z12) {
                i14 = 0;
                i15 = 8;
                c2 = 2;
            } else {
                if (z9) {
                    if (zIsConnected) {
                        if (zIsConnected) {
                            i17 = 0;
                            if (!zIsConnected) {
                            }
                            z19 = z3;
                        } else {
                            i17 = 0;
                            if (!zIsConnected) {
                            }
                            z19 = z3;
                        }
                    } else if (zIsConnected) {
                        i17 = 0;
                        if (!zIsConnected) {
                        }
                        z19 = z3;
                    } else {
                        i17 = 0;
                        if (!zIsConnected) {
                        }
                        z19 = z3;
                    }
                    if (z19) {
                        return;
                    } else {
                        return;
                    }
                }
                c2 = 2;
                i14 = 0;
                i15 = 8;
            }
            if (i29 >= c2) {
            }
        }
        i10 = i30;
        if (this.mVisibility == 8) {
            iMin = 0;
            z13 = false;
        } else {
            iMin = i3;
        }
        if (!z12) {
            i11 = 8;
        } else if (zIsConnected) {
            if (zIsConnected) {
                i11 = 8;
            } else {
                i11 = 8;
            }
        } else if (zIsConnected) {
            i11 = 8;
        } else {
            i11 = 8;
        }
        if (!z13) {
            if (i29 == 2) {
            }
            if (i8 == -2) {
                i12 = iMin;
            } else {
                i12 = i8;
            }
            if (i28 == -2) {
                i13 = iMin;
            } else {
                i13 = i28;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i12 > 0) {
                linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i12, 8);
                iMin = Math.max(iMin, i12);
            }
            if (i13 > 0) {
                if (z3) {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i13, 8);
                } else {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i13, 8);
                }
                iMin = Math.min(iMin, i13);
            }
            if (i10 == 1) {
                if (z3) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else if (z9) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                }
                solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                z14 = z13;
                solverVariableCreateObjectVariable6 = solverVariableCreateObjectVariable6;
                z5 = z5;
                i12 = i12;
                i28 = i13;
                i29 = i29 == true ? 1 : 0;
            } else {
                if (i10 == 2) {
                    type = constraintAnchor.getType();
                    type2 = ConstraintAnchor.Type.TOP;
                    if (type != type2) {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                    }
                    SolverVariable solverVariable10 = solverVariableCreateObjectVariable2;
                    solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                    linearSystem.addConstraint(linearSystem.createRow().createRowDimensionRatio(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, solverVariable10, solverVariableCreateObjectVariable, f3));
                    z5 = z5;
                    z14 = false;
                } else {
                    solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                    z14 = z13;
                    z5 = true;
                }
                i28 = i13;
            }
            if (z12) {
                i14 = 0;
                i15 = 8;
                c2 = 2;
            } else {
                if (z9) {
                    if (zIsConnected) {
                        if (zIsConnected) {
                            i17 = 0;
                            if (!zIsConnected) {
                            }
                            z19 = z3;
                        } else {
                            i17 = 0;
                            if (!zIsConnected) {
                            }
                            z19 = z3;
                        }
                    } else if (zIsConnected) {
                        i17 = 0;
                        if (!zIsConnected) {
                        }
                        z19 = z3;
                    } else {
                        i17 = 0;
                        if (!zIsConnected) {
                        }
                        z19 = z3;
                    }
                    if (z19) {
                        return;
                    } else {
                        return;
                    }
                }
                c2 = 2;
                i14 = 0;
                i15 = 8;
            }
            if (i29 >= c2) {
            }
        }
        if (z6) {
            linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 3);
            if (i4 > 0) {
                linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i4, 8);
            }
            if (i5 < Integer.MAX_VALUE) {
                linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i5, 8);
            }
        } else {
            linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, i11);
        }
        z14 = z13;
        i12 = i8;
        if (z12) {
            i14 = 0;
            i15 = 8;
            c2 = 2;
        } else {
            if (z9) {
                if (zIsConnected) {
                    if (zIsConnected) {
                        i17 = 0;
                        if (!zIsConnected) {
                        }
                        z19 = z3;
                    } else {
                        i17 = 0;
                        if (!zIsConnected) {
                        }
                        z19 = z3;
                    }
                } else if (zIsConnected) {
                    i17 = 0;
                    if (!zIsConnected) {
                    }
                    z19 = z3;
                } else {
                    i17 = 0;
                    if (!zIsConnected) {
                    }
                    z19 = z3;
                }
                if (z19) {
                    return;
                } else {
                    return;
                }
            }
            c2 = 2;
            i14 = 0;
            i15 = 8;
        }
        if (i29 >= c2) {
        }
    }

    private boolean isChainHead(int i2) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i3 = i2 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.mListAnchors;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i3];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return (constraintAnchor4 == null || constraintAnchor4.mTarget == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i3 + 1]).mTarget) == null || constraintAnchor2.mTarget != constraintAnchor) ? false : true;
    }

    public void addChildrenToSolverByDependency(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet<ConstraintWidget> hashSet, int i2, boolean z2) {
        if (z2) {
            if (!hashSet.contains(this)) {
                return;
            }
            Optimizer.checkMatchParent(constraintWidgetContainer, linearSystem, this);
            hashSet.remove(this);
            addToSolver(linearSystem, constraintWidgetContainer.optimizeFor(64));
        }
        if (i2 == 0) {
            HashSet<ConstraintAnchor> dependents = this.mLeft.getDependents();
            if (dependents != null) {
                Iterator<ConstraintAnchor> it = dependents.iterator();
                while (it.hasNext()) {
                    it.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i2, true);
                }
            }
            HashSet<ConstraintAnchor> dependents2 = this.mRight.getDependents();
            if (dependents2 != null) {
                Iterator<ConstraintAnchor> it2 = dependents2.iterator();
                while (it2.hasNext()) {
                    it2.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i2, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> dependents3 = this.mTop.getDependents();
        if (dependents3 != null) {
            Iterator<ConstraintAnchor> it3 = dependents3.iterator();
            while (it3.hasNext()) {
                it3.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i2, true);
            }
        }
        HashSet<ConstraintAnchor> dependents4 = this.mBottom.getDependents();
        if (dependents4 != null) {
            Iterator<ConstraintAnchor> it4 = dependents4.iterator();
            while (it4.hasNext()) {
                it4.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i2, true);
            }
        }
        HashSet<ConstraintAnchor> dependents5 = this.mBaseline.getDependents();
        if (dependents5 != null) {
            Iterator<ConstraintAnchor> it5 = dependents5.iterator();
            while (it5.hasNext()) {
                it5.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i2, true);
            }
        }
    }

    public boolean addFirst() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    /* JADX WARN: Code duplicated, block: B:184:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:186:0x02dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:198:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:201:0x0301  */
    /* JADX WARN: Code duplicated, block: B:203:0x0304  */
    /* JADX WARN: Code duplicated, block: B:204:0x0306  */
    /* JADX WARN: Code duplicated, block: B:207:0x0323  */
    /* JADX WARN: Code duplicated, block: B:244:0x0427  */
    /* JADX WARN: Code duplicated, block: B:246:0x0440  */
    /* JADX WARN: Code duplicated, block: B:263:0x0492  */
    /* JADX WARN: Code duplicated, block: B:266:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:267:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:269:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:291:0x04df  */
    /* JADX WARN: Code duplicated, block: B:293:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:295:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:297:0x0506  */
    /* JADX WARN: Code duplicated, block: B:299:0x050a  */
    /* JADX WARN: Code duplicated, block: B:300:0x050e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0570  */
    /* JADX WARN: Code duplicated, block: B:308:0x0577  */
    /* JADX WARN: Code duplicated, block: B:310:0x057e  */
    /* JADX WARN: Code duplicated, block: B:311:0x058d  */
    /* JADX WARN: Code duplicated, block: B:312:0x0590  */
    /* JADX WARN: Code duplicated, block: B:315:0x05a8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34, types: [int] */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r13v40, types: [androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r50v0, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
    public void addToSolver(LinearSystem linearSystem, boolean z2) {
        boolean z3;
        boolean z4;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean z5;
        boolean zIsInVerticalChain;
        boolean z6;
        int i2;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        int i3;
        int i4;
        boolean z7;
        int i5;
        boolean z8;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z9;
        int i6;
        SolverVariable solverVariable3;
        boolean z10;
        int i7;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        SolverVariable solverVariable6;
        int i8;
        char c2;
        int i9;
        int i10;
        int i11;
        LinearSystem linearSystem2;
        ?? r27;
        VerticalWidgetRun verticalWidgetRun;
        boolean z11;
        HorizontalWidgetRun horizontalWidgetRun;
        int i12;
        int i13;
        boolean zIsInHorizontalChain;
        ?? r11;
        HorizontalWidgetRun horizontalWidgetRun2;
        VerticalWidgetRun verticalWidgetRun2;
        LinearSystem linearSystem3 = linearSystem;
        SolverVariable solverVariableCreateObjectVariable = linearSystem3.createObjectVariable(this.mLeft);
        SolverVariable solverVariableCreateObjectVariable2 = linearSystem3.createObjectVariable(this.mRight);
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem3.createObjectVariable(this.mTop);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem3.createObjectVariable(this.mBottom);
        SolverVariable solverVariableCreateObjectVariable5 = linearSystem3.createObjectVariable(this.mBaseline);
        ConstraintWidget constraintWidget3 = this.mParent;
        if (constraintWidget3 != null) {
            z4 = constraintWidget3 != null && constraintWidget3.mListDimensionBehaviors[0] == DimensionBehaviour.WRAP_CONTENT;
            z3 = constraintWidget3 != null && constraintWidget3.mListDimensionBehaviors[1] == DimensionBehaviour.WRAP_CONTENT;
        } else {
            z3 = false;
            z4 = false;
        }
        if (this.mVisibility == 8 && !hasDependencies()) {
            boolean[] zArr = this.mIsInBarrier;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z12 = this.resolvedHorizontal;
        if (z12 || this.resolvedVertical) {
            if (z12) {
                linearSystem3.addEquality(solverVariableCreateObjectVariable, this.mX);
                linearSystem3.addEquality(solverVariableCreateObjectVariable2, this.mX + this.mWidth);
                if (z4 && (constraintWidget2 = this.mParent) != null) {
                    if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                        constraintWidgetContainer.addVerticalWrapMinVariable(this.mLeft);
                        constraintWidgetContainer.addHorizontalWrapMaxVariable(this.mRight);
                    } else {
                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget2.mRight), solverVariableCreateObjectVariable2, 0, 5);
                    }
                }
            }
            if (this.resolvedVertical) {
                linearSystem3.addEquality(solverVariableCreateObjectVariable3, this.mY);
                linearSystem3.addEquality(solverVariableCreateObjectVariable4, this.mY + this.mHeight);
                if (this.mBaseline.hasDependents()) {
                    linearSystem3.addEquality(solverVariableCreateObjectVariable5, this.mY + this.mBaselineDistance);
                }
                if (z3 && (constraintWidget = this.mParent) != null) {
                    if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget;
                        constraintWidgetContainer2.addVerticalWrapMinVariable(this.mTop);
                        constraintWidgetContainer2.addVerticalWrapMaxVariable(this.mBottom);
                    } else {
                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget.mBottom), solverVariableCreateObjectVariable4, 0, 5);
                    }
                }
            }
            if (this.resolvedHorizontal && this.resolvedVertical) {
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
                return;
            }
        }
        Metrics metrics = LinearSystem.sMetrics;
        if (metrics != null) {
            metrics.widgets++;
        }
        if (!z2 || (horizontalWidgetRun2 = this.horizontalRun) == null || (verticalWidgetRun2 = this.verticalRun) == null) {
            z5 = true;
        } else {
            DependencyNode dependencyNode = horizontalWidgetRun2.start;
            z5 = true;
            if (dependencyNode.resolved && horizontalWidgetRun2.end.resolved && verticalWidgetRun2.start.resolved && verticalWidgetRun2.end.resolved) {
                if (metrics != null) {
                    metrics.graphSolved++;
                }
                linearSystem3.addEquality(solverVariableCreateObjectVariable, dependencyNode.value);
                linearSystem3.addEquality(solverVariableCreateObjectVariable2, this.horizontalRun.end.value);
                linearSystem3.addEquality(solverVariableCreateObjectVariable3, this.verticalRun.start.value);
                linearSystem3.addEquality(solverVariableCreateObjectVariable4, this.verticalRun.end.value);
                linearSystem3.addEquality(solverVariableCreateObjectVariable5, this.verticalRun.baseline.value);
                if (this.mParent != null) {
                    if (z4 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable2, 0, 8);
                    }
                    if (z3 && this.isTerminalWidget[1] && !isInVerticalChain()) {
                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mBottom), solverVariableCreateObjectVariable4, 0, 8);
                    }
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
                return;
            }
        }
        if (metrics != null) {
            metrics.linearSolved++;
        }
        if (this.mParent != null) {
            if (isChainHead(0)) {
                ((ConstraintWidgetContainer) this.mParent).addChain(this, 0);
                zIsInHorizontalChain = z5;
                r11 = zIsInHorizontalChain;
            } else {
                zIsInHorizontalChain = isInHorizontalChain();
                r11 = z5;
            }
            if (isChainHead(r11)) {
                ((ConstraintWidgetContainer) this.mParent).addChain(this, r11);
                zIsInVerticalChain = true;
            } else {
                zIsInVerticalChain = isInVerticalChain();
            }
            if (!zIsInHorizontalChain && z4 && this.mVisibility != 8 && this.mLeft.mTarget == null && this.mRight.mTarget == null) {
                linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable2, 0, 1);
            }
            if (!zIsInVerticalChain && z3 && this.mVisibility != 8 && this.mTop.mTarget == null && this.mBottom.mTarget == null && this.mBaseline == null) {
                linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mBottom), solverVariableCreateObjectVariable4, 0, 1);
            }
            z6 = zIsInHorizontalChain;
        } else {
            zIsInVerticalChain = false;
            z6 = false;
        }
        int i14 = this.mWidth;
        int i15 = this.mMinWidth;
        if (i14 >= i15) {
            i15 = i14;
        }
        int i16 = this.mHeight;
        int i17 = this.mMinHeight;
        if (i16 >= i17) {
            i17 = i16;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour4 = DimensionBehaviour.MATCH_CONSTRAINT;
        SolverVariable solverVariable7 = solverVariableCreateObjectVariable4;
        boolean z13 = dimensionBehaviour3 != dimensionBehaviour4;
        DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[1];
        boolean z14 = dimensionBehaviour5 != dimensionBehaviour4;
        boolean z15 = zIsInVerticalChain;
        int i18 = this.mDimensionRatioSide;
        this.mResolvedDimensionRatioSide = i18;
        int i19 = i15;
        float f2 = this.mDimensionRatio;
        this.mResolvedDimensionRatio = f2;
        int i20 = this.mMatchConstraintDefaultWidth;
        int i21 = this.mMatchConstraintDefaultHeight;
        if (f2 > 0.0f) {
            i2 = i17;
            if (this.mVisibility != 8) {
                int i22 = (dimensionBehaviour3 == dimensionBehaviour4 && i20 == 0) ? 3 : i20;
                int i23 = (dimensionBehaviour5 == dimensionBehaviour4 && i21 == 0) ? 3 : i21;
                if (dimensionBehaviour3 == dimensionBehaviour4 && dimensionBehaviour5 == dimensionBehaviour4 && i22 == 3) {
                    solverVariable = solverVariableCreateObjectVariable2;
                    i13 = i23;
                    if (i13 == 3) {
                        setupDimensionRatio(z4, z3, z13, z14);
                    }
                    i3 = i22;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                    i4 = i13;
                    z7 = true;
                    int[] iArr = this.mResolvedMatchConstraintDefault;
                    iArr[0] = i3;
                    iArr[1] = i4;
                    this.mResolvedHasRatio = z7;
                    if (z7) {
                        int i24 = this.mResolvedDimensionRatioSide;
                        i5 = -1;
                        boolean z16 = i24 != 0 || i24 == -1;
                        if (z7 || !((i12 = this.mResolvedDimensionRatioSide) == 1 || i12 == i5)) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        dimensionBehaviour = this.mListDimensionBehaviors[0];
                        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof ConstraintWidgetContainer)) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        if (z9) {
                            i6 = 0;
                        } else {
                            i6 = i19;
                        }
                        boolean z17 = !this.mCenter.isConnected();
                        boolean[] zArr2 = this.mIsInBarrier;
                        solverVariable3 = solverVariableCreateObjectVariable3;
                        boolean z18 = zArr2[0];
                        boolean z19 = zArr2[1];
                        if (this.mHorizontalResolution == 2 && !this.resolvedHorizontal) {
                            if (z2 && (horizontalWidgetRun = this.horizontalRun) != null) {
                                DependencyNode dependencyNode2 = horizontalWidgetRun.start;
                                z11 = z7;
                                if (dependencyNode2.resolved && horizontalWidgetRun.end.resolved) {
                                    if (z2) {
                                        linearSystem3.addEquality(solverVariableCreateObjectVariable, dependencyNode2.value);
                                        SolverVariable solverVariable8 = solverVariable;
                                        linearSystem3.addEquality(solverVariable8, this.horizontalRun.end.value);
                                        if (this.mParent != null && z4 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                                            linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), solverVariable8, 0, 8);
                                        }
                                        solverVariable = solverVariable8;
                                    }
                                    z10 = z11;
                                }
                                if (z2 || (verticalWidgetRun = this.verticalRun) == null) {
                                    solverVariable4 = solverVariable3;
                                    solverVariable5 = solverVariable7;
                                    solverVariable6 = solverVariable2;
                                    i8 = 0;
                                    c2 = 1;
                                    i9 = 8;
                                    i10 = 1;
                                } else {
                                    DependencyNode dependencyNode3 = verticalWidgetRun.start;
                                    if (dependencyNode3.resolved && verticalWidgetRun.end.resolved) {
                                        int i25 = dependencyNode3.value;
                                        solverVariable4 = solverVariable3;
                                        linearSystem3.addEquality(solverVariable4, i25);
                                        solverVariable5 = solverVariable7;
                                        linearSystem3.addEquality(solverVariable5, this.verticalRun.end.value);
                                        solverVariable6 = solverVariable2;
                                        linearSystem3.addEquality(solverVariable6, this.verticalRun.baseline.value);
                                        ConstraintWidget constraintWidget4 = this.mParent;
                                        if (constraintWidget4 == null || z15 || !z3) {
                                            i8 = 0;
                                            c2 = 1;
                                        } else {
                                            c2 = 1;
                                            if (this.isTerminalWidget[1]) {
                                                i8 = 0;
                                                i9 = 8;
                                                linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget4.mBottom), solverVariable5, 0, 8);
                                            } else {
                                                i8 = 0;
                                            }
                                            i10 = i8;
                                        }
                                        i9 = 8;
                                        i10 = i8;
                                    } else {
                                        solverVariable4 = solverVariable3;
                                        solverVariable5 = solverVariable7;
                                        solverVariable6 = solverVariable2;
                                        i8 = 0;
                                        c2 = 1;
                                        i9 = 8;
                                        i10 = 1;
                                    }
                                }
                                if (this.mVerticalResolution == 2) {
                                    i11 = i8;
                                } else {
                                    i11 = i10;
                                }
                                if (i11 == 0 && !this.resolvedVertical) {
                                    ?? r9 = (this.mListDimensionBehaviors[c2] == dimensionBehaviour2 && (this instanceof ConstraintWidgetContainer)) ? c2 : i8;
                                    int i26 = r9 != 0 ? i8 : i2;
                                    ConstraintWidget constraintWidget5 = this.mParent;
                                    SolverVariable solverVariableCreateObjectVariable6 = constraintWidget5 != null ? linearSystem3.createObjectVariable(constraintWidget5.mBottom) : null;
                                    ConstraintWidget constraintWidget6 = this.mParent;
                                    SolverVariable solverVariableCreateObjectVariable7 = constraintWidget6 != null ? linearSystem3.createObjectVariable(constraintWidget6.mTop) : null;
                                    if (this.mBaselineDistance <= 0) {
                                        r27 = z17;
                                        if (this.mVisibility == i9) {
                                            if (this.mBaseline.mTarget != null) {
                                                linearSystem3.addEquality(solverVariable6, solverVariable4, getBaselineDistance(), i9);
                                                linearSystem3.addEquality(solverVariable6, linearSystem3.createObjectVariable(this.mBaseline.mTarget), i8, i9);
                                                if (z3) {
                                                    linearSystem3.addGreaterThan(solverVariableCreateObjectVariable6, linearSystem3.createObjectVariable(this.mBottom), i8, 5);
                                                }
                                                r27 = i8;
                                            } else if (this.mVisibility == i9) {
                                                linearSystem3.addEquality(solverVariable6, solverVariable4, i8, i9);
                                                r27 = z17;
                                            } else {
                                                linearSystem3.addEquality(solverVariable6, solverVariable4, getBaselineDistance(), i9);
                                                r27 = z17;
                                            }
                                        }
                                    } else if (this.mBaseline.mTarget != null) {
                                        linearSystem3.addEquality(solverVariable6, solverVariable4, getBaselineDistance(), i9);
                                        linearSystem3.addEquality(solverVariable6, linearSystem3.createObjectVariable(this.mBaseline.mTarget), i8, i9);
                                        if (z3) {
                                            linearSystem3.addGreaterThan(solverVariableCreateObjectVariable6, linearSystem3.createObjectVariable(this.mBottom), i8, 5);
                                        }
                                        r27 = i8;
                                    } else if (this.mVisibility == i9) {
                                        linearSystem3.addEquality(solverVariable6, solverVariable4, i8, i9);
                                        r27 = z17;
                                    } else {
                                        linearSystem3.addEquality(solverVariable6, solverVariable4, getBaselineDistance(), i9);
                                        r27 = z17;
                                    }
                                    boolean z20 = this.isTerminalWidget[c2];
                                    DimensionBehaviour[] dimensionBehaviourArr2 = this.mListDimensionBehaviors;
                                    char c3 = c2;
                                    int i27 = i8;
                                    applyConstraints(linearSystem, false, z3, z4, z20, solverVariableCreateObjectVariable7, solverVariableCreateObjectVariable6, dimensionBehaviourArr2[c2], r9, this.mTop, this.mBottom, this.mY, i26, this.mMinHeight, this.mMaxDimension[c3], this.mVerticalBiasPercent, z8, dimensionBehaviourArr2[i27] == dimensionBehaviour4 ? c3 : i27, z15, z6, z19, i4, i7, this.mMatchConstraintMinHeight, this.mMatchConstraintMaxHeight, this.mMatchConstraintPercentHeight, r27);
                                }
                                if (!z10) {
                                    linearSystem2 = linearSystem;
                                } else if (this.mResolvedDimensionRatioSide == 1) {
                                    linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                                    linearSystem2 = linearSystem;
                                } else {
                                    linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                                    linearSystem2 = linearSystem;
                                }
                                if (this.mCenter.isConnected()) {
                                    linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                                }
                                this.resolvedHorizontal = false;
                                this.resolvedVertical = false;
                            }
                            z11 = z7;
                            SolverVariable solverVariable9 = solverVariable;
                            ConstraintWidget constraintWidget7 = this.mParent;
                            SolverVariable solverVariableCreateObjectVariable8 = constraintWidget7 != null ? linearSystem3.createObjectVariable(constraintWidget7.mRight) : null;
                            ConstraintWidget constraintWidget8 = this.mParent;
                            SolverVariable solverVariableCreateObjectVariable9 = constraintWidget8 != null ? linearSystem3.createObjectVariable(constraintWidget8.mLeft) : null;
                            boolean z21 = this.isTerminalWidget[0];
                            DimensionBehaviour[] dimensionBehaviourArr3 = this.mListDimensionBehaviors;
                            DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr3[0];
                            z3 = z3;
                            SolverVariable solverVariable10 = solverVariableCreateObjectVariable8;
                            z4 = z4;
                            ConstraintAnchor constraintAnchor = this.mLeft;
                            boolean z22 = z16;
                            ConstraintAnchor constraintAnchor2 = this.mRight;
                            int i28 = this.mX;
                            int i29 = this.mMinWidth;
                            int i30 = this.mMaxDimension[0];
                            float f3 = this.mHorizontalBiasPercent;
                            boolean z23 = dimensionBehaviourArr3[1] == dimensionBehaviour4;
                            solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                            dimensionBehaviour4 = dimensionBehaviour4;
                            solverVariable2 = solverVariable2;
                            z6 = z6;
                            solverVariable7 = solverVariable7;
                            z15 = z15;
                            dimensionBehaviour2 = dimensionBehaviour2;
                            solverVariable = solverVariable9;
                            solverVariable3 = solverVariable3;
                            i7 = i3;
                            z10 = z11;
                            linearSystem3 = linearSystem;
                            applyConstraints(linearSystem3, true, z4, z3, z21, solverVariableCreateObjectVariable9, solverVariable10, dimensionBehaviour6, z9, constraintAnchor, constraintAnchor2, i28, i6, i29, i30, f3, z22, z23, z6, z15, z18, i7, i4, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z17);
                            if (z2) {
                                solverVariable4 = solverVariable3;
                                solverVariable5 = solverVariable7;
                                solverVariable6 = solverVariable2;
                                i8 = 0;
                                c2 = 1;
                                i9 = 8;
                                i10 = 1;
                            } else {
                                solverVariable4 = solverVariable3;
                                solverVariable5 = solverVariable7;
                                solverVariable6 = solverVariable2;
                                i8 = 0;
                                c2 = 1;
                                i9 = 8;
                                i10 = 1;
                            }
                            if (this.mVerticalResolution == 2) {
                                i11 = i8;
                            } else {
                                i11 = i10;
                            }
                            if (i11 == 0) {
                            }
                            if (!z10) {
                                linearSystem2 = linearSystem;
                            } else if (this.mResolvedDimensionRatioSide == 1) {
                                linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                                linearSystem2 = linearSystem;
                            } else {
                                linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                                linearSystem2 = linearSystem;
                            }
                            if (this.mCenter.isConnected()) {
                                linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                            }
                            this.resolvedHorizontal = false;
                            this.resolvedVertical = false;
                        }
                        solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                        z10 = z7;
                        dimensionBehaviour4 = dimensionBehaviour4;
                        solverVariable2 = solverVariable2;
                        z3 = z3;
                        dimensionBehaviour2 = dimensionBehaviour2;
                        z4 = z4;
                        i7 = i3;
                        if (z2) {
                            solverVariable4 = solverVariable3;
                            solverVariable5 = solverVariable7;
                            solverVariable6 = solverVariable2;
                            i8 = 0;
                            c2 = 1;
                            i9 = 8;
                            i10 = 1;
                        } else {
                            solverVariable4 = solverVariable3;
                            solverVariable5 = solverVariable7;
                            solverVariable6 = solverVariable2;
                            i8 = 0;
                            c2 = 1;
                            i9 = 8;
                            i10 = 1;
                        }
                        if (this.mVerticalResolution == 2) {
                            i11 = i8;
                        } else {
                            i11 = i10;
                        }
                        if (i11 == 0) {
                        }
                        if (!z10) {
                            linearSystem2 = linearSystem;
                        } else if (this.mResolvedDimensionRatioSide == 1) {
                            linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                            linearSystem2 = linearSystem;
                        } else {
                            linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                            linearSystem2 = linearSystem;
                        }
                        if (this.mCenter.isConnected()) {
                            linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                        }
                        this.resolvedHorizontal = false;
                        this.resolvedVertical = false;
                    }
                    i5 = -1;
                    if (z7) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    dimensionBehaviour = this.mListDimensionBehaviors[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i6 = 0;
                    } else {
                        i6 = i19;
                    }
                    boolean z110 = !this.mCenter.isConnected();
                    boolean[] zArr3 = this.mIsInBarrier;
                    solverVariable3 = solverVariableCreateObjectVariable3;
                    boolean z111 = zArr3[0];
                    boolean z112 = zArr3[1];
                    if (this.mHorizontalResolution == 2) {
                        solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                        z10 = z7;
                        dimensionBehaviour4 = dimensionBehaviour4;
                        solverVariable2 = solverVariable2;
                        z3 = z3;
                        dimensionBehaviour2 = dimensionBehaviour2;
                        z4 = z4;
                        i7 = i3;
                    } else {
                        solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                        z10 = z7;
                        dimensionBehaviour4 = dimensionBehaviour4;
                        solverVariable2 = solverVariable2;
                        z3 = z3;
                        dimensionBehaviour2 = dimensionBehaviour2;
                        z4 = z4;
                        i7 = i3;
                    }
                    if (z2) {
                        solverVariable4 = solverVariable3;
                        solverVariable5 = solverVariable7;
                        solverVariable6 = solverVariable2;
                        i8 = 0;
                        c2 = 1;
                        i9 = 8;
                        i10 = 1;
                    } else {
                        solverVariable4 = solverVariable3;
                        solverVariable5 = solverVariable7;
                        solverVariable6 = solverVariable2;
                        i8 = 0;
                        c2 = 1;
                        i9 = 8;
                        i10 = 1;
                    }
                    if (this.mVerticalResolution == 2) {
                        i11 = i8;
                    } else {
                        i11 = i10;
                    }
                    if (i11 == 0) {
                    }
                    if (!z10) {
                        linearSystem2 = linearSystem;
                    } else if (this.mResolvedDimensionRatioSide == 1) {
                        linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                        linearSystem2 = linearSystem;
                    } else {
                        linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                        linearSystem2 = linearSystem;
                    }
                    if (this.mCenter.isConnected()) {
                        linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                    }
                    this.resolvedHorizontal = false;
                    this.resolvedVertical = false;
                }
                solverVariable = solverVariableCreateObjectVariable2;
                i13 = i23;
                if (dimensionBehaviour3 == dimensionBehaviour4 && i22 == 3) {
                    this.mResolvedDimensionRatioSide = 0;
                    i19 = (int) (f2 * i16);
                    if (dimensionBehaviour5 != dimensionBehaviour4) {
                        i3 = 4;
                        solverVariable2 = solverVariableCreateObjectVariable5;
                        i4 = i13;
                    } else {
                        i3 = i22;
                        solverVariable2 = solverVariableCreateObjectVariable5;
                        i4 = i13;
                        z7 = true;
                    }
                } else {
                    if (dimensionBehaviour5 == dimensionBehaviour4 && i13 == 3) {
                        this.mResolvedDimensionRatioSide = 1;
                        if (i18 == -1) {
                            this.mResolvedDimensionRatio = 1.0f / f2;
                        }
                        int i31 = (int) (this.mResolvedDimensionRatio * i14);
                        if (dimensionBehaviour3 != dimensionBehaviour4) {
                            i4 = 4;
                            solverVariable2 = solverVariableCreateObjectVariable5;
                            i2 = i31;
                            i3 = i22;
                        } else {
                            i2 = i31;
                        }
                    }
                    i3 = i22;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                    i4 = i13;
                    z7 = true;
                }
                int[] iArr2 = this.mResolvedMatchConstraintDefault;
                iArr2[0] = i3;
                iArr2[1] = i4;
                this.mResolvedHasRatio = z7;
                if (z7) {
                    int i210 = this.mResolvedDimensionRatioSide;
                    i5 = -1;
                    if (i210 != 0) {
                    }
                    if (z7) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    dimensionBehaviour = this.mListDimensionBehaviors[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i6 = 0;
                    } else {
                        i6 = i19;
                    }
                    boolean z113 = !this.mCenter.isConnected();
                    boolean[] zArr4 = this.mIsInBarrier;
                    solverVariable3 = solverVariableCreateObjectVariable3;
                    boolean z114 = zArr4[0];
                    boolean z115 = zArr4[1];
                    if (this.mHorizontalResolution == 2) {
                        solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                        z10 = z7;
                        dimensionBehaviour4 = dimensionBehaviour4;
                        solverVariable2 = solverVariable2;
                        z3 = z3;
                        dimensionBehaviour2 = dimensionBehaviour2;
                        z4 = z4;
                        i7 = i3;
                    } else {
                        solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                        z10 = z7;
                        dimensionBehaviour4 = dimensionBehaviour4;
                        solverVariable2 = solverVariable2;
                        z3 = z3;
                        dimensionBehaviour2 = dimensionBehaviour2;
                        z4 = z4;
                        i7 = i3;
                    }
                    if (z2) {
                        solverVariable4 = solverVariable3;
                        solverVariable5 = solverVariable7;
                        solverVariable6 = solverVariable2;
                        i8 = 0;
                        c2 = 1;
                        i9 = 8;
                        i10 = 1;
                    } else {
                        solverVariable4 = solverVariable3;
                        solverVariable5 = solverVariable7;
                        solverVariable6 = solverVariable2;
                        i8 = 0;
                        c2 = 1;
                        i9 = 8;
                        i10 = 1;
                    }
                    if (this.mVerticalResolution == 2) {
                        i11 = i8;
                    } else {
                        i11 = i10;
                    }
                    if (i11 == 0) {
                    }
                    if (!z10) {
                        linearSystem2 = linearSystem;
                    } else if (this.mResolvedDimensionRatioSide == 1) {
                        linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                        linearSystem2 = linearSystem;
                    } else {
                        linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                        linearSystem2 = linearSystem;
                    }
                    if (this.mCenter.isConnected()) {
                        linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                    }
                    this.resolvedHorizontal = false;
                    this.resolvedVertical = false;
                }
                i5 = -1;
                if (z7) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                dimensionBehaviour = this.mListDimensionBehaviors[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i6 = 0;
                } else {
                    i6 = i19;
                }
                boolean z116 = !this.mCenter.isConnected();
                boolean[] zArr5 = this.mIsInBarrier;
                solverVariable3 = solverVariableCreateObjectVariable3;
                boolean z117 = zArr5[0];
                boolean z118 = zArr5[1];
                if (this.mHorizontalResolution == 2) {
                    solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                    z10 = z7;
                    dimensionBehaviour4 = dimensionBehaviour4;
                    solverVariable2 = solverVariable2;
                    z3 = z3;
                    dimensionBehaviour2 = dimensionBehaviour2;
                    z4 = z4;
                    i7 = i3;
                } else {
                    solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                    z10 = z7;
                    dimensionBehaviour4 = dimensionBehaviour4;
                    solverVariable2 = solverVariable2;
                    z3 = z3;
                    dimensionBehaviour2 = dimensionBehaviour2;
                    z4 = z4;
                    i7 = i3;
                }
                if (z2) {
                    solverVariable4 = solverVariable3;
                    solverVariable5 = solverVariable7;
                    solverVariable6 = solverVariable2;
                    i8 = 0;
                    c2 = 1;
                    i9 = 8;
                    i10 = 1;
                } else {
                    solverVariable4 = solverVariable3;
                    solverVariable5 = solverVariable7;
                    solverVariable6 = solverVariable2;
                    i8 = 0;
                    c2 = 1;
                    i9 = 8;
                    i10 = 1;
                }
                if (this.mVerticalResolution == 2) {
                    i11 = i8;
                } else {
                    i11 = i10;
                }
                if (i11 == 0) {
                }
                if (!z10) {
                    linearSystem2 = linearSystem;
                } else if (this.mResolvedDimensionRatioSide == 1) {
                    linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                    linearSystem2 = linearSystem;
                } else {
                    linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                    linearSystem2 = linearSystem;
                }
                if (this.mCenter.isConnected()) {
                    linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
            }
            z7 = false;
            int[] iArr3 = this.mResolvedMatchConstraintDefault;
            iArr3[0] = i3;
            iArr3[1] = i4;
            this.mResolvedHasRatio = z7;
            if (z7) {
                int i211 = this.mResolvedDimensionRatioSide;
                i5 = -1;
                if (i211 != 0) {
                }
                if (z7) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                dimensionBehaviour = this.mListDimensionBehaviors[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i6 = 0;
                } else {
                    i6 = i19;
                }
                boolean z119 = !this.mCenter.isConnected();
                boolean[] zArr6 = this.mIsInBarrier;
                solverVariable3 = solverVariableCreateObjectVariable3;
                boolean z1110 = zArr6[0];
                boolean z1111 = zArr6[1];
                if (this.mHorizontalResolution == 2) {
                    solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                    z10 = z7;
                    dimensionBehaviour4 = dimensionBehaviour4;
                    solverVariable2 = solverVariable2;
                    z3 = z3;
                    dimensionBehaviour2 = dimensionBehaviour2;
                    z4 = z4;
                    i7 = i3;
                } else {
                    solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                    z10 = z7;
                    dimensionBehaviour4 = dimensionBehaviour4;
                    solverVariable2 = solverVariable2;
                    z3 = z3;
                    dimensionBehaviour2 = dimensionBehaviour2;
                    z4 = z4;
                    i7 = i3;
                }
                if (z2) {
                    solverVariable4 = solverVariable3;
                    solverVariable5 = solverVariable7;
                    solverVariable6 = solverVariable2;
                    i8 = 0;
                    c2 = 1;
                    i9 = 8;
                    i10 = 1;
                } else {
                    solverVariable4 = solverVariable3;
                    solverVariable5 = solverVariable7;
                    solverVariable6 = solverVariable2;
                    i8 = 0;
                    c2 = 1;
                    i9 = 8;
                    i10 = 1;
                }
                if (this.mVerticalResolution == 2) {
                    i11 = i8;
                } else {
                    i11 = i10;
                }
                if (i11 == 0) {
                }
                if (!z10) {
                    linearSystem2 = linearSystem;
                } else if (this.mResolvedDimensionRatioSide == 1) {
                    linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                    linearSystem2 = linearSystem;
                } else {
                    linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                    linearSystem2 = linearSystem;
                }
                if (this.mCenter.isConnected()) {
                    linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
            }
            i5 = -1;
            if (z7) {
                z8 = false;
            } else {
                z8 = false;
            }
            dimensionBehaviour = this.mListDimensionBehaviors[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                i6 = 0;
            } else {
                i6 = i19;
            }
            boolean z1112 = !this.mCenter.isConnected();
            boolean[] zArr7 = this.mIsInBarrier;
            solverVariable3 = solverVariableCreateObjectVariable3;
            boolean z1113 = zArr7[0];
            boolean z1114 = zArr7[1];
            if (this.mHorizontalResolution == 2) {
                solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                z10 = z7;
                dimensionBehaviour4 = dimensionBehaviour4;
                solverVariable2 = solverVariable2;
                z3 = z3;
                dimensionBehaviour2 = dimensionBehaviour2;
                z4 = z4;
                i7 = i3;
            } else {
                solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                z10 = z7;
                dimensionBehaviour4 = dimensionBehaviour4;
                solverVariable2 = solverVariable2;
                z3 = z3;
                dimensionBehaviour2 = dimensionBehaviour2;
                z4 = z4;
                i7 = i3;
            }
            if (z2) {
                solverVariable4 = solverVariable3;
                solverVariable5 = solverVariable7;
                solverVariable6 = solverVariable2;
                i8 = 0;
                c2 = 1;
                i9 = 8;
                i10 = 1;
            } else {
                solverVariable4 = solverVariable3;
                solverVariable5 = solverVariable7;
                solverVariable6 = solverVariable2;
                i8 = 0;
                c2 = 1;
                i9 = 8;
                i10 = 1;
            }
            if (this.mVerticalResolution == 2) {
                i11 = i8;
            } else {
                i11 = i10;
            }
            if (i11 == 0) {
            }
            if (!z10) {
                linearSystem2 = linearSystem;
            } else if (this.mResolvedDimensionRatioSide == 1) {
                linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                linearSystem2 = linearSystem;
            } else {
                linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                linearSystem2 = linearSystem;
            }
            if (this.mCenter.isConnected()) {
                linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
            }
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
        i2 = i17;
        solverVariable = solverVariableCreateObjectVariable2;
        solverVariable2 = solverVariableCreateObjectVariable5;
        i3 = i20;
        i4 = i21;
        z7 = false;
        int[] iArr4 = this.mResolvedMatchConstraintDefault;
        iArr4[0] = i3;
        iArr4[1] = i4;
        this.mResolvedHasRatio = z7;
        if (z7) {
            int i212 = this.mResolvedDimensionRatioSide;
            i5 = -1;
            if (i212 != 0) {
            }
            if (z7) {
                z8 = false;
            } else {
                z8 = false;
            }
            dimensionBehaviour = this.mListDimensionBehaviors[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                i6 = 0;
            } else {
                i6 = i19;
            }
            boolean z1115 = !this.mCenter.isConnected();
            boolean[] zArr8 = this.mIsInBarrier;
            solverVariable3 = solverVariableCreateObjectVariable3;
            boolean z1116 = zArr8[0];
            boolean z1117 = zArr8[1];
            if (this.mHorizontalResolution == 2) {
                solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                z10 = z7;
                dimensionBehaviour4 = dimensionBehaviour4;
                solverVariable2 = solverVariable2;
                z3 = z3;
                dimensionBehaviour2 = dimensionBehaviour2;
                z4 = z4;
                i7 = i3;
            } else {
                solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
                z10 = z7;
                dimensionBehaviour4 = dimensionBehaviour4;
                solverVariable2 = solverVariable2;
                z3 = z3;
                dimensionBehaviour2 = dimensionBehaviour2;
                z4 = z4;
                i7 = i3;
            }
            if (z2) {
                solverVariable4 = solverVariable3;
                solverVariable5 = solverVariable7;
                solverVariable6 = solverVariable2;
                i8 = 0;
                c2 = 1;
                i9 = 8;
                i10 = 1;
            } else {
                solverVariable4 = solverVariable3;
                solverVariable5 = solverVariable7;
                solverVariable6 = solverVariable2;
                i8 = 0;
                c2 = 1;
                i9 = 8;
                i10 = 1;
            }
            if (this.mVerticalResolution == 2) {
                i11 = i8;
            } else {
                i11 = i10;
            }
            if (i11 == 0) {
            }
            if (!z10) {
                linearSystem2 = linearSystem;
            } else if (this.mResolvedDimensionRatioSide == 1) {
                linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
                linearSystem2 = linearSystem;
            } else {
                linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
                linearSystem2 = linearSystem;
            }
            if (this.mCenter.isConnected()) {
                linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
            }
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
        i5 = -1;
        if (z7) {
            z8 = false;
        } else {
            z8 = false;
        }
        dimensionBehaviour = this.mListDimensionBehaviors[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (z9) {
            i6 = 0;
        } else {
            i6 = i19;
        }
        boolean z1118 = !this.mCenter.isConnected();
        boolean[] zArr9 = this.mIsInBarrier;
        solverVariable3 = solverVariableCreateObjectVariable3;
        boolean z1119 = zArr9[0];
        boolean z11110 = zArr9[1];
        if (this.mHorizontalResolution == 2) {
            solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
            z10 = z7;
            dimensionBehaviour4 = dimensionBehaviour4;
            solverVariable2 = solverVariable2;
            z3 = z3;
            dimensionBehaviour2 = dimensionBehaviour2;
            z4 = z4;
            i7 = i3;
        } else {
            solverVariableCreateObjectVariable = solverVariableCreateObjectVariable;
            z10 = z7;
            dimensionBehaviour4 = dimensionBehaviour4;
            solverVariable2 = solverVariable2;
            z3 = z3;
            dimensionBehaviour2 = dimensionBehaviour2;
            z4 = z4;
            i7 = i3;
        }
        if (z2) {
            solverVariable4 = solverVariable3;
            solverVariable5 = solverVariable7;
            solverVariable6 = solverVariable2;
            i8 = 0;
            c2 = 1;
            i9 = 8;
            i10 = 1;
        } else {
            solverVariable4 = solverVariable3;
            solverVariable5 = solverVariable7;
            solverVariable6 = solverVariable2;
            i8 = 0;
            c2 = 1;
            i9 = 8;
            i10 = 1;
        }
        if (this.mVerticalResolution == 2) {
            i11 = i8;
        } else {
            i11 = i10;
        }
        if (i11 == 0) {
        }
        if (!z10) {
            linearSystem2 = linearSystem;
        } else if (this.mResolvedDimensionRatioSide == 1) {
            linearSystem.addRatio(solverVariable5, solverVariable4, solverVariable, solverVariableCreateObjectVariable, this.mResolvedDimensionRatio, 8);
            linearSystem2 = linearSystem;
        } else {
            linearSystem.addRatio(solverVariable, solverVariableCreateObjectVariable, solverVariable5, solverVariable4, this.mResolvedDimensionRatio, 8);
            linearSystem2 = linearSystem;
        }
        if (this.mCenter.isConnected()) {
            linearSystem2.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
        }
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
    }

    public boolean allowedInBarrier() {
        return this.mVisibility != 8;
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        connect(type, constraintWidget, type2, 0);
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i2) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z2;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 != type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                if (type2 == type6 || type2 == ConstraintAnchor.Type.RIGHT) {
                    connect(type6, constraintWidget, type2, 0);
                    connect(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                    getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
                    return;
                }
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.TOP;
                if (type2 == type7 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    connect(type7, constraintWidget, type2, 0);
                    connect(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.LEFT;
            ConstraintAnchor anchor = getAnchor(type8);
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.RIGHT;
            ConstraintAnchor anchor2 = getAnchor(type9);
            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
            ConstraintAnchor anchor3 = getAnchor(type10);
            ConstraintAnchor.Type type11 = ConstraintAnchor.Type.BOTTOM;
            ConstraintAnchor anchor4 = getAnchor(type11);
            boolean z3 = true;
            if ((anchor == null || !anchor.isConnected()) && (anchor2 == null || !anchor2.isConnected())) {
                connect(type8, constraintWidget, type8, 0);
                connect(type9, constraintWidget, type9, 0);
                z2 = true;
            } else {
                z2 = false;
            }
            if ((anchor3 == null || !anchor3.isConnected()) && (anchor4 == null || !anchor4.isConnected())) {
                connect(type10, constraintWidget, type10, 0);
                connect(type11, constraintWidget, type11, 0);
            } else {
                z3 = false;
            }
            if (z2 && z3) {
                getAnchor(type5).connect(constraintWidget.getAnchor(type5), 0);
                return;
            }
            if (z2) {
                ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                getAnchor(type12).connect(constraintWidget.getAnchor(type12), 0);
                return;
            } else {
                if (z3) {
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                    getAnchor(type13).connect(constraintWidget.getAnchor(type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor anchor5 = getAnchor(type4);
            ConstraintAnchor anchor6 = constraintWidget.getAnchor(type2);
            ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.RIGHT);
            anchor5.connect(anchor6, 0);
            anchor7.connect(anchor6, 0);
            getAnchor(type14).connect(anchor6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor anchor8 = constraintWidget.getAnchor(type2);
            getAnchor(type3).connect(anchor8, 0);
            getAnchor(ConstraintAnchor.Type.BOTTOM).connect(anchor8, 0);
            getAnchor(type15).connect(anchor8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            getAnchor(type16).connect(constraintWidget.getAnchor(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            getAnchor(type17).connect(constraintWidget.getAnchor(type17), 0);
            getAnchor(type14).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            getAnchor(type18).connect(constraintWidget.getAnchor(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            getAnchor(type19).connect(constraintWidget.getAnchor(type19), 0);
            getAnchor(type15).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        ConstraintAnchor anchor9 = getAnchor(type);
        ConstraintAnchor anchor10 = constraintWidget.getAnchor(type2);
        if (anchor9.isValidConnection(anchor10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor anchor11 = getAnchor(ConstraintAnchor.Type.TOP);
                ConstraintAnchor anchor12 = getAnchor(ConstraintAnchor.Type.BOTTOM);
                if (anchor11 != null) {
                    anchor11.reset();
                }
                if (anchor12 != null) {
                    anchor12.reset();
                }
                i2 = 0;
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor anchor13 = getAnchor(type20);
                if (anchor13 != null) {
                    anchor13.reset();
                }
                ConstraintAnchor anchor14 = getAnchor(type5);
                if (anchor14.getTarget() != anchor10) {
                    anchor14.reset();
                }
                ConstraintAnchor opposite = getAnchor(type).getOpposite();
                ConstraintAnchor anchor15 = getAnchor(type15);
                if (anchor15.isConnected()) {
                    opposite.reset();
                    anchor15.reset();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor anchor16 = getAnchor(type5);
                if (anchor16.getTarget() != anchor10) {
                    anchor16.reset();
                }
                ConstraintAnchor opposite2 = getAnchor(type).getOpposite();
                ConstraintAnchor anchor17 = getAnchor(type14);
                if (anchor17.isConnected()) {
                    opposite2.reset();
                    anchor17.reset();
                }
            }
            anchor9.connect(anchor10, i2);
        }
    }

    public void connect(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i2) {
        if (constraintAnchor.getOwner() == this) {
            connect(constraintAnchor.getType(), constraintAnchor2.getOwner(), constraintAnchor2.getType(), i2);
        }
    }

    public void connectCircularConstraint(ConstraintWidget constraintWidget, float f2, int i2) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        immediateConnect(type, constraintWidget, type, i2, 0);
        this.mCircleConstraintAngle = f2;
    }

    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        this.mHorizontalResolution = constraintWidget.mHorizontalResolution;
        this.mVerticalResolution = constraintWidget.mVerticalResolution;
        this.mMatchConstraintDefaultWidth = constraintWidget.mMatchConstraintDefaultWidth;
        this.mMatchConstraintDefaultHeight = constraintWidget.mMatchConstraintDefaultHeight;
        int[] iArr = this.mResolvedMatchConstraintDefault;
        int[] iArr2 = constraintWidget.mResolvedMatchConstraintDefault;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.mMatchConstraintMinWidth = constraintWidget.mMatchConstraintMinWidth;
        this.mMatchConstraintMaxWidth = constraintWidget.mMatchConstraintMaxWidth;
        this.mMatchConstraintMinHeight = constraintWidget.mMatchConstraintMinHeight;
        this.mMatchConstraintMaxHeight = constraintWidget.mMatchConstraintMaxHeight;
        this.mMatchConstraintPercentHeight = constraintWidget.mMatchConstraintPercentHeight;
        this.mIsWidthWrapContent = constraintWidget.mIsWidthWrapContent;
        this.mIsHeightWrapContent = constraintWidget.mIsHeightWrapContent;
        this.mResolvedDimensionRatioSide = constraintWidget.mResolvedDimensionRatioSide;
        this.mResolvedDimensionRatio = constraintWidget.mResolvedDimensionRatio;
        int[] iArr3 = constraintWidget.mMaxDimension;
        this.mMaxDimension = Arrays.copyOf(iArr3, iArr3.length);
        this.mCircleConstraintAngle = constraintWidget.mCircleConstraintAngle;
        this.hasBaseline = constraintWidget.hasBaseline;
        this.inPlaceholder = constraintWidget.inPlaceholder;
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mListDimensionBehaviors = (DimensionBehaviour[]) Arrays.copyOf(this.mListDimensionBehaviors, 2);
        this.mParent = this.mParent == null ? null : map.get(constraintWidget.mParent);
        this.mWidth = constraintWidget.mWidth;
        this.mHeight = constraintWidget.mHeight;
        this.mDimensionRatio = constraintWidget.mDimensionRatio;
        this.mDimensionRatioSide = constraintWidget.mDimensionRatioSide;
        this.mX = constraintWidget.mX;
        this.mY = constraintWidget.mY;
        this.mRelX = constraintWidget.mRelX;
        this.mRelY = constraintWidget.mRelY;
        this.mOffsetX = constraintWidget.mOffsetX;
        this.mOffsetY = constraintWidget.mOffsetY;
        this.mBaselineDistance = constraintWidget.mBaselineDistance;
        this.mMinWidth = constraintWidget.mMinWidth;
        this.mMinHeight = constraintWidget.mMinHeight;
        this.mHorizontalBiasPercent = constraintWidget.mHorizontalBiasPercent;
        this.mVerticalBiasPercent = constraintWidget.mVerticalBiasPercent;
        this.mCompanionWidget = constraintWidget.mCompanionWidget;
        this.mContainerItemSkip = constraintWidget.mContainerItemSkip;
        this.mVisibility = constraintWidget.mVisibility;
        this.mDebugName = constraintWidget.mDebugName;
        this.mType = constraintWidget.mType;
        this.mDistToTop = constraintWidget.mDistToTop;
        this.mDistToLeft = constraintWidget.mDistToLeft;
        this.mDistToRight = constraintWidget.mDistToRight;
        this.mDistToBottom = constraintWidget.mDistToBottom;
        this.mLeftHasCentered = constraintWidget.mLeftHasCentered;
        this.mRightHasCentered = constraintWidget.mRightHasCentered;
        this.mTopHasCentered = constraintWidget.mTopHasCentered;
        this.mBottomHasCentered = constraintWidget.mBottomHasCentered;
        this.mHorizontalWrapVisited = constraintWidget.mHorizontalWrapVisited;
        this.mVerticalWrapVisited = constraintWidget.mVerticalWrapVisited;
        this.mHorizontalChainStyle = constraintWidget.mHorizontalChainStyle;
        this.mVerticalChainStyle = constraintWidget.mVerticalChainStyle;
        this.mHorizontalChainFixedPosition = constraintWidget.mHorizontalChainFixedPosition;
        this.mVerticalChainFixedPosition = constraintWidget.mVerticalChainFixedPosition;
        float[] fArr = this.mWeight;
        float[] fArr2 = constraintWidget.mWeight;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.mListNextMatchConstraintsWidget;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.mListNextMatchConstraintsWidget;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.mNextChainWidget;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.mNextChainWidget;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.mHorizontalNextWidget;
        this.mHorizontalNextWidget = constraintWidget2 == null ? null : map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.mVerticalNextWidget;
        this.mVerticalNextWidget = constraintWidget3 != null ? map.get(constraintWidget3) : null;
    }

    public void createObjectVariables(LinearSystem linearSystem) {
        linearSystem.createObjectVariable(this.mLeft);
        linearSystem.createObjectVariable(this.mTop);
        linearSystem.createObjectVariable(this.mRight);
        linearSystem.createObjectVariable(this.mBottom);
        if (this.mBaselineDistance > 0) {
            linearSystem.createObjectVariable(this.mBaseline);
        }
    }

    public void ensureMeasureRequested() {
        this.mMeasureRequested = true;
    }

    public void ensureWidgetRuns() {
        if (this.horizontalRun == null) {
            this.horizontalRun = new HorizontalWidgetRun(this);
        }
        if (this.verticalRun == null) {
            this.verticalRun = new VerticalWidgetRun(this);
        }
    }

    public ConstraintAnchor getAnchor(ConstraintAnchor.Type type) {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[type.ordinal()]) {
            case 1:
                return this.mLeft;
            case 2:
                return this.mTop;
            case 3:
                return this.mRight;
            case 4:
                return this.mBottom;
            case 5:
                return this.mBaseline;
            case 6:
                return this.mCenter;
            case 7:
                return this.mCenterX;
            case 8:
                return this.mCenterY;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public ArrayList<ConstraintAnchor> getAnchors() {
        return this.mAnchors;
    }

    public int getBaselineDistance() {
        return this.mBaselineDistance;
    }

    public float getBiasPercent(int i2) {
        if (i2 == 0) {
            return this.mHorizontalBiasPercent;
        }
        if (i2 == 1) {
            return this.mVerticalBiasPercent;
        }
        return -1.0f;
    }

    public int getBottom() {
        return getY() + this.mHeight;
    }

    public Object getCompanionWidget() {
        return this.mCompanionWidget;
    }

    public int getContainerItemSkip() {
        return this.mContainerItemSkip;
    }

    public String getDebugName() {
        return this.mDebugName;
    }

    public DimensionBehaviour getDimensionBehaviour(int i2) {
        if (i2 == 0) {
            return getHorizontalDimensionBehaviour();
        }
        if (i2 == 1) {
            return getVerticalDimensionBehaviour();
        }
        return null;
    }

    public float getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getDimensionRatioSide() {
        return this.mDimensionRatioSide;
    }

    public boolean getHasBaseline() {
        return this.hasBaseline;
    }

    public int getHeight() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mHeight;
    }

    public float getHorizontalBiasPercent() {
        return this.mHorizontalBiasPercent;
    }

    public ConstraintWidget getHorizontalChainControlWidget() {
        if (!isInHorizontalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor target = anchor == null ? null : anchor.getTarget();
            ConstraintWidget owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor target2 = owner == null ? null : owner.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
            if (target2 == null || target2.getOwner() == constraintWidget) {
                constraintWidget = owner;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public int getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public DimensionBehaviour getHorizontalDimensionBehaviour() {
        return this.mListDimensionBehaviors[0];
    }

    public int getHorizontalMargin() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        int i2 = constraintAnchor != null ? constraintAnchor.mMargin : 0;
        ConstraintAnchor constraintAnchor2 = this.mRight;
        return constraintAnchor2 != null ? i2 + constraintAnchor2.mMargin : i2;
    }

    public int getLastHorizontalMeasureSpec() {
        return this.mLastHorizontalMeasureSpec;
    }

    public int getLastVerticalMeasureSpec() {
        return this.mLastVerticalMeasureSpec;
    }

    public int getLeft() {
        return getX();
    }

    public int getLength(int i2) {
        if (i2 == 0) {
            return getWidth();
        }
        if (i2 == 1) {
            return getHeight();
        }
        return 0;
    }

    public int getMaxHeight() {
        return this.mMaxDimension[1];
    }

    public int getMaxWidth() {
        return this.mMaxDimension[0];
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public ConstraintWidget getNextChainMember(int i2) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i2 != 0) {
            if (i2 == 1 && (constraintAnchor2 = (constraintAnchor = this.mBottom).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public int getOptimizerWrapHeight() {
        int iMax = this.mHeight;
        if (this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            if (this.mMatchConstraintDefaultHeight == 1) {
                iMax = Math.max(this.mMatchConstraintMinHeight, iMax);
            } else {
                iMax = this.mMatchConstraintMinHeight;
                if (iMax > 0) {
                    this.mHeight = iMax;
                } else {
                    iMax = 0;
                }
            }
            int i2 = this.mMatchConstraintMaxHeight;
            if (i2 > 0 && i2 < iMax) {
                return i2;
            }
        }
        return iMax;
    }

    public int getOptimizerWrapWidth() {
        int i2 = this.mWidth;
        int iMax = 0;
        if (this.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.mMatchConstraintDefaultWidth == 1) {
            iMax = Math.max(this.mMatchConstraintMinWidth, i2);
        } else {
            int i3 = this.mMatchConstraintMinWidth;
            if (i3 > 0) {
                this.mWidth = i3;
                iMax = i3;
            }
        }
        int i4 = this.mMatchConstraintMaxWidth;
        return (i4 <= 0 || i4 >= iMax) ? iMax : i4;
    }

    public ConstraintWidget getParent() {
        return this.mParent;
    }

    public ConstraintWidget getPreviousChainMember(int i2) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i2 != 0) {
            if (i2 == 1 && (constraintAnchor2 = (constraintAnchor = this.mTop).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mLeft;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public int getRelativePositioning(int i2) {
        if (i2 == 0) {
            return this.mRelX;
        }
        if (i2 == 1) {
            return this.mRelY;
        }
        return 0;
    }

    public int getRight() {
        return getX() + this.mWidth;
    }

    public int getRootX() {
        return this.mX + this.mOffsetX;
    }

    public int getRootY() {
        return this.mY + this.mOffsetY;
    }

    public WidgetRun getRun(int i2) {
        if (i2 == 0) {
            return this.horizontalRun;
        }
        if (i2 == 1) {
            return this.verticalRun;
        }
        return null;
    }

    public int getTop() {
        return getY();
    }

    public String getType() {
        return this.mType;
    }

    public float getVerticalBiasPercent() {
        return this.mVerticalBiasPercent;
    }

    public ConstraintWidget getVerticalChainControlWidget() {
        if (!isInVerticalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.TOP);
            ConstraintAnchor target = anchor == null ? null : anchor.getTarget();
            ConstraintWidget owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor target2 = owner == null ? null : owner.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
            if (target2 == null || target2.getOwner() == constraintWidget) {
                constraintWidget = owner;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public int getVerticalChainStyle() {
        return this.mVerticalChainStyle;
    }

    public DimensionBehaviour getVerticalDimensionBehaviour() {
        return this.mListDimensionBehaviors[1];
    }

    public int getVerticalMargin() {
        int i2 = this.mLeft != null ? this.mTop.mMargin : 0;
        return this.mRight != null ? i2 + this.mBottom.mMargin : i2;
    }

    public int getVisibility() {
        return this.mVisibility;
    }

    public int getWidth() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mWidth;
    }

    public int getX() {
        ConstraintWidget constraintWidget = this.mParent;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.mX : ((ConstraintWidgetContainer) constraintWidget).mPaddingLeft + this.mX;
    }

    public int getY() {
        ConstraintWidget constraintWidget = this.mParent;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.mY : ((ConstraintWidgetContainer) constraintWidget).mPaddingTop + this.mY;
    }

    public boolean hasBaseline() {
        return this.hasBaseline;
    }

    public boolean hasDanglingDimension(int i2) {
        if (i2 == 0) {
            return (this.mLeft.mTarget != null ? 1 : 0) + (this.mRight.mTarget != null ? 1 : 0) < 2;
        }
        return ((this.mTop.mTarget != null ? 1 : 0) + (this.mBottom.mTarget != null ? 1 : 0)) + (this.mBaseline.mTarget != null ? 1 : 0) < 2;
    }

    public boolean hasDependencies() {
        int size = this.mAnchors.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.mAnchors.get(i2).hasDependents()) {
                return true;
            }
        }
        return false;
    }

    public void immediateConnect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i2, int i3) {
        getAnchor(type).connect(constraintWidget.getAnchor(type2), i2, i3, true);
    }

    public boolean isHeightWrapContent() {
        return this.mIsHeightWrapContent;
    }

    public boolean isInHorizontalChain() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public boolean isInPlaceholder() {
        return this.inPlaceholder;
    }

    public boolean isInVerticalChain() {
        ConstraintAnchor constraintAnchor = this.mTop;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mBottom;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public boolean isInVirtualLayout() {
        return this.mInVirtuaLayout;
    }

    public boolean isMeasureRequested() {
        return this.mMeasureRequested && this.mVisibility != 8;
    }

    public boolean isResolvedHorizontally() {
        if (this.resolvedHorizontal) {
            return true;
        }
        return this.mLeft.hasFinalValue() && this.mRight.hasFinalValue();
    }

    public boolean isResolvedVertically() {
        if (this.resolvedVertical) {
            return true;
        }
        return this.mTop.hasFinalValue() && this.mBottom.hasFinalValue();
    }

    public boolean isRoot() {
        return this.mParent == null;
    }

    public boolean isSpreadHeight() {
        return this.mMatchConstraintDefaultHeight == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinHeight == 0 && this.mMatchConstraintMaxHeight == 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isSpreadWidth() {
        return this.mMatchConstraintDefaultWidth == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinWidth == 0 && this.mMatchConstraintMaxWidth == 0 && this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isWidthWrapContent() {
        return this.mIsWidthWrapContent;
    }

    public boolean oppositeDimensionDependsOn(int i2) {
        char c2 = i2 == 0 ? (char) 1 : (char) 0;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[i2];
        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[c2];
        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3;
    }

    public boolean oppositeDimensionsTied() {
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = 0.0f;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        float f2 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f2;
        this.mVerticalBiasPercent = f2;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.mCompanionWidget = null;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mType = null;
        this.mHorizontalWrapVisited = false;
        this.mVerticalWrapVisited = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mHorizontalChainFixedPosition = false;
        this.mVerticalChainFixedPosition = false;
        float[] fArr = this.mWeight;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] iArr = this.mMaxDimension;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
        this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.mResolvedHasRatio = false;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mGroupsToSolver = false;
        boolean[] zArr = this.isTerminalWidget;
        zArr[0] = true;
        zArr[1] = true;
        this.mInVirtuaLayout = false;
        boolean[] zArr2 = this.mIsInBarrier;
        zArr2[0] = false;
        zArr2[1] = false;
        this.mMeasureRequested = true;
    }

    public void resetAllConstraints() {
        resetAnchors();
        setVerticalBiasPercent(DEFAULT_BIAS);
        setHorizontalBiasPercent(DEFAULT_BIAS);
    }

    public void resetAnchor(ConstraintAnchor constraintAnchor) {
        if (getParent() != null && (getParent() instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        ConstraintAnchor anchor = getAnchor(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor anchor2 = getAnchor(ConstraintAnchor.Type.RIGHT);
        ConstraintAnchor anchor3 = getAnchor(ConstraintAnchor.Type.TOP);
        ConstraintAnchor anchor4 = getAnchor(ConstraintAnchor.Type.BOTTOM);
        ConstraintAnchor anchor5 = getAnchor(ConstraintAnchor.Type.CENTER);
        ConstraintAnchor anchor6 = getAnchor(ConstraintAnchor.Type.CENTER_X);
        ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.CENTER_Y);
        if (constraintAnchor == anchor5) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor.reset();
                anchor2.reset();
            }
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor6) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget().getOwner() == anchor2.getTarget().getOwner()) {
                anchor.reset();
                anchor2.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor7) {
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget().getOwner() == anchor4.getTarget().getOwner()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor || constraintAnchor == anchor2) {
            if (anchor.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor5.reset();
            }
        } else if ((constraintAnchor == anchor3 || constraintAnchor == anchor4) && anchor3.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
            anchor5.reset();
        }
        constraintAnchor.reset();
    }

    public void resetAnchors() {
        ConstraintWidget parent = getParent();
        if (parent != null && (parent instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        int size = this.mAnchors.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mAnchors.get(i2).reset();
        }
    }

    public void resetFinalResolution() {
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        int size = this.mAnchors.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mAnchors.get(i2).resetFinalResolution();
        }
    }

    public void resetSolverVariables(Cache cache) {
        this.mLeft.resetSolverVariable(cache);
        this.mTop.resetSolverVariable(cache);
        this.mRight.resetSolverVariable(cache);
        this.mBottom.resetSolverVariable(cache);
        this.mBaseline.resetSolverVariable(cache);
        this.mCenter.resetSolverVariable(cache);
        this.mCenterX.resetSolverVariable(cache);
        this.mCenterY.resetSolverVariable(cache);
    }

    public void setBaselineDistance(int i2) {
        this.mBaselineDistance = i2;
        this.hasBaseline = i2 > 0;
    }

    public void setCompanionWidget(Object obj) {
        this.mCompanionWidget = obj;
    }

    public void setContainerItemSkip(int i2) {
        if (i2 >= 0) {
            this.mContainerItemSkip = i2;
        } else {
            this.mContainerItemSkip = 0;
        }
    }

    public void setDebugName(String str) {
        this.mDebugName = str;
    }

    public void setDebugSolverName(LinearSystem linearSystem, String str) {
        this.mDebugName = str;
        SolverVariable solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mLeft);
        SolverVariable solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mTop);
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(this.mRight);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(this.mBottom);
        solverVariableCreateObjectVariable.setName(str + ".left");
        solverVariableCreateObjectVariable2.setName(str + ".top");
        solverVariableCreateObjectVariable3.setName(str + ".right");
        solverVariableCreateObjectVariable4.setName(str + ".bottom");
        linearSystem.createObjectVariable(this.mBaseline).setName(str + ".baseline");
    }

    public void setDimension(int i2, int i3) {
        this.mWidth = i2;
        int i4 = this.mMinWidth;
        if (i2 < i4) {
            this.mWidth = i4;
        }
        this.mHeight = i3;
        int i5 = this.mMinHeight;
        if (i3 < i5) {
            this.mHeight = i5;
        }
    }

    public void setDimensionRatio(float f2, int i2) {
        this.mDimensionRatio = f2;
        this.mDimensionRatioSide = i2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void setDimensionRatio(String str) {
        float fAbs;
        int i2 = 0;
        if (str == null || str.length() == 0) {
            this.mDimensionRatio = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i3 = 0;
        int i4 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i3 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i4 = i3;
            i3 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i3);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i2;
                }
            } else {
                String strSubstring3 = str.substring(i3, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i2;
                } else {
                    float f2 = Float.parseFloat(strSubstring3);
                    float f3 = Float.parseFloat(strSubstring4);
                    if (f2 <= 0.0f || f3 <= 0.0f) {
                        fAbs = i2;
                    } else {
                        fAbs = i4 == 1 ? Math.abs(f3 / f2) : Math.abs(f2 / f3);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i2 = (fAbs > i2 ? 1 : (fAbs == i2 ? 0 : -1));
        if (i2 > 0) {
            this.mDimensionRatio = fAbs;
            this.mDimensionRatioSide = i4;
        }
    }

    public void setFinalBaseline(int i2) {
        if (this.hasBaseline) {
            int i3 = i2 - this.mBaselineDistance;
            int i4 = this.mHeight + i3;
            this.mY = i3;
            this.mTop.setFinalValue(i3);
            this.mBottom.setFinalValue(i4);
            this.mBaseline.setFinalValue(i2);
            this.resolvedVertical = true;
        }
    }

    public void setFinalFrame(int i2, int i3, int i4, int i5, int i6, int i7) {
        setFrame(i2, i3, i4, i5);
        setBaselineDistance(i6);
        if (i7 == 0) {
            this.resolvedHorizontal = true;
            this.resolvedVertical = false;
        } else if (i7 == 1) {
            this.resolvedHorizontal = false;
            this.resolvedVertical = true;
        } else if (i7 == 2) {
            this.resolvedHorizontal = true;
            this.resolvedVertical = true;
        } else {
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
    }

    public void setFinalHorizontal(int i2, int i3) {
        this.mLeft.setFinalValue(i2);
        this.mRight.setFinalValue(i3);
        this.mX = i2;
        this.mWidth = i3 - i2;
        this.resolvedHorizontal = true;
    }

    public void setFinalLeft(int i2) {
        this.mLeft.setFinalValue(i2);
        this.mX = i2;
    }

    public void setFinalTop(int i2) {
        this.mTop.setFinalValue(i2);
        this.mY = i2;
    }

    public void setFinalVertical(int i2, int i3) {
        this.mTop.setFinalValue(i2);
        this.mBottom.setFinalValue(i3);
        this.mY = i2;
        this.mHeight = i3 - i2;
        if (this.hasBaseline) {
            this.mBaseline.setFinalValue(i2 + this.mBaselineDistance);
        }
        this.resolvedVertical = true;
    }

    public void setFrame(int i2, int i3, int i4) {
        if (i4 == 0) {
            setHorizontalDimension(i2, i3);
        } else if (i4 == 1) {
            setVerticalDimension(i2, i3);
        }
    }

    public void setFrame(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8 = i4 - i2;
        int i9 = i5 - i3;
        this.mX = i2;
        this.mY = i3;
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i8 < (i7 = this.mWidth)) {
            i8 = i7;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i9 < (i6 = this.mHeight)) {
            i9 = i6;
        }
        this.mWidth = i8;
        this.mHeight = i9;
        int i10 = this.mMinHeight;
        if (i9 < i10) {
            this.mHeight = i10;
        }
        int i11 = this.mMinWidth;
        if (i8 < i11) {
            this.mWidth = i11;
        }
    }

    public void setGoneMargin(ConstraintAnchor.Type type, int i2) {
        int i3 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[type.ordinal()];
        if (i3 == 1) {
            this.mLeft.mGoneMargin = i2;
            return;
        }
        if (i3 == 2) {
            this.mTop.mGoneMargin = i2;
        } else if (i3 == 3) {
            this.mRight.mGoneMargin = i2;
        } else {
            if (i3 != 4) {
                return;
            }
            this.mBottom.mGoneMargin = i2;
        }
    }

    public void setHasBaseline(boolean z2) {
        this.hasBaseline = z2;
    }

    public void setHeight(int i2) {
        this.mHeight = i2;
        int i3 = this.mMinHeight;
        if (i2 < i3) {
            this.mHeight = i3;
        }
    }

    public void setHeightWrapContent(boolean z2) {
        this.mIsHeightWrapContent = z2;
    }

    public void setHorizontalBiasPercent(float f2) {
        this.mHorizontalBiasPercent = f2;
    }

    public void setHorizontalChainStyle(int i2) {
        this.mHorizontalChainStyle = i2;
    }

    public void setHorizontalDimension(int i2, int i3) {
        this.mX = i2;
        int i4 = i3 - i2;
        this.mWidth = i4;
        int i5 = this.mMinWidth;
        if (i4 < i5) {
            this.mWidth = i5;
        }
    }

    public void setHorizontalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[0] = dimensionBehaviour;
    }

    public void setHorizontalMatchStyle(int i2, int i3, int i4, float f2) {
        this.mMatchConstraintDefaultWidth = i2;
        this.mMatchConstraintMinWidth = i3;
        if (i4 == Integer.MAX_VALUE) {
            i4 = 0;
        }
        this.mMatchConstraintMaxWidth = i4;
        this.mMatchConstraintPercentWidth = f2;
        if (f2 <= 0.0f || f2 >= 1.0f || i2 != 0) {
            return;
        }
        this.mMatchConstraintDefaultWidth = 2;
    }

    public void setHorizontalWeight(float f2) {
        this.mWeight[0] = f2;
    }

    public void setInBarrier(int i2, boolean z2) {
        this.mIsInBarrier[i2] = z2;
    }

    public void setInPlaceholder(boolean z2) {
        this.inPlaceholder = z2;
    }

    public void setInVirtualLayout(boolean z2) {
        this.mInVirtuaLayout = z2;
    }

    public void setLastMeasureSpec(int i2, int i3) {
        this.mLastHorizontalMeasureSpec = i2;
        this.mLastVerticalMeasureSpec = i3;
        setMeasureRequested(false);
    }

    public void setLength(int i2, int i3) {
        if (i3 == 0) {
            setWidth(i2);
        } else if (i3 == 1) {
            setHeight(i2);
        }
    }

    public void setMaxHeight(int i2) {
        this.mMaxDimension[1] = i2;
    }

    public void setMaxWidth(int i2) {
        this.mMaxDimension[0] = i2;
    }

    public void setMeasureRequested(boolean z2) {
        this.mMeasureRequested = z2;
    }

    public void setMinHeight(int i2) {
        if (i2 < 0) {
            this.mMinHeight = 0;
        } else {
            this.mMinHeight = i2;
        }
    }

    public void setMinWidth(int i2) {
        if (i2 < 0) {
            this.mMinWidth = 0;
        } else {
            this.mMinWidth = i2;
        }
    }

    public void setOffset(int i2, int i3) {
        this.mOffsetX = i2;
        this.mOffsetY = i3;
    }

    public void setOrigin(int i2, int i3) {
        this.mX = i2;
        this.mY = i3;
    }

    public void setParent(ConstraintWidget constraintWidget) {
        this.mParent = constraintWidget;
    }

    public void setRelativePositioning(int i2, int i3) {
        if (i3 == 0) {
            this.mRelX = i2;
        } else if (i3 == 1) {
            this.mRelY = i2;
        }
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setVerticalBiasPercent(float f2) {
        this.mVerticalBiasPercent = f2;
    }

    public void setVerticalChainStyle(int i2) {
        this.mVerticalChainStyle = i2;
    }

    public void setVerticalDimension(int i2, int i3) {
        this.mY = i2;
        int i4 = i3 - i2;
        this.mHeight = i4;
        int i5 = this.mMinHeight;
        if (i4 < i5) {
            this.mHeight = i5;
        }
    }

    public void setVerticalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[1] = dimensionBehaviour;
    }

    public void setVerticalMatchStyle(int i2, int i3, int i4, float f2) {
        this.mMatchConstraintDefaultHeight = i2;
        this.mMatchConstraintMinHeight = i3;
        if (i4 == Integer.MAX_VALUE) {
            i4 = 0;
        }
        this.mMatchConstraintMaxHeight = i4;
        this.mMatchConstraintPercentHeight = f2;
        if (f2 <= 0.0f || f2 >= 1.0f || i2 != 0) {
            return;
        }
        this.mMatchConstraintDefaultHeight = 2;
    }

    public void setVerticalWeight(float f2) {
        this.mWeight[1] = f2;
    }

    public void setVisibility(int i2) {
        this.mVisibility = i2;
    }

    public void setWidth(int i2) {
        this.mWidth = i2;
        int i3 = this.mMinWidth;
        if (i2 < i3) {
            this.mWidth = i3;
        }
    }

    public void setWidthWrapContent(boolean z2) {
        this.mIsWidthWrapContent = z2;
    }

    public void setX(int i2) {
        this.mX = i2;
    }

    public void setY(int i2) {
        this.mY = i2;
    }

    public void setupDimensionRatio(boolean z2, boolean z3, boolean z4, boolean z5) {
        if (this.mResolvedDimensionRatioSide == -1) {
            if (z4 && !z5) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (!z4 && z5) {
                this.mResolvedDimensionRatioSide = 1;
                if (this.mDimensionRatioSide == -1) {
                    this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                }
            }
        }
        if (this.mResolvedDimensionRatioSide == 0 && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
            this.mResolvedDimensionRatioSide = 1;
        } else if (this.mResolvedDimensionRatioSide == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
            this.mResolvedDimensionRatioSide = 0;
        }
        if (this.mResolvedDimensionRatioSide == -1 && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected())) {
            if (this.mTop.isConnected() && this.mBottom.isConnected()) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
        if (this.mResolvedDimensionRatioSide == -1) {
            int i2 = this.mMatchConstraintMinWidth;
            if (i2 > 0 && this.mMatchConstraintMinHeight == 0) {
                this.mResolvedDimensionRatioSide = 0;
            } else {
                if (i2 != 0 || this.mMatchConstraintMinHeight <= 0) {
                    return;
                }
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mType != null ? G$$ExternalSyntheticOutline0.m(new StringBuilder("type: "), this.mType, " ") : "");
        sb.append(this.mDebugName != null ? G$$ExternalSyntheticOutline0.m(new StringBuilder("id: "), this.mDebugName, " ") : "");
        sb.append("(");
        sb.append(this.mX);
        sb.append(", ");
        sb.append(this.mY);
        sb.append(") - (");
        sb.append(this.mWidth);
        sb.append(" x ");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.mHeight, sb);
    }

    public void updateFromRuns(boolean z2, boolean z3) {
        int i2;
        int i3;
        boolean zIsResolved = z2 & this.horizontalRun.isResolved();
        boolean zIsResolved2 = z3 & this.verticalRun.isResolved();
        HorizontalWidgetRun horizontalWidgetRun = this.horizontalRun;
        int i4 = horizontalWidgetRun.start.value;
        VerticalWidgetRun verticalWidgetRun = this.verticalRun;
        int i5 = verticalWidgetRun.start.value;
        int i6 = horizontalWidgetRun.end.value;
        int i7 = verticalWidgetRun.end.value;
        int i8 = i7 - i5;
        if (i6 - i4 < 0 || i8 < 0 || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE) {
            i6 = 0;
            i4 = 0;
            i7 = 0;
            i5 = 0;
        }
        int i9 = i6 - i4;
        int i10 = i7 - i5;
        if (zIsResolved) {
            this.mX = i4;
        }
        if (zIsResolved2) {
            this.mY = i5;
        }
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        if (zIsResolved) {
            if (this.mListDimensionBehaviors[0] == DimensionBehaviour.FIXED && i9 < (i3 = this.mWidth)) {
                i9 = i3;
            }
            this.mWidth = i9;
            int i11 = this.mMinWidth;
            if (i9 < i11) {
                this.mWidth = i11;
            }
        }
        if (zIsResolved2) {
            if (this.mListDimensionBehaviors[1] == DimensionBehaviour.FIXED && i10 < (i2 = this.mHeight)) {
                i10 = i2;
            }
            this.mHeight = i10;
            int i12 = this.mMinHeight;
            if (i10 < i12) {
                this.mHeight = i12;
            }
        }
    }

    public void updateFromSolver(LinearSystem linearSystem, boolean z2) {
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int objectVariableValue = linearSystem.getObjectVariableValue(this.mLeft);
        int objectVariableValue2 = linearSystem.getObjectVariableValue(this.mTop);
        int objectVariableValue3 = linearSystem.getObjectVariableValue(this.mRight);
        int objectVariableValue4 = linearSystem.getObjectVariableValue(this.mBottom);
        if (z2 && (horizontalWidgetRun = this.horizontalRun) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun.start;
            if (dependencyNode.resolved) {
                DependencyNode dependencyNode2 = horizontalWidgetRun.end;
                if (dependencyNode2.resolved) {
                    objectVariableValue = dependencyNode.value;
                    objectVariableValue3 = dependencyNode2.value;
                }
            }
        }
        if (z2 && (verticalWidgetRun = this.verticalRun) != null) {
            DependencyNode dependencyNode3 = verticalWidgetRun.start;
            if (dependencyNode3.resolved) {
                DependencyNode dependencyNode4 = verticalWidgetRun.end;
                if (dependencyNode4.resolved) {
                    objectVariableValue2 = dependencyNode3.value;
                    objectVariableValue4 = dependencyNode4.value;
                }
            }
        }
        int i2 = objectVariableValue4 - objectVariableValue2;
        if (objectVariableValue3 - objectVariableValue < 0 || i2 < 0 || objectVariableValue == Integer.MIN_VALUE || objectVariableValue == Integer.MAX_VALUE || objectVariableValue2 == Integer.MIN_VALUE || objectVariableValue2 == Integer.MAX_VALUE || objectVariableValue3 == Integer.MIN_VALUE || objectVariableValue3 == Integer.MAX_VALUE || objectVariableValue4 == Integer.MIN_VALUE || objectVariableValue4 == Integer.MAX_VALUE) {
            objectVariableValue = 0;
            objectVariableValue4 = 0;
            objectVariableValue2 = 0;
            objectVariableValue3 = 0;
        }
        setFrame(objectVariableValue, objectVariableValue2, objectVariableValue3, objectVariableValue4);
    }
}
