package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.autel.common.camera.media.PhotoTimelapseInterval;
import com.ccs.autelradar.base.adapter.SelectorAdapter;

import java.util.List;


public class PhotoTimelapseIntervalAdapter extends SelectorAdapter<PhotoTimelapseInterval> {

    public PhotoTimelapseIntervalAdapter(Context context, List<PhotoTimelapseInterval> data) {
        super(context);
        elementList.addAll(data);
    }
}
