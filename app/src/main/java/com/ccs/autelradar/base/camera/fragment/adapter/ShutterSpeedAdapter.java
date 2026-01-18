package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.autel.common.camera.media.ShutterSpeed;
import com.ccs.autelradar.base.adapter.SelectorAdapter;

import java.util.List;


public class ShutterSpeedAdapter extends SelectorAdapter<ShutterSpeed> {

    public ShutterSpeedAdapter(Context context, List<ShutterSpeed> shutterSpeedList) {
        super(context);
        elementList = shutterSpeedList;
    }
}
