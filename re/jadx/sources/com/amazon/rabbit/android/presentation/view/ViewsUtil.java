package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ListView;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.R;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes27.dex */
public class ViewsUtil {
    private static final float SCALE_BY_FACTOR = 0.5f;
    public static final String TAG = "ViewsUtil";

    private static void blurBitmap(Bitmap bitmap, float f2, Context context) {
        if (f2 <= 0.0f) {
            f2 = 0.1f;
        } else if (f2 > 25.0f) {
            f2 = 25.0f;
        }
        RenderScript renderScriptCreate = RenderScript.create(context);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(f2);
        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
        allocationCreateFromBitmap2.copyTo(bitmap);
        renderScriptCreate.destroy();
    }

    public static Bitmap createBitmap(View view, int i2) {
        Bitmap drawingCache;
        if (view.isDrawingCacheEnabled()) {
            drawingCache = view.getDrawingCache();
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Drawable background = view.getBackground();
            if (background != null) {
                background.draw(canvas);
            } else {
                canvas.drawColor(-1);
            }
            view.draw(canvas);
            drawingCache = bitmapCreateBitmap;
        }
        Bitmap bitmapScaleBitmap = scaleBitmap(drawingCache, 0.5f);
        if (i2 == 0) {
            return bitmapScaleBitmap;
        }
        int i3 = (int) (i2 * 0.5f);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapScaleBitmap, 0, i3, bitmapScaleBitmap.getWidth(), bitmapScaleBitmap.getHeight() - i3);
        bitmapScaleBitmap.recycle();
        return bitmapCreateBitmap2;
    }

    public static Drawable createBlurredDrawableFromBitmap(Bitmap bitmap, Context context) {
        return createBlurredDrawableFromBitmap(bitmap, context, context.getResources().getInteger(R.integer.dialog_transparency_alpha), R.dimen.dialog_blur_radius);
    }

    public static Drawable createBlurredDrawableFromBitmap(Bitmap bitmap, Context context, int i2, float f2) {
        blurBitmap(bitmap, f2, context);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setColor(context.getResources().getColor(R.color.black));
        paint.setAlpha(i2);
        paint.setStrokeWidth(0.0f);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint);
        return new BitmapDrawable(context.getResources(), bitmap);
    }

    public static Drawable createBlurredDrawableFromView(View view, Context context) {
        return createBlurredDrawableFromView(view, context, view.getResources().getInteger(R.integer.dialog_transparency_alpha), R.dimen.dialog_blur_radius, 0);
    }

    public static Drawable createBlurredDrawableFromView(View view, Context context, int i2, float f2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 255) {
            i2 = 255;
        }
        return createBlurredDrawableFromBitmap(createBitmap(view, 0), context, i2, f2);
    }

    public static int getResourceAttributeValue(Context context, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue.resourceId;
        }
        RLog.w(TAG, "Attribute value not resolved. Returning default value");
        return i3;
    }

    public static int getStatusBarHeight(Window window) {
        Rect rect = new Rect();
        window.getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    public static boolean isLayoutDirectionRTL() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static SpannableString prepareSpannableStringForPattern(String str, String str2, int i2, Context context) {
        SpannableString spannableString = new SpannableString(str);
        Matcher matcher = Pattern.compile(str2).matcher(str);
        while (matcher.find()) {
            spannableString.setSpan(new TextAppearanceSpan(context, i2), matcher.start(), matcher.end(), 33);
        }
        return spannableString;
    }

    public static Bitmap scaleBitmap(Bitmap bitmap, float f2) {
        return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f2), (int) (bitmap.getHeight() * f2), true);
    }

    public static void setListViewHeightInScrollView(@NonNull ListView listView) {
        if (listView == null) {
            throw new NullPointerException("listView is marked non-null but is null");
        }
        int paddingTop = listView.getPaddingTop() + listView.getPaddingBottom();
        int count = listView.getAdapter().getCount();
        for (int i2 = 0; i2 < count; i2++) {
            View view = listView.getAdapter().getView(i2, null, listView);
            view.measure(0, 0);
            paddingTop += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = ((listView.getCount() - 1) * listView.getDividerHeight()) + paddingTop;
        listView.setLayoutParams(layoutParams);
        listView.requestLayout();
    }
}
