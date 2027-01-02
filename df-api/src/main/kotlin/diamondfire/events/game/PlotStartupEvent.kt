package diamondfire.events.game

import diamondfire.intrinsics.annotations.NoExport

class PlotStartupEvent {
    companion object {
        fun create(): PlotStartupEvent {
            return PlotStartupEvent()
        }
    }
}