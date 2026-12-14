package com.amazon.rds.loader;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.IntRange;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.meridian.loader.MeridianLoader;
import com.amazon.rds.R;
import com.amazon.rds.scrim.RDSScrim;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: RDSFullScreenLoader.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\b\b\u0001\u0010\u0018\u001a\u00020\rJ\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/amazon/rds/loader/RDSFullScreenLoader;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defaultType", "Lcom/amazon/meridian/loader/MeridianLoader$Type;", "defaultSize", "Lcom/amazon/meridian/loader/MeridianLoader$Size;", "defaultPercentage", "", "defaultShowPercentageText", "", "loader", "Lcom/amazon/meridian/loader/MeridianLoader;", "setLoaderProperties", "", "addComponent", "view", "Landroid/view/View;", "setPercentage", "percentage", "setShowPercentageText", "showPercentageText", "setSize", MetricsConfigurationConstants.SIZE_KEY, "setType", "type", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSFullScreenLoader extends FrameLayout {
    private AttributeSet attrs;
    private final int defaultPercentage;
    private final boolean defaultShowPercentageText;
    private final MeridianLoader.Size defaultSize;
    private final MeridianLoader.Type defaultType;
    private MeridianLoader loader;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSFullScreenLoader(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSFullScreenLoader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.defaultType = MeridianLoader.Type.CIRCULAR;
        this.defaultSize = MeridianLoader.Size.LARGE;
        this.defaultPercentage = -1;
        this.loader = new MeridianLoader(context, attributeSet);
        setLoaderProperties();
        addComponent(new RDSScrim(context, this.attrs));
        addComponent(this.loader);
        setOnClickListener(new RDSFullScreenLoader$$ExternalSyntheticLambda0());
    }

    public /* synthetic */ RDSFullScreenLoader(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(View view) {
    }

    private final void addComponent(View view) {
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.amazon.meridian.loader.MeridianLoader$Type] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.amazon.meridian.loader.MeridianLoader$Size] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.amazon.meridian.loader.MeridianLoader$Size] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, com.amazon.meridian.loader.MeridianLoader$Type] */
    private final void setLoaderProperties() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = this.defaultType;
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = this.defaultSize;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, R.styleable.RDSFullScreenLoader);
        for (?? r8 : MeridianLoader.Type.values()) {
            if (r8.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSFullScreenLoader_rdsLoaderType, this.defaultType.getValue())) {
                ref$ObjectRef.element = r8;
                for (?? r6 : MeridianLoader.Size.values()) {
                    if (r6.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSFullScreenLoader_rdsLoaderSize, this.defaultSize.getValue())) {
                        ref$ObjectRef2.element = r6;
                        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.RDSFullScreenLoader_rdsLoaderPercentage, this.defaultPercentage);
                        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RDSFullScreenLoader_rdsLoaderShowPercentageText, this.defaultShowPercentageText);
                        typedArrayObtainStyledAttributes.recycle();
                        setType((MeridianLoader.Type) ref$ObjectRef.element);
                        setSize((MeridianLoader.Size) ref$ObjectRef2.element);
                        setPercentage(i2);
                        setShowPercentageText(z2);
                        return;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void setPercentage(@IntRange(from = 0, to = 100) int percentage) {
        this.loader.setPercentage(percentage);
    }

    public final void setShowPercentageText(boolean showPercentageText) {
        this.loader.setShowPercentageText(showPercentageText);
    }

    public final void setSize(MeridianLoader.Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.loader.setSize(size);
    }

    public final void setType(MeridianLoader.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.loader.setType(type);
    }
}
