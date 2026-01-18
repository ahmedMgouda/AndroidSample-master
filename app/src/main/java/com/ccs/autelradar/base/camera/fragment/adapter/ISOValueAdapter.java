package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.autel.common.camera.media.CameraISO;
import com.ccs.autelradar.base.adapter.SelectorAdapter;

import java.util.List;

public class ISOValueAdapter extends SelectorAdapter<CameraISO> {
    public ISOValueAdapter(Context context) {
        super(context);
    }

    public ISOValueAdapter(Context context,  List<CameraISO> isoList) {
        super(context);
        elementList = isoList;
    }
}
