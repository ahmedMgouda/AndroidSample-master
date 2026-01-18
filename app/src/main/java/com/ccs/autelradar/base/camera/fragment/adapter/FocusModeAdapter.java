package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.autel.common.camera.media.LensFocusMode;
import com.ccs.autelradar.base.adapter.SelectorAdapter;

import java.util.Arrays;


public class FocusModeAdapter extends SelectorAdapter<LensFocusMode> {


    public FocusModeAdapter(Context context) {
        super(context);
        elementList.addAll(Arrays.asList(LensFocusMode.values()));
    }
}
