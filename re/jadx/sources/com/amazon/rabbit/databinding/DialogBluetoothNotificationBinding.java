package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.shared.databinding.HelpActionItemBinding;

/* JADX INFO: loaded from: classes26.dex */
public final class DialogBluetoothNotificationBinding implements ViewBinding {

    @NonNull
    public final TextView bluetoothNotificationBody;

    @NonNull
    public final MeridianButton bluetoothNotificationButton;

    @NonNull
    public final ImageView bluetoothNotificationImage;

    @NonNull
    public final TextView bluetoothNotificationSubheader;

    @NonNull
    public final TextView bluetoothNotificationTitle;

    @NonNull
    public final RelativeLayout bluetoothNotificationToolbar;

    @NonNull
    public final HelpActionItemBinding helpOptionsButton;

    @NonNull
    private final RelativeLayout rootView;

    private DialogBluetoothNotificationBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull MeridianButton meridianButton, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull RelativeLayout relativeLayout2, @NonNull HelpActionItemBinding helpActionItemBinding) {
        this.rootView = relativeLayout;
        this.bluetoothNotificationBody = textView;
        this.bluetoothNotificationButton = meridianButton;
        this.bluetoothNotificationImage = imageView;
        this.bluetoothNotificationSubheader = textView2;
        this.bluetoothNotificationTitle = textView3;
        this.bluetoothNotificationToolbar = relativeLayout2;
        this.helpOptionsButton = helpActionItemBinding;
    }

    @NonNull
    public static DialogBluetoothNotificationBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.bluetooth_notification_body;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.bluetooth_notification_button;
            MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton != null) {
                i2 = R.id.bluetooth_notification_image;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.bluetooth_notification_subheader;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        i2 = R.id.bluetooth_notification_title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView3 != null) {
                            i2 = R.id.bluetooth_notification_toolbar;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                            if (relativeLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.help_options_button))) != null) {
                                return new DialogBluetoothNotificationBinding((RelativeLayout) view, textView, meridianButton, imageView, textView2, textView3, relativeLayout, HelpActionItemBinding.bind(viewFindChildViewById));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogBluetoothNotificationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogBluetoothNotificationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_bluetooth_notification, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
