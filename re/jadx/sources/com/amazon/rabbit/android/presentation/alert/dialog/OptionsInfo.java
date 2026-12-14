package com.amazon.rabbit.android.presentation.alert.dialog;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.shared.view.OptionStatus;
import com.amazon.rds.icon.RDSIcon;

/* JADX INFO: loaded from: classes9.dex */
public class OptionsInfo implements Parcelable {
    public static final Parcelable.Creator<OptionsInfo> CREATOR = new Parcelable.Creator<OptionsInfo>() { // from class: com.amazon.rabbit.android.presentation.alert.dialog.OptionsInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OptionsInfo createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle();
            String string = bundle.getString(OptionsInfo.KEY_TAG);
            int i2 = bundle.getInt(OptionsInfo.KEY_TITLE_REF);
            int i3 = bundle.getInt(OptionsInfo.KEY_TEXT_REF);
            String string2 = bundle.getString(OptionsInfo.KEY_TITLE_STR);
            String string3 = bundle.getString(OptionsInfo.KEY_TEXT_STR);
            int i4 = bundle.getInt(OptionsInfo.KEY_TITLE_DRAWABLE_LEFT);
            OptionsInfo optionsInfo = new OptionsInfo(string, (Object) null);
            optionsInfo.titleRef = i2;
            optionsInfo.textRef = i3;
            optionsInfo.title = string2;
            optionsInfo.text = string3;
            optionsInfo.titleDrawableLeft = i4;
            String string4 = bundle.getString("icon");
            if (string4 != null) {
                try {
                    optionsInfo.icon = RDSIcon.valueOf(string4);
                    return optionsInfo;
                } catch (IllegalArgumentException unused) {
                    optionsInfo.icon = null;
                }
            }
            return optionsInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OptionsInfo[] newArray(int i2) {
            return new OptionsInfo[i2];
        }
    };
    private static final String KEY_ICON = "icon";
    private static final String KEY_TAG = "tag";
    private static final String KEY_TEXT_REF = "textRef";
    private static final String KEY_TEXT_STR = "textStr";
    private static final String KEY_TITLE_DRAWABLE_LEFT = "titleDrawableLeft";
    private static final String KEY_TITLE_REF = "titleRef";
    private static final String KEY_TITLE_STR = "titleStr";
    public String disabledText;
    public RDSIcon icon;
    public String pendingText;
    public OptionStatus status;
    public final String tag;
    public String text;
    public int textRef;
    public String title;
    public int titleDrawableLeft;
    public int titleRef;

    public OptionsInfo(int i2, String str, int i3) {
        this.status = OptionStatus.ENABLED;
        this.titleDrawableLeft = i2;
        this.tag = str;
        this.titleRef = i3;
    }

    private OptionsInfo(String str) {
        this.status = OptionStatus.ENABLED;
        this.titleDrawableLeft = 0;
        this.tag = str;
    }

    public OptionsInfo(String str, int i2) {
        this.status = OptionStatus.ENABLED;
        this.titleDrawableLeft = 0;
        this.tag = str;
        this.titleRef = i2;
    }

    public OptionsInfo(String str, int i2, int i3) {
        this.status = OptionStatus.ENABLED;
        this.titleDrawableLeft = 0;
        this.tag = str;
        this.titleRef = i2;
        this.textRef = i3;
    }

    public OptionsInfo(String str, int i2, RDSIcon rDSIcon) {
        this.status = OptionStatus.ENABLED;
        this.titleDrawableLeft = 0;
        this.tag = str;
        this.titleRef = i2;
        this.icon = rDSIcon;
    }

    public /* synthetic */ OptionsInfo(String str, Object obj) {
        this(str);
    }

    public OptionsInfo(String str, String str2) {
        this.status = OptionStatus.ENABLED;
        this.titleDrawableLeft = 0;
        this.tag = str;
        this.title = str2;
    }

    public OptionsInfo(String str, String str2, String str3) {
        this.status = OptionStatus.ENABLED;
        this.titleDrawableLeft = 0;
        this.tag = str;
        this.title = str2;
        this.text = str3;
    }

    public OptionsInfo(String str, String str2, String str3, String str4, String str5) {
        this.status = OptionStatus.ENABLED;
        this.titleDrawableLeft = 0;
        this.tag = str;
        this.title = str2;
        this.text = str3;
        this.pendingText = str4;
        this.status = OptionStatus.PENDING;
        this.disabledText = str5;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof OptionsInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OptionsInfo)) {
            return false;
        }
        OptionsInfo optionsInfo = (OptionsInfo) obj;
        if (!optionsInfo.canEqual(this)) {
            return false;
        }
        String str = this.tag;
        String str2 = optionsInfo.tag;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        if (this.titleRef != optionsInfo.titleRef || this.textRef != optionsInfo.textRef) {
            return false;
        }
        String str3 = this.title;
        String str4 = optionsInfo.title;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String str5 = this.text;
        String str6 = optionsInfo.text;
        if (str5 != null ? !str5.equals(str6) : str6 != null) {
            return false;
        }
        OptionStatus optionStatus = this.status;
        OptionStatus optionStatus2 = optionsInfo.status;
        if (optionStatus != null ? !optionStatus.equals(optionStatus2) : optionStatus2 != null) {
            return false;
        }
        String str7 = this.pendingText;
        String str8 = optionsInfo.pendingText;
        if (str7 != null ? !str7.equals(str8) : str8 != null) {
            return false;
        }
        String str9 = this.disabledText;
        String str10 = optionsInfo.disabledText;
        if (str9 != null ? str9.equals(str10) : str10 == null) {
            return this.titleDrawableLeft == optionsInfo.titleDrawableLeft;
        }
        return false;
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (((((str == null ? 43 : str.hashCode()) + 59) * 59) + this.titleRef) * 59) + this.textRef;
        String str2 = this.title;
        int iHashCode2 = (iHashCode * 59) + (str2 == null ? 43 : str2.hashCode());
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 * 59) + (str3 == null ? 43 : str3.hashCode());
        OptionStatus optionStatus = this.status;
        int iHashCode4 = (iHashCode3 * 59) + (optionStatus == null ? 43 : optionStatus.hashCode());
        String str4 = this.pendingText;
        int iHashCode5 = (iHashCode4 * 59) + (str4 == null ? 43 : str4.hashCode());
        String str5 = this.disabledText;
        return (((iHashCode5 * 59) + (str5 != null ? str5.hashCode() : 43)) * 59) + this.titleDrawableLeft;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_TAG, this.tag);
        int i3 = this.titleRef;
        if (i3 != 0) {
            bundle.putInt(KEY_TITLE_REF, i3);
        }
        int i4 = this.textRef;
        if (i4 != 0) {
            bundle.putInt(KEY_TEXT_REF, i4);
        }
        String str = this.title;
        if (str != null) {
            bundle.putString(KEY_TEXT_STR, str);
        }
        String str2 = this.text;
        if (str2 != null) {
            bundle.putString(KEY_TITLE_STR, str2);
        }
        int i5 = this.titleDrawableLeft;
        if (i5 != 0) {
            bundle.putInt(KEY_TITLE_DRAWABLE_LEFT, i5);
        }
        RDSIcon rDSIcon = this.icon;
        if (rDSIcon != null) {
            bundle.putString("icon", rDSIcon.name());
        }
        parcel.writeBundle(bundle);
    }
}
