package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.autel.common.camera.xb015.PIVMode;
import com.ccs.autelradar.base.adapter.SelectorAdapter;


public class PIVModeAdapter extends SelectorAdapter<PIVMode> {

    public PIVModeAdapter(Context context) {
        super(context);
        elementList.add(PIVMode.Manual);
        elementList.add(PIVMode.Auto);
    }
}
