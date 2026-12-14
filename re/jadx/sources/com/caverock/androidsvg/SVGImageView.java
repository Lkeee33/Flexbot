package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes27.dex */
public class SVGImageView extends ImageView {
    private static Method setLayerTypeMethod;
    public final RenderOptions renderOptions;
    public SVG svg;

    public class LoadResourceTask extends AsyncTask<Integer, Integer, SVG> {
        public final Context context;
        public final int resourceId;

        public LoadResourceTask(Context context, int i2) {
            this.context = context;
            this.resourceId = i2;
        }

        @Override // android.os.AsyncTask
        public final SVG doInBackground(Integer[] numArr) {
            int i2 = this.resourceId;
            try {
                return SVG.getFromResource(this.context, i2);
            } catch (SVGParseException e2) {
                Log.e("SVGImageView", String.format("Error loading resource 0x%x: %s", Integer.valueOf(i2), e2.getMessage()));
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(SVG svg) {
            SVGImageView sVGImageView = SVGImageView.this;
            sVGImageView.svg = svg;
            sVGImageView.doRender();
        }
    }

    public class LoadURITask extends AsyncTask<InputStream, Integer, SVG> {
        public LoadURITask() {
        }

        @Override // android.os.AsyncTask
        public final SVG doInBackground(InputStream[] inputStreamArr) {
            SVG fromInputStream;
            InputStream[] inputStreamArr2 = inputStreamArr;
            try {
                try {
                    fromInputStream = SVG.getFromInputStream(inputStreamArr2[0]);
                    try {
                        inputStreamArr2[0].close();
                        return fromInputStream;
                    } catch (IOException unused) {
                        return fromInputStream;
                    }
                } catch (Throwable th) {
                    try {
                        inputStreamArr2[0].close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } catch (SVGParseException e2) {
                Log.e("SVGImageView", "Parse error loading URI: " + e2.getMessage());
                try {
                    inputStreamArr2[0].close();
                } catch (IOException unused3) {
                }
                fromInputStream = null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(SVG svg) {
            SVGImageView sVGImageView = SVGImageView.this;
            sVGImageView.svg = svg;
            sVGImageView.doRender();
        }
    }

    static {
        try {
            setLayerTypeMethod = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
    }

    public SVGImageView(Context context) {
        super(context);
        this.svg = null;
        this.renderOptions = new RenderOptions();
    }

    public SVGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.svg = null;
        this.renderOptions = new RenderOptions();
        init(attributeSet, 0);
    }

    public SVGImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.svg = null;
        this.renderOptions = new RenderOptions();
        init(attributeSet, i2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    public final void doRender() {
        SVG.Length length;
        Picture pictureRenderToPicture;
        SVG.Length length2;
        SVG.Box box;
        SVG svg = this.svg;
        if (svg == null) {
            return;
        }
        SVG.Svg svg2 = svg.rootElement;
        SVG.Box box2 = svg2.viewBox;
        RenderOptions renderOptions = this.renderOptions;
        if (renderOptions == null || (box = renderOptions.viewPort) == null) {
            SVG.Length length3 = svg2.width;
            if (length3 != null) {
                SVG.Unit unit = length3.unit;
                SVG.Unit unit2 = SVG.Unit.percent;
                if (unit != unit2 && (length2 = svg2.height) != null && length2.unit != unit2) {
                    pictureRenderToPicture = svg.renderToPicture((int) Math.ceil(length3.floatValue$1()), (int) Math.ceil(svg.rootElement.height.floatValue$1()), renderOptions);
                } else if (length3 != null || box2 == null) {
                    length = svg2.height;
                    if (length != null || box2 == null) {
                        pictureRenderToPicture = svg.renderToPicture(512, 512, renderOptions);
                    } else {
                        float fFloatValue$1 = length.floatValue$1();
                        pictureRenderToPicture = svg.renderToPicture((int) Math.ceil((box2.width * fFloatValue$1) / box2.height), (int) Math.ceil(fFloatValue$1), renderOptions);
                    }
                } else {
                    float fFloatValue$2 = length3.floatValue$1();
                    pictureRenderToPicture = svg.renderToPicture((int) Math.ceil(fFloatValue$2), (int) Math.ceil((box2.height * fFloatValue$2) / box2.width), renderOptions);
                }
            } else if (length3 != null) {
                length = svg2.height;
                if (length != null) {
                    pictureRenderToPicture = svg.renderToPicture(512, 512, renderOptions);
                } else {
                    pictureRenderToPicture = svg.renderToPicture(512, 512, renderOptions);
                }
            } else {
                length = svg2.height;
                if (length != null) {
                    pictureRenderToPicture = svg.renderToPicture(512, 512, renderOptions);
                } else {
                    pictureRenderToPicture = svg.renderToPicture(512, 512, renderOptions);
                }
            }
        } else {
            pictureRenderToPicture = svg.renderToPicture((int) Math.ceil(box.maxX()), (int) Math.ceil(renderOptions.viewPort.maxY()), renderOptions);
        }
        if (setLayerTypeMethod != null) {
            try {
                setLayerTypeMethod.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(new View(getContext()))), null);
            } catch (Exception e2) {
                Log.w("SVGImageView", "Unexpected failure calling setLayerType", e2);
            }
        }
        setImageDrawable(new PictureDrawable(pictureRenderToPicture));
    }

    public final void init(AttributeSet attributeSet, int i2) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R$styleable.SVGImageView, i2, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.SVGImageView_css);
            if (string != null) {
                this.renderOptions.css(string);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SVGImageView_svg, -1);
            if (resourceId != -1) {
                setImageResource(resourceId);
                typedArrayObtainStyledAttributes.recycle();
                return;
            }
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.SVGImageView_svg);
            if (string2 != null) {
                if (internalSetImageURI(Uri.parse(string2))) {
                    typedArrayObtainStyledAttributes.recycle();
                    return;
                } else if (internalSetImageAsset(string2)) {
                    typedArrayObtainStyledAttributes.recycle();
                    return;
                } else {
                    try {
                        this.svg = SVG.getFromString(string2);
                        doRender();
                    } catch (SVGParseException unused) {
                        Log.e("SVGImageView", "Could not find SVG at: ".concat(string2));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final boolean internalSetImageAsset(String str) {
        try {
            new LoadURITask().execute(getContext().getAssets().open(str));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public final boolean internalSetImageURI(Uri uri) {
        try {
            new LoadURITask().execute(getContext().getContentResolver().openInputStream(uri));
            return true;
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    public void setCSS(String str) {
        this.renderOptions.css(str);
        doRender();
    }

    public void setImageAsset(String str) {
        if (internalSetImageAsset(str)) {
            return;
        }
        ArraySet$$ExternalSyntheticOutline0.m("File not found: ", str, "SVGImageView");
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        new LoadResourceTask(getContext(), i2).execute(new Integer[0]);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (internalSetImageURI(uri)) {
            return;
        }
        Log.e("SVGImageView", "File not found: " + uri);
    }

    public void setSVG(SVG svg) {
        if (svg == null) {
            throw new IllegalArgumentException("Null value passed to setSVG()");
        }
        this.svg = svg;
        doRender();
    }

    public void setSVG(SVG svg, String str) {
        if (svg == null) {
            throw new IllegalArgumentException("Null value passed to setSVG()");
        }
        this.svg = svg;
        this.renderOptions.css(str);
        doRender();
    }
}
