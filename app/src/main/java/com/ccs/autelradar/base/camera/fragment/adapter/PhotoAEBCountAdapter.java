package com.ccs.autelradar.base.camera.fragment.adapter;

import android.content.Context;

import com.autel.common.camera.media.PhotoAEBCount;
import com.ccs.autelradar.base.adapter.SelectorAdapter;


public class PhotoAEBCountAdapter extends SelectorAdapter<PhotoAEBCount> {

    public PhotoAEBCountAdapter(Context context) {
        super(context);
        elementList.add(PhotoAEBCount.CAPTURE_3);
        elementList.add(PhotoAEBCount.CAPTURE_5);
    }
}
