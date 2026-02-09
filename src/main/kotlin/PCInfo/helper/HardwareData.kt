package org.example.PCInfo.helper

import oshi.hardware.*

class HardwareData(
   val memory: GlobalMemory,
   val processor: CentralProcessor,
   val displays: MutableList<Display>,
   val diskStores: MutableList<HWDiskStore>,
   val graphicsCards: MutableList<GraphicsCard>,
   val networkIFs: MutableList<NetworkIF>,
   val soundCards: MutableList<SoundCard>,
   val powerSources: MutableList<PowerSource>,
   val computerSystem: ComputerSystem,
   val  sensors: Sensors,
   val logicalVolumeGroups: MutableList<LogicalVolumeGroup>
) {
}