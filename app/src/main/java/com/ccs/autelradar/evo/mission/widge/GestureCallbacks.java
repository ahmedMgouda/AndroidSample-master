package com.ccs.autelradar.evo.mission.widge;


import com.ccs.autelradar.evo.mission.bean.AutelGPSLatLng;

import java.util.List;

public interface GestureCallbacks {

        void projectMarker(List<AutelGPSLatLng> path);

        int getRemainMax();
}