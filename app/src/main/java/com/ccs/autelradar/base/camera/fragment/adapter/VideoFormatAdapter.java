package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.autel.common.camera.media.VideoFormat;
import com.ccs.autelradar.base.adapter.SelectorAdapter;


public class VideoFormatAdapter extends SelectorAdapter<VideoFormat> {

    public VideoFormatAdapter(Context context) {
        super(context);
        elementList.add(VideoFormat.MOV);
        elementList.add(VideoFormat.MP4);
    }
}
