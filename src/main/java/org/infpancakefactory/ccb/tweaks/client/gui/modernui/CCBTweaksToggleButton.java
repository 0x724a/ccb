package org.infpancakefactory.ccb.tweaks.client.gui.modernui;

// This file is copy and modified from ModernUI, Please Read License!!!!!!!
/*
 * Modern UI.
 * Copyright (C) 2025 BloCamLimb. All rights reserved.
 *
 * Modern UI is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3 of the License, or (at your option) any later version.
 *
 * Modern UI is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with Modern UI. If not, see <https://www.gnu.org/licenses/>.
 */
//? !(1.21.5 || 1.21.11 || 26.1 || 1.18.2) {
/*import icyllis.modernui.annotation.Nullable;
import icyllis.modernui.core.Context;
import icyllis.modernui.widget.CompoundButton;

public class CCBTweaksToggleButton extends CompoundButton {

    private CharSequence mTextOn;
    private CharSequence mTextOff;

    public CCBTweaksToggleButton(Context context) {
        super(context);
    }

    @Override
    public void setChecked(boolean checked) {
        super.setChecked(checked);

        syncTextState();
    }


    private void syncTextState() {
        boolean checked = isChecked();
        if (checked && mTextOn != null) {
            setText(mTextOn);
        } else if (!checked && mTextOff != null) {
            setText(mTextOff);
        }
    }

    @Nullable
    public CharSequence getTextOn() {
        return mTextOn;
    }

    public void setTextOn(@Nullable CharSequence textOn) {
        mTextOn = textOn;
        if (isChecked() && mTextOn != null) {
            setText(mTextOn);
        }
    }

    @Nullable
    public CharSequence getTextOff() {
        return mTextOff;
    }

    public void setTextOff(@Nullable CharSequence textOff) {
        mTextOff = textOff;
        if (!isChecked() && mTextOff != null) {
            setText(mTextOff);
        }
    }
}
*///? }