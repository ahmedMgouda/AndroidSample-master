package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.autel.common.camera.media.VideoResolutionAndFps;
import com.ccs.autelradar.base.adapter.SelectorAdapter;

import java.util.List;


public class VideoResolutionFpsAdapter extends SelectorAdapter<VideoResolutionAndFps> {

    public VideoResolutionFpsAdapter(Context context) {
        super(context);
    }

    public VideoResolutionFpsAdapter(Context context, List<VideoResolutionAndFps> list) {
        super(context);
        elementList = list;
    }
}
