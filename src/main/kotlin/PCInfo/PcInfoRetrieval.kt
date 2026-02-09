package org.example.PCInfo

import org.example.PCInfo.helper.HardwareData
import org.example.PCInfo.helper.OsData
import oshi.SystemInfo

class PcInfoRetrieval {


    //os info
    fun getOSVersionInfo(): OsData {
        val systemInfo = SystemInfo()
        val os = systemInfo.operatingSystem
        val osData = OsData(os.family,os.bitness.toString(),  os.versionInfo.version, os.versionInfo.buildNumber,)
       return osData
    }

    //hardware info
    fun getHardwareInfo(): HardwareData{
        val systemInfo = SystemInfo()
      val hw =  systemInfo.hardware
        val hwData = HardwareData(
            hw.memory,
            hw.processor,
            hw.displays,
            hw.diskStores,
            hw.graphicsCards,
            hw.networkIFs,
            hw.soundCards,
            hw.powerSources,
            hw.computerSystem,
            hw.sensors,
            hw.logicalVolumeGroups)
        return hwData
    }
}